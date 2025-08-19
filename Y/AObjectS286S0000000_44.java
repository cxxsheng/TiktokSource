package Y;

import X.C19FN;
import X.C21550519Fk;
import X.C21551219Fr;
import X.C21551419Ft;
import X.C21552919Gi;
import X.InterfaceC21554019Gt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.live_ad.room.bottom_right.BottomRightWidgetState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes40.dex */
public class AObjectS286S0000000_44 implements Observer {
    public final int $t;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public AObjectS286S0000000_44(int i) {
        this.$t = i;
    }

    public static final void onChanged$1(AObjectS286S0000000_44 aObjectS286S0000000_44, Object obj) {
        C21551219Fr c21551219Fr = (C21551219Fr) obj;
        if (c21551219Fr != null && c21551219Fr.LJII() - c21551219Fr.LIZJ() >= 0) {
            C21551419Ft.LIZJ(new C21550519Fk(c21551219Fr, c21551219Fr.LJIIJ));
        }
    }

    public static final void onChanged$0(AObjectS286S0000000_44 aObjectS286S0000000_44, Object obj) {
        C19FN c19fn;
        boolean z;
        BottomRightWidgetState bottomRightWidgetState;
        String strLIZJ;
        String strLIZLLL;
        C19FN c19fn2;
        LiveAdItem liveAdItem = (LiveAdItem) obj;
        List<InterfaceC21554019Gt> list = C21552919Gi.LIZ;
        if (liveAdItem != null) {
            Map<String, C19FN> cardsInfo = liveAdItem.getCardsInfo();
            if (cardsInfo != null) {
                c19fn = cardsInfo.get("6");
            } else {
                c19fn = null;
            }
            C21552919Gi.LIZIZ = c19fn;
            if (c19fn != null && c19fn.LJIIJ()) {
                z = true;
            } else {
                z = false;
            }
            C21552919Gi.LIZLLL = z;
            if (!z && (c19fn2 = C21552919Gi.LIZIZ) != null) {
                c19fn2.LJIJJLI();
            }
            C19FN c19fn3 = C21552919Gi.LIZIZ;
            if (c19fn3 == null || (((strLIZJ = c19fn3.LIZJ()) == null || strLIZJ.length() == 0) && ((strLIZLLL = c19fn3.LIZLLL()) == null || strLIZLLL.length() == 0))) {
                bottomRightWidgetState = BottomRightWidgetState.INVALID;
            } else if (!C21552919Gi.LIZLLL) {
                bottomRightWidgetState = BottomRightWidgetState.SHOW;
            } else {
                bottomRightWidgetState = BottomRightWidgetState.DISMISS;
            }
            C21552919Gi.LIZJ = bottomRightWidgetState;
            Iterator it = ((ArrayList) C21552919Gi.LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC21554019Gt) it.next()).LIZLLL(C21552919Gi.LIZJ);
            }
        }
    }
}
