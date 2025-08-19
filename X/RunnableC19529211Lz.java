package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.11Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19529211Lz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ IHttpCallback c;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            DownloadNetworkFactory downloadNetworkFactory = GlobalInfo.getDownloadNetworkFactory();
            if (downloadNetworkFactory != null) {
                downloadNetworkFactory.execute("POST", this.a, this.b, this.c);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.GAppOrderManager$7", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public RunnableC19529211Lz(String str, Map map, IHttpCallback iHttpCallback) {
        this.a = str;
        this.b = map;
        this.c = iHttpCallback;
    }
}
