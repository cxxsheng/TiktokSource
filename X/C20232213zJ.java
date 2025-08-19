package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13zJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20232213zJ {
    public final LinkedList<C1690670tzK> LIZ = new LinkedList<>();
    public String LIZIZ;
    public String LIZJ;
    public C1690670tzK LIZLLL;

    public final C1690670tzK LIZ() {
        C1690670tzK c1690670tzKPollFirst;
        if (this.LIZ.size() >= 8 && (c1690670tzKPollFirst = this.LIZ.pollFirst()) != null) {
            c1690670tzKPollFirst.release();
        }
        C1690670tzK c1690670tzKLIZIZ = C1690690tzM.LIZIZ(ISimPlayerService.Companion.get().createPlayer());
        this.LIZ.offerLast(c1690670tzKLIZIZ);
        return c1690670tzKLIZIZ;
    }

    public final void LIZIZ(C1690670tzK c1690670tzK) {
        if (c1690670tzK == null || Intrinsics.areEqual(c1690670tzK, this.LIZLLL)) {
            return;
        }
        try {
            c1690670tzK.release();
            this.LIZ.remove(c1690670tzK);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.str.pl.pla56", "rec14pla", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZ("StrategyPlayerPool", e.toString());
        }
    }
}
