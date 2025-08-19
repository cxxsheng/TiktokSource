package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1Fu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325701Fu1 implements Callback<TipSugResponse> {
    public final TransmitHandler a;
    public TipSugResponse b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ MutableLiveData<TipSugResponse> e;
    public final /* synthetic */ C2326011FuW f;
    public final /* synthetic */ C2325511Fti g;
    public final /* synthetic */ Ref.IntRef h;
    public final /* synthetic */ Ref.ObjectRef<String> i;

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<TipSugResponse> call, Throwable t2) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(t2.getMessage());
        C2324781FsX.LIZ("SystemSugViewModel", StringBuilderCache.release(sb));
        this.f.b = null;
        this.c = true;
        if (this.d) {
            this.e.setValue(null);
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
        }
        this.h.element = BuildConfig.VERSION_CODE;
        this.i.element = String.valueOf(t2.getMessage());
        this.g.LIZLLL(this.h.element, this.i.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<TipSugResponse> call, SsResponse<TipSugResponse> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("susscee: ");
        sb.append(response.message());
        C2324781FsX.LIZ("SystemSugViewModel", StringBuilderCache.release(sb));
        this.f.b = null;
        this.c = true;
        if (this.d) {
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
            this.e.setValue(response.body());
        } else {
            this.b = response.body();
        }
        C2325511Fti c2325511Fti = this.g;
        String strLIZ = C2322421Foj.LIZ(response);
        if (strLIZ != null) {
            c2325511Fti.LIZ(strLIZ, "log_id");
        } else {
            c2325511Fti.getClass();
        }
        if (!this.d) {
            this.h.element = 10003;
            this.i.element = "timeout";
        } else if (response.isSuccessful()) {
            this.h.element = 0;
            this.i.element = "success";
        } else {
            this.h.element = response.code();
            Ref.ObjectRef<String> objectRef = this.i;
            String strMessage = response.message();
            T t2 = strMessage;
            if (strMessage == null) {
                t2 = "";
            }
            objectRef.element = t2;
        }
        this.g.LIZLLL(this.h.element, this.i.element);
    }

    public C2325701Fu1(long j, final MutableLiveData mutableLiveData, final C2326011FuW c2326011FuW, C2325511Fti c2325511Fti, Ref.IntRef intRef, Ref.ObjectRef objectRef) {
        this.e = mutableLiveData;
        this.f = c2326011FuW;
        this.g = c2325511Fti;
        this.h = intRef;
        this.i = objectRef;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SystemSugViewModel$requestSug$2_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.a = transmitHandler2;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.1FuB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2325701Fu1 c2325701Fu1 = this.a;
                c2325701Fu1.d = true;
                if (c2325701Fu1.c) {
                    mutableLiveData.setValue(c2325701Fu1.b);
                    QmiHandler.removeCallbacksAndMessages2(this.a.a, null);
                }
            }
        }, j);
        transmitHandler2.postDelayed(new Runnable() { // from class: X.1FuE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2325701Fu1 c2325701Fu1 = this.a;
                c2325701Fu1.d = false;
                if (!c2325701Fu1.c) {
                    mutableLiveData.setValue(null);
                    Call<TipSugResponse> call = c2326011FuW.b;
                    if (call != null) {
                        call.cancel();
                    }
                    c2326011FuW.b = null;
                }
            }
        }, 2000L);
    }
}
