package Y;

import X.C1HO6;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import io.reactivex.functions.Action;
import java.util.List;

/* loaded from: classes48.dex */
public class AActionS423S0200000_51 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void run$0(AActionS423S0200000_51 aActionS423S0200000_51) {
        ((ExplainCardWidgetController) aActionS423S0200000_51.l0).LIZ(null, ((ECUIPromotion) aActionS423S0200000_51.l1).getPromotionId());
    }

    public static final void run$1(AActionS423S0200000_51 aActionS423S0200000_51) {
        ((RelatedCardWidgetController) aActionS423S0200000_51.l0).LIZ(((ECUIPromotion) aActionS423S0200000_51.l1).getPromotionId(), null);
    }

    public static final void run$2(AActionS423S0200000_51 aActionS423S0200000_51) {
        C1HO6 c1ho6 = (C1HO6) aActionS423S0200000_51.l0;
        List list = (List) aActionS423S0200000_51.l1;
        c1ho6.getClass();
        C1HO6.LIZ(list);
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.SAVE_DRAFT;
        if (c1ho6.LJII(state)) {
            IAnchorBacktrackService.State state2 = IAnchorBacktrackService.State.DONE;
            c1ho6.LJIIJ(state, state2);
            c1ho6.LJIIJ(state2, IAnchorBacktrackService.State.IDLE);
        }
    }

    public static final void run$3(AActionS423S0200000_51 aActionS423S0200000_51) {
        C1HO6 c1ho6 = (C1HO6) aActionS423S0200000_51.l0;
        List list = (List) aActionS423S0200000_51.l1;
        c1ho6.getClass();
        C1HO6.LIZ(list);
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.DOWNLOAD;
        if (c1ho6.LJII(state)) {
            IAnchorBacktrackService.State state2 = IAnchorBacktrackService.State.DONE;
            c1ho6.LJIIJ(state, state2);
            c1ho6.LJIIJ(state2, IAnchorBacktrackService.State.IDLE);
        }
    }

    public AActionS423S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
