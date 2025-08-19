package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.follow.monitor.FollowMonitorException;
import java.util.concurrent.Callable;

/* renamed from: X.13xN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CallableC20220213xN<V> implements Callable<V> {
    @Override // java.util.concurrent.Callable
    public final V call() throws FollowMonitorException {
        try {
            throw null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.mon.mon31", "cal", "java/lang/Exception", ProfileManager.VERSION);
            throw new FollowMonitorException(e, null);
        }
    }
}
