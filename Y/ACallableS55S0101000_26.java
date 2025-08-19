package Y;

import X.C1168430gP0;
import X.C1168450gP2;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.search.mob.SugArrowClickMobEvent;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ACallableS55S0101000_26 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object call$0(ACallableS55S0101000_26 aCallableS55S0101000_26) {
        SugArrowClickMobEvent sugArrowClickMobEvent = new SugArrowClickMobEvent();
        sugArrowClickMobEvent.LJJIJIL(((SearchSugEntity) aCallableS55S0101000_26.l0).LJI().getId());
        sugArrowClickMobEvent.LLIIL("sug");
        sugArrowClickMobEvent.LLIIJLIL(Integer.valueOf(aCallableS55S0101000_26.i1));
        sugArrowClickMobEvent.LLIIIZ(((SearchSugEntity) aCallableS55S0101000_26.l0).LIZ());
        sugArrowClickMobEvent.LLF("normal_sug");
        sugArrowClickMobEvent.appendExtraParams(((SearchSugEntity) aCallableS55S0101000_26.l0).LIZIZ());
        sugArrowClickMobEvent.post();
        return null;
    }

    public static final Object call$1(ACallableS55S0101000_26 aCallableS55S0101000_26) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", aCallableS55S0101000_26.i1);
        C1168430gP0 c1168430gP0 = (C1168430gP0) aCallableS55S0101000_26.l0;
        if (c1168430gP0 != null) {
            jSONObject.put("how_long_have_app_launched", c1168430gP0.LJIIJJI - C1168450gP2.LIZJ);
            if (c1168430gP0.LJIIJ <= 0) {
                c1168430gP0.LJIIJ = System.currentTimeMillis();
            }
            jSONObject.put("first_frame", c1168430gP0.LJIIJ - c1168430gP0.LJIIJJI);
            jSONObject.put("before_container", c1168430gP0.LJ - c1168430gP0.LJIIJJI);
            jSONObject.put("container_init", c1168430gP0.LJFF - c1168430gP0.LJ);
            jSONObject.put("container_engine", c1168430gP0.LJII - c1168430gP0.LJI);
            jSONObject.put("global_props", c1168430gP0.LJIIIZ - c1168430gP0.LJIIIIZZ);
            jSONObject.put("type", c1168430gP0.LJIJJ);
            jSONObject.put("lynx_load_model_success", c1168430gP0.LIZIZ - c1168430gP0.LIZLLL);
            jSONObject.put("kit_view_create", c1168430gP0.LIZJ - c1168430gP0.LIZIZ);
            jSONObject.put("lynx_load_success", c1168430gP0.LIZ - c1168430gP0.LIZJ);
            jSONObject.put("lynx_render_cost", c1168430gP0.LIZ - c1168430gP0.LIZLLL);
            jSONObject.put("start_to_activity_create", c1168430gP0.LJIIL - c1168430gP0.LJIIJJI);
            jSONObject.put("activity_create", c1168430gP0.LJIILIIL);
            jSONObject.put("start_to_activity_start", c1168430gP0.LJIILJJIL - c1168430gP0.LJIIJJI);
            jSONObject.put("activity_start", c1168430gP0.LJIILL);
            jSONObject.put("start_to_activity_resume", c1168430gP0.LJIILLIIL - c1168430gP0.LJIIJJI);
            jSONObject.put("activity_resume", c1168430gP0.LJIIZILJ);
            jSONObject.put("activity_create_to_fragment_create", c1168430gP0.LJIJ - c1168430gP0.LJIIL);
            jSONObject.put("intermediate_fragment", c1168430gP0.LJIJI);
            jSONObject.put("fragment_created_to_lynx_load", c1168430gP0.LIZLLL - (c1168430gP0.LJIJ + c1168430gP0.LJIJI));
            jSONObject.put("is_saas", 1);
        }
        TerminalMonitor.monitorCommonLog("search_intermediate_show_monitor", jSONObject);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_intermediate_show_monitor", jSONObject, "com.ss.android.ugc.aweme.search.common.mob.ECSearchIntermediatePageShowEventTracker", "com.ss.android.ugc.aweme.search.common.mob.ECSearchIntermediatePageShowEventTracker$end$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS55S0101000_26(int i, Object obj, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
