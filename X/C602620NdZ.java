package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.store.common.datachannel.ECSShopSourceMethod;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602620NdZ {
    public static final C602620NdZ LIZJ = new C602620NdZ();
    public final /* synthetic */ C602740Ndl LIZ = new Object() { // from class: X.0Ndl
    };
    public final /* synthetic */ C0DTU LIZIZ = new C0DTU();

    public final void LIZ(Context context, String currentPromotionId, String enterFrom, String str, String kolId, String secKolId, String str2, Integer num, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7, boolean z, String str8, String str9, long j, Boolean bool, Map map, String str10, String str11, String str12, Integer num2, String str13, String str14, String str15) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(secKolId, "secKolId");
        this.LIZIZ.LIZ(context, currentPromotionId, enterFrom, str, kolId, secKolId, str2, num, str3, str4, str5, str6, jSONObject, str7, z, str8, str9, j, bool, map, str10, str11, str12, num2, str13, str14, str15);
    }

    public final void LIZIZ(Context context, String schema, String followStatus, JSONObject entranceInfo, Map map, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        this.LIZIZ.LIZIZ(context, schema, followStatus, entranceInfo, map, str, num, z);
    }

    public final void LIZJ(Activity activity, List<String> awemeIds, String sessionId, ViewGroup viewGroup, C602610NdY require, String str, Function1<? super String, Unit> exitCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(require, "require");
        Intrinsics.checkNotNullParameter(exitCallback, "exitCallback");
        getClass();
        if (activity != null) {
            JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("carrier_source", "store_page"), JsonDslUtilKt.objto("store_type", require.LIZ.getDes()), JsonDslUtilKt.objto("source_method", require.LIZIZ.getDes()));
            C0NYP.LIZJ(activity, jSONObjectJsonObj);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectLIZLLL = C0NYP.LIZLLL(activity);
            if (jSONObjectLIZLLL == null) {
                jSONObjectLIZLLL = new JSONObject();
            }
            jSONObject.put("ecom_scene_id", jSONObjectLIZLLL.optString("ecom_scene_id"));
            jSONObject.put("entrance_info", jSONObjectJsonObj);
            if (Intrinsics.areEqual(require.LIZIZ.getDes(), ECSShopSourceMethod.STORE_SHOP_HEAD_INFO.getDes())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(require.LIZIZ.getDes());
                sb.append('_');
                sb.append(sessionId);
                jSONObject.put("enter_from", StringBuilderCache.release(sb));
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            IECVideoHostService iECHostVideoService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostVideoService();
            if (iECHostVideoService != null) {
                JSONObject jSONObjectLIZLLL2 = C0NYP.LIZLLL(activity);
                if (jSONObjectLIZLLL2 == null) {
                    jSONObjectLIZLLL2 = new JSONObject();
                }
                String strOptString = jSONObjectLIZLLL2.optString("search_params");
                if (strOptString == null) {
                    strOptString = "";
                }
                iECHostVideoService.enterDetailWithAwemeList(activity, awemeIds, sessionId, strOptString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, viewGroup, null, str, exitCallback);
            }
        }
    }
}
