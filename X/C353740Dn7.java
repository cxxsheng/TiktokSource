package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353740Dn7 {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final BuyNowViewModel LIZ;
    public final Map<String, Object> LIZIZ;
    public volatile long LIZJ;
    public volatile long LIZLLL;
    public final EventActionImpl LJ;
    public final Set<String> LJFF;
    public boolean LJI;
    public final List<String> LJII;

    public final Map<String, Object> LIZJ() {
        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(this.LJ.LIZLLL());
        mutableMap.putAll(this.LIZIZ);
        return mutableMap;
    }

    public final void onSentOrderIdEvent() {
        String str;
        if (this.LIZ.a.LIZ()) {
            str = "a1.b25587.c5642.d1959";
        } else {
            str = "c5642.d1959";
        }
        LIZ("order_submit_success_yata", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", str)));
    }

    public C353740Dn7(BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new LinkedHashMap();
        this.LJ = new EventActionImpl();
        this.LJFF = new LinkedHashSet();
        this.LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b2298.c0.d0", "a1.b4943.c0.d0", "a1.b31.c0.d0", "a1.b32.c0.d0", "a1.b6871.c0.d0"});
    }

    public final void LIZLLL(String triggerOrigin) {
        Intrinsics.checkNotNullParameter(triggerOrigin, "triggerOrigin");
        LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "check_order_start"), TuplesKt.to("trigger_origin", triggerOrigin)));
    }

    public final void onSendTTPayEvent(Map<String, ? extends Object> map) {
        Object obj;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("payParams", map);
        if (map != null) {
            obj = map.get("service");
        } else {
            obj = null;
        }
        pairArr[1] = TuplesKt.to("service", obj);
        LIZ("wallet_cashier_ds_by_sdk_yata", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void onSendTTpaySuccessEvent(Integer num) {
        LIZ("wallet_cashier_sdk_by_ds", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", ""), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, ""), TuplesKt.to("result", 1), TuplesKt.to("service", Integer.valueOf(C337620D5h.LJI(num)))));
    }

    public final void LJI(boolean z) {
        String str;
        String str2;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(C350440Dhn.LIZ(this.LIZ.a.LJI), null);
        btmItemBuilder.withPageFinder(this.LIZ.a.LIZLLL);
        btmItemBuilder.setTargetPagesBtm(this.LJII);
        btmSDK.willJumpToNextPage(btmItemBuilder.build());
        if (z) {
            str = "order_pay_success";
        } else {
            str = "order_pay_fail";
        }
        if (this.LIZ.a.LIZ()) {
            str2 = "a1.b25587.c5642.d1959";
        } else {
            str2 = "c5642.d1959";
        }
        LIZ(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", str2)));
        if (this.LIZ.a.LIZ() && z) {
            LIZ("WALLET_CASHIER_PAY_FINISH_PAGE_IMP", MapsKt__MapsKt.emptyMap());
            LIZ("order_submit_success", MapsKt__MapsKt.emptyMap());
        }
    }

    public final void LIZIZ(String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.LJFF.contains(name)) {
            LIZ(name, params);
            this.LJFF.add(name);
        }
    }

    public final void LJII(String type, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("type", type);
        LIZ("trade_checkpoint", params);
    }

    public final void LJ(String str, String str2) {
        String str3;
        Pair[] pairArr = new Pair[3];
        String pageType = this.LIZ.a.LJI;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType.equals("continuePay")) {
            str3 = "a1.b25587.c0.d0";
        } else {
            str3 = "a1.b7411.c10310.d309439";
        }
        pairArr[0] = TuplesKt.to("btm", str3);
        pairArr[1] = TuplesKt.to("button_name", str);
        pairArr[2] = TuplesKt.to("button_action", str2);
        LIZ("ecom_module_click", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void LJFF(Integer num, String str) {
        LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "order_request_failed"), TuplesKt.to("desc", C352480Dl5.LIZ(this.LIZ.a)), TuplesKt.to("code", num), TuplesKt.to("message", str)));
    }

    public final void LIZ(String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        EventActionImpl eventActionImpl = this.LJ;
        PageFinder pageFinder = this.LIZ.a.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZIZ);
        linkedHashMap.putAll(params);
        if (this.LIZ.a.LIZIZ()) {
            if (Intrinsics.areEqual(name, "sku_action")) {
                linkedHashMap.put("sku_action_index", String.valueOf(this.LIZJ));
                this.LIZJ++;
            } else if (Intrinsics.areEqual(name, "sku_content_show")) {
                linkedHashMap.put("sku_action_index", String.valueOf(this.LIZLLL));
                this.LIZLLL++;
            }
        }
        eventActionImpl.nk0(pageFinder, name, linkedHashMap);
    }

    public final void onSendRulesFailedEvent(String str, String pageType, Boolean bool) throws JSONException {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(C350440Dhn.LIZ(pageType), null);
            btmItemBuilder.withPageFinder(this.LIZ.a.LIZLLL);
            btmItemBuilder.setTargetPagesBtm(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b2298", "a1.b4943", "a1.b31", "a1.b32"}));
            btmSDK.willJumpToNextPage(btmItemBuilder.build());
            LIZ("validate_rule_check_fail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("fail_reason", C337620D5h.LJIIIZ(str))));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", str);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, 2);
            jSONObject.put("type", "ORDER_SUBMIT_ERROR");
            LIZ("ies_ecommerce_fe_custom_log", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("detail", jSONObject)));
        }
    }

    public final void onSendTTPayFailEvent(int i, String str, Integer num) {
        LIZ("wallet_cashier_sdk_by_ds", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", Integer.valueOf(i)), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str), TuplesKt.to("result", 0), TuplesKt.to("service", Integer.valueOf(C337620D5h.LJI(num)))));
    }
}
