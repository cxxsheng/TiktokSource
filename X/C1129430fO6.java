package X;

import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fO6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129430fO6 {
    public final C1130850fQO LIZ;
    public InterfaceC1129470fOA LIZIZ;
    public final InterfaceC1129440fO7 LIZJ;
    public final InterfaceC1129480fOB LIZLLL;
    public final InterfaceC1128650fMq LJ;

    public final IPendant LIZ(String key) {
        InterfaceC1129700fOX interfaceC1129700fOX;
        InterfaceC1131990fSE interfaceC1131990fSE;
        InterfaceC1102320egN interfaceC1102320egN;
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ.updateTotalCount(this.LIZ.LIZJ * 1000);
        this.LIZJ.setKey(key);
        InterfaceC1129440fO7 interfaceC1129440fO7 = this.LIZJ;
        if ((interfaceC1129440fO7 instanceof InterfaceC1102320egN) && (interfaceC1102320egN = (InterfaceC1102320egN) interfaceC1129440fO7) != null) {
            interfaceC1129440fO7.LJIILJJIL(interfaceC1102320egN);
        }
        InterfaceC1129440fO7 interfaceC1129440fO72 = this.LIZJ;
        if ((interfaceC1129440fO72 instanceof InterfaceC1131990fSE) && (interfaceC1131990fSE = (InterfaceC1131990fSE) interfaceC1129440fO72) != null) {
            interfaceC1129440fO72.LJIIIIZZ(interfaceC1131990fSE);
        }
        this.LIZLLL.setKey(key);
        InterfaceC1129480fOB interfaceC1129480fOB = this.LIZLLL;
        if ((interfaceC1129480fOB instanceof InterfaceC1129700fOX) && (interfaceC1129700fOX = (InterfaceC1129700fOX) interfaceC1129480fOB) != null) {
            interfaceC1129480fOB.LJIJJLI(interfaceC1129700fOX);
        }
        this.LJ.setKey(key);
        IPendant iPendantLIZLLL = PendantFactoryImpl.LJII().LIZLLL(this, key);
        iPendantLIZLLL.updatePendantState(this.LIZ.LIZIZ, true);
        return iPendantLIZLLL;
    }

    public C1129430fO6(C1130850fQO pendantConfig, C1130820fQL viewCreator, C1131780fRt timerPipeline, InterfaceC1129480fOB awardPipeline, InterfaceC1128650fMq animationPipeline) {
        Intrinsics.checkNotNullParameter(pendantConfig, "pendantConfig");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        Intrinsics.checkNotNullParameter(timerPipeline, "timerPipeline");
        Intrinsics.checkNotNullParameter(awardPipeline, "awardPipeline");
        Intrinsics.checkNotNullParameter(animationPipeline, "animationPipeline");
        this.LIZ = pendantConfig;
        this.LIZIZ = viewCreator;
        this.LIZJ = timerPipeline;
        this.LIZLLL = awardPipeline;
        this.LJ = animationPipeline;
    }
}
