package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0vkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1758330vkS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C200025138a a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.har2.se.HARSensorManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RunnableC1758330vkS(C200025138a c200025138a) {
        this.a = c200025138a;
    }
}
