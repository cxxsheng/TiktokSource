package X;

import com.bytedance.android.live.core.utils.StateMachine;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PVB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PVB extends C0PVD {
    public final StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> LIZ;

    @Override // X.C0PVD
    public final void LIZJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
    }

    @Override // X.C0PVD
    public final void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
    }

    public C0PVB(StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachine) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.LIZ = stateMachine;
    }

    public final void LJIIIZ(AbstractC650090PVc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.transition(event, null);
    }

    @Override // X.C0PVD
    public final void LJFF(C0PV8 seiModel) {
        String strLJII;
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        int iLJJIIJ = seiModel.LJJIIJ();
        if (iLJJIIJ != 0) {
            if (iLJJIIJ == 1) {
                C269910AbC c269910AbCLJIL = seiModel.LJIL();
                if (c269910AbCLJIL == null || (strLJII = c269910AbCLJIL.LJII()) == null) {
                    strLJII = "";
                }
                if (strLJII.length() == 0) {
                    LJIIIZ(C0PVL.LIZJ);
                    return;
                } else {
                    LJIIIZ(new C650190PVm(C269900AbB.LIZLLL(seiModel)));
                    return;
                }
            }
            return;
        }
        LJIIIZ(C0PVL.LIZJ);
    }

    @Override // X.C0PVD
    public final void LJI(C0PV8 seiModel, JSONObject sourceSei) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        Intrinsics.checkNotNullParameter(sourceSei, "sourceSei");
        int iLIZLLL = seiModel.LIZLLL();
        int i = 0;
        if (iLIZLLL != 0) {
            if (iLIZLLL != 3) {
                if (iLIZLLL != 4) {
                    if (iLIZLLL != 5) {
                        if (iLIZLLL == 6) {
                            LJIIIZ(C0PVL.LIZJ);
                            return;
                        }
                        return;
                    }
                    LJIIIZ(new C0PVJ(null));
                    return;
                }
                LJIIIZ(new C0PVI(i));
                return;
            }
            LJIIIZ(new C651240PZn(C269900AbB.LIZLLL(seiModel), seiModel, (long) ((seiModel.LJJI() + seiModel.LJIIL()) * 1000)));
            return;
        }
        List<C0AEK> listLJIIJJI = seiModel.LJIIJJI();
        if (listLJIIJJI == null || listLJIIJJI.size() <= 0) {
            return;
        }
        LJIIIZ(new C651240PZn(C269900AbB.LIZLLL(seiModel), seiModel, (long) ((seiModel.LJJI() + seiModel.LJIIL()) * 1000)));
    }
}
