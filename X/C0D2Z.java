package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.abilities.PDPOptional;
import com.bytedance.android.ec.common.api.abilities.PDPRequired;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2Z implements InterfaceC328930CoC {
    public final /* synthetic */ EventActionImpl a;
    public final boolean b;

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

    public C0D2Z(PDPRequired pdpRequired, PDPOptional pdpOptional) {
        Intrinsics.checkNotNullParameter(pdpRequired, "pdpRequired");
        Intrinsics.checkNotNullParameter(pdpOptional, "pdpOptional");
        EventActionImpl eventActionImpl = new EventActionImpl();
        this.a = eventActionImpl;
        this.b = ShoppingAbilitiesAB.INSTANCE.enablePdpPreload();
        Map<String, ? extends Object> paramsMap = MapsKt__MapsKt.mapOf(TuplesKt.to("promotion_id", pdpRequired.getPromotionId()), TuplesKt.to("enter_from", pdpRequired.getEnterFrom()));
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        eventActionImpl.LIZ(paramsMap);
        Map<String, ? extends Object> paramsMap2 = MapsKt__MapsKt.mapOf(TuplesKt.to("source_type", pdpOptional.getSourceType()), TuplesKt.to("enter_method", pdpOptional.getEnterMethod()), TuplesKt.to("ecom_entrance_form", pdpOptional.getEComEntranceForm()), TuplesKt.to("room_id", pdpOptional.getRoomId()), TuplesKt.to("item_id", pdpOptional.getItemId()), TuplesKt.to("author_id", pdpOptional.getAuthorId()), TuplesKt.to("sec_author_id", pdpOptional.getSecAuthorId()), TuplesKt.to("product_id", pdpOptional.getProductId()), TuplesKt.to("creative_id", pdpOptional.getCreativeId()), TuplesKt.to("shop_id", pdpOptional.getShopId()), TuplesKt.to("meta_param", pdpOptional.getMetaParam()), TuplesKt.to("request_additions", pdpOptional.getRequestAdditions()));
        Intrinsics.checkNotNullParameter(paramsMap2, "paramsMap");
        eventActionImpl.LIZ(paramsMap2);
    }

    public final void LIZ(int i, String str, String str2) {
        Map<String, ? extends Object> params = MapsKt__MapsKt.mapOf(TuplesKt.to("result_state", Integer.valueOf(i)), TuplesKt.to("result_reason", str), TuplesKt.to("result_message", str2));
        if (this.b) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.a.LIZJ("shopping_abilities_pdp_preload_result", params);
        }
    }

    public final void LIZIZ(int i, String str, String str2) {
        Map<String, ? extends Object> params = MapsKt__MapsKt.mapOf(TuplesKt.to("result_state", Integer.valueOf(i)), TuplesKt.to("result_reason", str), TuplesKt.to("result_message", str2));
        if (this.b) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.a.LIZJ("shopping_abilities_pdp_start_result", params);
        }
    }
}
