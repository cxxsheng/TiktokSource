package Y;

import X.C1963007fl;
import X.C1GPE;
import X.C2352821Gwf;
import com.bytedance.android.live.core.i18n.I18nUpdateManager;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidCountDownTimerAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidReplayCountDownTimerAbility;
import io.reactivex.functions.Action;
import java.util.ArrayList;

/* loaded from: classes48.dex */
public class AActionS609S0100000_51 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public static final void run$0(AActionS609S0100000_51 aActionS609S0100000_51) {
        ((C2352821Gwf) aActionS609S0100000_51.l0).E = null;
    }

    public static final void run$1(AActionS609S0100000_51 aActionS609S0100000_51) {
        ((I18nUpdateManager) aActionS609S0100000_51.l0).LIZLLL = false;
    }

    public static final void run$2(AActionS609S0100000_51 aActionS609S0100000_51) {
        C1963007fl.LIZ((ArrayList) aActionS609S0100000_51.l0);
    }

    public static final void run$3(AActionS609S0100000_51 aActionS609S0100000_51) {
        C1963007fl.LIZ((ArrayList) aActionS609S0100000_51.l0);
    }

    public static final void run$4(AActionS609S0100000_51 aActionS609S0100000_51) {
        C1963007fl.LIZ((ArrayList) aActionS609S0100000_51.l0);
    }

    public static final void run$5(AActionS609S0100000_51 aActionS609S0100000_51) {
        C1963007fl.LIZ((ArrayList) aActionS609S0100000_51.l0);
    }

    public static final void run$6(AActionS609S0100000_51 aActionS609S0100000_51) {
        ((C1GPE) aActionS609S0100000_51.l0).LIZLLL = false;
    }

    public static final void run$7(AActionS609S0100000_51 aActionS609S0100000_51) {
        ((C1GPE) aActionS609S0100000_51.l0).LIZLLL = false;
    }

    public static final void run$8(AActionS609S0100000_51 aActionS609S0100000_51) {
        ((PaidCountDownTimerAbility) aActionS609S0100000_51.l0).release();
    }

    public static final void run$9(AActionS609S0100000_51 aActionS609S0100000_51) {
        ((PaidReplayCountDownTimerAbility) aActionS609S0100000_51.l0).release();
    }

    public AActionS609S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
