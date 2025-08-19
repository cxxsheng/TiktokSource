package X;

import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQ6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQ6 implements InterfaceC328930CoC {
    public final /* synthetic */ EventActionImpl a = new EventActionImpl();
    public final Set<C0DQ9> b = new LinkedHashSet();

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.X91(value);
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.initEventContext(params);
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.nk0(pageFinder, actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return this.a.LIZLLL();
    }

    public final void LIZ(C0DQ9 product, int i, BtmItemBuilder btmItemBuilder) {
        String strLJ;
        String strLJII;
        String str;
        C0DQD c0dqdLJI;
        Intrinsics.checkNotNullParameter(product, "product");
        int i2 = 1;
        if (this.b.contains(product)) {
            return;
        }
        this.b.add(product);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
        C0DQ7 c0dq7LIZIZ = product.LIZIZ();
        String strLIZIZ = null;
        if (c0dq7LIZIZ != null) {
            strLJ = c0dq7LIZIZ.LJ();
        } else {
            strLJ = null;
        }
        pairArr[1] = TuplesKt.to("product_id", strLJ);
        C0DQ7 c0dq7LIZIZ2 = product.LIZIZ();
        if (c0dq7LIZIZ2 == null || (strLJII = c0dq7LIZIZ2.LJII()) == null) {
            strLJII = "";
        }
        pairArr[2] = TuplesKt.to("recommend_info", strLJII);
        C0DQH c0dqhLIZ = product.LIZ();
        if (c0dqhLIZ != null) {
            str = c0dqhLIZ.LIZIZ;
        } else {
            str = null;
        }
        pairArr[3] = TuplesKt.to("request_id", str);
        C0DQ7 c0dq7LIZIZ3 = product.LIZIZ();
        if (c0dq7LIZIZ3 != null && (c0dqdLJI = c0dq7LIZIZ3.LJI()) != null) {
            strLIZIZ = c0dqdLJI.LIZIZ();
        }
        pairArr[4] = TuplesKt.to("reason_type", strLIZIZ);
        pairArr[5] = TuplesKt.to("list_type", "list_card");
        FeedCardUser feedCardUserLIZLLL = product.LIZLLL();
        if (feedCardUserLIZLLL == null || !feedCardUserLIZLLL.isLive()) {
            i2 = 0;
        }
        pairArr[6] = TuplesKt.to("is_live_product", Integer.valueOf(i2));
        Map<String, ? extends Object> params = MapsKt__MapsKt.mutableMapOf(pairArr);
        C342290DNg.LIZIZ(params, btmItemBuilder);
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LIZJ("show_product", params);
    }
}
