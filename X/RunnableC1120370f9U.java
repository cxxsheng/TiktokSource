package X;

import bytedance.io.BdFileSystem;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0f9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class RunnableC1120370f9U implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1489605lb a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        DiskCacheService.LJII().LJ("FeedDirectClean", new C0IJ1(BdFileSystem.LJII(appContextManager.getApplicationContext()) / 52428800, DeviceInfo.LJFF(appContextManager.getApplicationContext()) / 52428800));
    }

    public RunnableC1120370f9U(C1489605lb c1489605lb) {
        this.a = c1489605lb;
    }
}
