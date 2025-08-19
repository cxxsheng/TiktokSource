package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11M0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11M0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ IHttpCallback b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            DownloadNetworkFactory downloadNetworkFactory = GlobalInfo.getDownloadNetworkFactory();
            if (downloadNetworkFactory != null) {
                downloadNetworkFactory.execute("GET", this.a, null, this.b);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.GAppOrderManager$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C11M0(String str, IHttpCallback iHttpCallback) {
        this.a = str;
        this.b = iHttpCallback;
    }
}
