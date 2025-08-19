package X;

import android.content.Context;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.bytedance.im.core.mi.IMSdkClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20435414qz implements InterfaceC20437014rF {
    public static final /* synthetic */ int LJII = 0;
    public final IIMSdkClient LIZ;
    public IMProxyMonitor LIZIZ;
    public Context LIZJ;
    public IMProxyOptions LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final C1101140eeT LJI;

    @Override // X.InterfaceC20437014rF
    public final IMProxyOptions LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20437014rF
    public final IIMSdkClient LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20437014rF
    public final IMProxyMonitor LIZ() {
        IMProxyMonitor iMProxyMonitor = this.LIZIZ;
        if (iMProxyMonitor == null) {
            return this.LJI;
        }
        return iMProxyMonitor;
    }

    public final C20433914qk LIZLLL() {
        return (C20433914qk) this.LJ.getValue();
    }

    @Override // X.InterfaceC20437014rF
    public final Context getContext() {
        Context context = this.LIZJ;
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0eeT] */
    public C20435414qz(IMSdkClient imSDKClient) {
        Intrinsics.checkNotNullParameter(imSDKClient, "imSDKClient");
        this.LIZ = imSDKClient;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 144));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 143));
        this.LJI = new IMProxyMonitor() { // from class: X.0eeT
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor
            public final void alogd(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor
            public final void alogi(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor
            public final void monitorTeaEvent(String event, JSONObject data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
    }
}
