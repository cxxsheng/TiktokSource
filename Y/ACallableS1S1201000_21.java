package Y;

import X.C0ZHL;
import X.C850710XIs;
import X.C897930Z4i;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes15.dex */
public class ACallableS1S1201000_21 implements Callable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static final Object call$0(ACallableS1S1201000_21 aCallableS1S1201000_21) {
        String strLJIIIIZZ;
        ((EventMapBuilder) aCallableS1S1201000_21.l1).appendParam("btn_type", aCallableS1S1201000_21.s0);
        ((EventMapBuilder) aCallableS1S1201000_21.l1).appendParam("btm", "a1128.b9768.c222587.d0");
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS1S1201000_21.l1;
        C0ZHL c0zhl = (C0ZHL) aCallableS1S1201000_21.l2;
        if (c0zhl != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
        } else {
            strLJIIIIZZ = null;
        }
        eventMapBuilder.appendParam("search_id", strLJIIIIZZ);
        ((EventMapBuilder) aCallableS1S1201000_21.l1).appendParam("height", C850710XIs.LIZLLL(aCallableS1S1201000_21.i3));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_top1_container_btn_show", ((EventMapBuilder) aCallableS1S1201000_21.l1).builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper$searchTop1ContainerBtnShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S1201000_21 aCallableS1S1201000_21) {
        String strLJIIIIZZ;
        ((EventMapBuilder) aCallableS1S1201000_21.l1).appendParam("btn_type", aCallableS1S1201000_21.s0);
        ((EventMapBuilder) aCallableS1S1201000_21.l1).appendParam("btm", "a1128.b9768.c222587.d0");
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS1S1201000_21.l1;
        C0ZHL c0zhl = (C0ZHL) aCallableS1S1201000_21.l2;
        if (c0zhl != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
        } else {
            strLJIIIIZZ = null;
        }
        eventMapBuilder.appendParam("search_id", strLJIIIIZZ);
        ((EventMapBuilder) aCallableS1S1201000_21.l1).appendParam("height", C850710XIs.LIZLLL(aCallableS1S1201000_21.i3));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_top1_container_btn_click", ((EventMapBuilder) aCallableS1S1201000_21.l1).builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.mob.TopOneMobHelper$searchTopOneContainerBtnClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS1S1201000_21(EventMapBuilder eventMapBuilder, String str, C0ZHL c0zhl, int i, int i2) {
        this.$t = i2;
        this.l1 = eventMapBuilder;
        this.s0 = str;
        this.l2 = c0zhl;
        this.i3 = i;
    }
}
