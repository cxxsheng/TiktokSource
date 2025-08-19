package Y;

import X.C0ZHL;
import X.C897930Z4i;
import X.InterfaceC1215000hc7;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes15.dex */
public class ACallableS10S0500000_21 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final Object call$0(ACallableS10S0500000_21 aCallableS10S0500000_21) {
        String strLJI;
        String strLJJZ;
        String searchFrom;
        String strLJIIIIZZ;
        SearchResultParam searchResultParamLJIIIZ;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhl = ((FoldCardManager) aCallableS10S0500000_21.l1).r;
        String strLJ = null;
        if (c0zhl != null) {
            strLJI = C897930Z4i.LJI(c0zhl);
        } else {
            strLJI = null;
        }
        eventMapBuilder.appendParam("enter_from", strLJI);
        ((EventMapBuilder) aCallableS10S0500000_21.l0).appendParam("impr_id", aCallableS10S0500000_21.l2);
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        InterfaceC1215000hc7 interfaceC1215000hc7 = ((FoldCardManager) aCallableS10S0500000_21.l1).f9531O;
        if (interfaceC1215000hc7 != null) {
            strLJJZ = interfaceC1215000hc7.LJJZ();
        } else {
            strLJJZ = null;
        }
        eventMapBuilder2.appendParam("generate_status", strLJJZ);
        EventMapBuilder eventMapBuilder3 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhl2 = ((FoldCardManager) aCallableS10S0500000_21.l1).r;
        if (c0zhl2 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhl2)) != null) {
            searchFrom = searchResultParamLJIIIZ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        eventMapBuilder3.appendParam("enter_method", searchFrom);
        EventMapBuilder eventMapBuilder4 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhl3 = ((FoldCardManager) aCallableS10S0500000_21.l1).r;
        if (c0zhl3 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl3);
        } else {
            strLJIIIIZZ = null;
        }
        eventMapBuilder4.appendParam("search_id", strLJIIIIZZ);
        EventMapBuilder eventMapBuilder5 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhl4 = ((FoldCardManager) aCallableS10S0500000_21.l1).r;
        if (c0zhl4 != null) {
            strLJ = C897930Z4i.LJ(c0zhl4);
        }
        eventMapBuilder5.appendParam("search_keyword", strLJ);
        ((EventMapBuilder) aCallableS10S0500000_21.l0).appendParam("search_result_id", aCallableS10S0500000_21.l3);
        ((EventMapBuilder) aCallableS10S0500000_21.l0).appendParam("token_type", aCallableS10S0500000_21.l4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_expand_button_click", ((EventMapBuilder) aCallableS10S0500000_21.l0).builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager$mobTipsClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS10S0500000_21 aCallableS10S0500000_21) {
        String strLJI;
        String strLJJZ;
        String searchFrom;
        String strLJIIIIZZ;
        SearchResultParam searchResultParamLJIIIZ;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhlB0 = ((TopOneCardModule) aCallableS10S0500000_21.l1).B0();
        String strLJ = null;
        if (c0zhlB0 != null) {
            strLJI = C897930Z4i.LJI(c0zhlB0);
        } else {
            strLJI = null;
        }
        eventMapBuilder.appendParam("enter_from", strLJI);
        ((EventMapBuilder) aCallableS10S0500000_21.l0).appendParam("impr_id", aCallableS10S0500000_21.l2);
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        InterfaceC1215000hc7 interfaceC1215000hc7 = ((TopOneCardModule) aCallableS10S0500000_21.l1).Q;
        if (interfaceC1215000hc7 != null) {
            strLJJZ = interfaceC1215000hc7.LJJZ();
        } else {
            strLJJZ = null;
        }
        eventMapBuilder2.appendParam("generate_status", strLJJZ);
        EventMapBuilder eventMapBuilder3 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhlB02 = ((TopOneCardModule) aCallableS10S0500000_21.l1).B0();
        if (c0zhlB02 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02)) != null) {
            searchFrom = searchResultParamLJIIIZ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        eventMapBuilder3.appendParam("enter_method", searchFrom);
        EventMapBuilder eventMapBuilder4 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhlB03 = ((TopOneCardModule) aCallableS10S0500000_21.l1).B0();
        if (c0zhlB03 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB03);
        } else {
            strLJIIIIZZ = null;
        }
        eventMapBuilder4.appendParam("search_id", strLJIIIIZZ);
        EventMapBuilder eventMapBuilder5 = (EventMapBuilder) aCallableS10S0500000_21.l0;
        C0ZHL c0zhlB04 = ((TopOneCardModule) aCallableS10S0500000_21.l1).B0();
        if (c0zhlB04 != null) {
            strLJ = C897930Z4i.LJ(c0zhlB04);
        }
        eventMapBuilder5.appendParam("search_keyword", strLJ);
        ((EventMapBuilder) aCallableS10S0500000_21.l0).appendParam("search_result_id", aCallableS10S0500000_21.l3);
        ((EventMapBuilder) aCallableS10S0500000_21.l0).appendParam("token_type", aCallableS10S0500000_21.l4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_expand_button_click", ((EventMapBuilder) aCallableS10S0500000_21.l0).builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule$mobTipsClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS10S0500000_21(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
