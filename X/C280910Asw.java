package X;

import Y.AObjectS146S0100000_6;
import android.animation.Animator;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livelite.LivePluginState;
import com.bytedance.android.livelite.settings.LiveLiteSettings;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Asw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280910Asw implements InterfaceC280480AsF {
    public final LifecycleOwner LIZ;
    public final View LIZIZ;
    public final TransmitHandler LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public final MutableLiveData LJ;
    public final long LJFF;
    public final Context LJI;
    public final ProgressBar LJII;
    public final TextView LJIIIIZZ;
    public final View LJIIIZ;
    public Animator LJIIJ;
    public final Lazy LJIIJJI;
    public final long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public Room LJIILL;

    @Override // X.InterfaceC280480AsF
    public final LiveData<Boolean> getEnterRoom() {
        return this.LJ;
    }

    @Override // X.InterfaceC280480AsF
    public final void init() {
        ALogger.LIZJ("LivePluginProgressViewHolder", "init");
        this.LJIILIIL = System.currentTimeMillis();
        ProgressBar progressBar = this.LJII;
        Object value = LiveLiteSettings.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        progressBar.setProgress(((SharedPreferences) value).getInt("key_live_lite_last_progress", 0));
        C280950At0.LIZLLL.observe(this.LIZ, new AObjectS146S0100000_6(this, 70));
    }

    public final void LIZ() {
        long jMax = Math.max((this.LJIILIIL + 1500) - System.currentTimeMillis(), 0L);
        if (this.LJIILL != null && this.LJIILJJIL) {
            this.LIZJ.postDelayed(new Runnable() { // from class: X.0Asy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALogger.LIZJ("LivePluginProgressViewHolder", "enterRoom");
                    this.a.LIZLLL.postValue(Boolean.TRUE);
                }
            }, jMax);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterRoom failed roomStruct=");
        sb.append(this.LJIILL);
        sb.append(", isPluginLoaded=");
        sb.append(this.LJIILJJIL);
        ALogger.LIZJ("LivePluginProgressViewHolder", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC280480AsF
    public final void release() {
        int progress;
        ALogger.LIZJ("LivePluginProgressViewHolder", BuildConfig.BUILD_TYPE);
        if (C280950At0.LIZLLL.getValue() == LivePluginState.INITED) {
            progress = 0;
        } else {
            progress = this.LJII.getProgress();
        }
        Object value = LiveLiteSettings.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SharedPreferences) value).edit().putInt("key_live_lite_last_progress", progress).apply();
        Animator animator = this.LJIIJ;
        if (animator != null) {
            animator.cancel();
        }
        ((Animator) this.LJIIJJI.getValue()).cancel();
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
    }

    public C280910Asw(View container, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = container;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FakeProgressViewHolder_<init>_handler");
        this.LIZJ = transmitHandler;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.LIZLLL = mutableLiveData;
        this.LJ = mutableLiveData;
        this.LJFF = System.currentTimeMillis();
        this.LJI = container.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.o_r_res_0x7f0a658d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.o_u_res_0x7f0a6590);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.o_s_res_0x7f0a658e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 174));
        long jShowProgressDelay = C280950At0.LIZ().showProgressDelay();
        this.LJIIL = jShowProgressDelay;
        TransmitHandler transmitHandler2 = C23622097h.LIZ;
        final MutableLiveData mutableLiveData2 = new MutableLiveData();
        C23622097h.LIZ.postDelayed(new Runnable() { // from class: X.024F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
        }, jShowProgressDelay);
        C23622097h.LIZ(C280950At0.LIZLLL, mutableLiveData2, AFLambdaS419S0000000_6.get$arr$(2)).observe(lifecycleOwner, new AObjectS146S0100000_6(this, 69));
        this.LJIILIIL = System.currentTimeMillis();
    }
}
