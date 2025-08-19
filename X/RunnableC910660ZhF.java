package X;

import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;

/* renamed from: X.0ZhF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910660ZhF implements Runnable {
    public static final RunnableC910660ZhF a = new RunnableC910660ZhF();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ILivePlayerClient livePlayerClient;
        Long l = C910620ZhB.f;
        if (l != null) {
            long jLongValue = l.longValue();
            C910620ZhB c910620ZhB = C910620ZhB.a;
            c910620ZhB.getClass();
            IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
            if (iPullStreamService != null && (livePlayerClient = iPullStreamService.getLivePlayerClient(jLongValue, C910620ZhB.p)) != null) {
                livePlayerClient.stop();
                livePlayerClient.release();
            }
            c910620ZhB.LJ(BuildConfig.BUILD_TYPE);
            c910620ZhB.LJII();
        }
        C910620ZhB.l = false;
    }
}
