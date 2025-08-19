package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;

/* renamed from: X.1HlB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371181HlB extends AbstractC2371131Hl6 {
    public static final C2371181HlB LJ = new C2371181HlB();

    static {
        new LinkedHashSet();
    }

    @Override // X.AbstractC2371131Hl6
    public final void LIZ(long j) {
        this.LIZLLL = true;
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.1Hl7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    RunnableC2334061GHx runnableC2334061GHxPoll = C2371181HlB.LJ.LIZ.poll();
                    if (runnableC2334061GHxPoll != null) {
                        runnableC2334061GHxPoll.run();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.nun.im.sch4.exe.StaticIntervalDSExecutor$execute$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
                C2371181HlB c2371181HlB = C2371181HlB.LJ;
                if (c2371181HlB.LIZ.size() > 0) {
                    c2371181HlB.LIZ(c2371181HlB.LIZJ.LJ());
                } else {
                    c2371181HlB.LIZLLL = false;
                }
            }
        }, j);
    }
}
