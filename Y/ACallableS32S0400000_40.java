package Y;

import X.C13GA;
import X.C13GG;
import X.C13GH;
import X.C13GQ;
import X.C13GU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_core.rerank.RankRealService;
import com.bytedance.dolphin_core.rerank.RankScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class ACallableS32S0400000_40 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS32S0400000_40 aCallableS32S0400000_40) {
        ((C13GA) aCallableS32S0400000_40.l1).LIZIZ(new C13GH(aCallableS32S0400000_40));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS32S0400000_40 aCallableS32S0400000_40) {
        try {
            ((C13GA) aCallableS32S0400000_40.l1).LIZIZ(new C13GG(aCallableS32S0400000_40));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dolphin_core.rer.RankRealService$startRankTask$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ((C13GQ) aCallableS32S0400000_40.l3).onFailed(e);
            RankRealService rankRealService = (RankRealService) aCallableS32S0400000_40.l0;
            C13GA c13ga = (C13GA) aCallableS32S0400000_40.l1;
            C13GU c13gu = new C13GU();
            c13gu.LIZ = "pipeline_exception";
            c13gu.LIZJ = e.getMessage();
            rankRealService.reportFailEvent(c13ga, c13gu);
        }
        return Unit.INSTANCE;
    }

    public ACallableS32S0400000_40(RankRealService rankRealService, C13GA c13ga, RankScene rankScene, C13GQ c13gq, int i) {
        this.$t = i;
        this.l0 = rankRealService;
        this.l1 = c13ga;
        this.l2 = rankScene;
        this.l3 = c13gq;
    }
}
