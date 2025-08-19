package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.CommandGood;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15nE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20666915nE {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fecom_share_product_lynx_card%2FshareProductReflowWindow%2Ftemplate.js";
        }
        return (String) callScope.getCallResult().value;
    }

    public static String LIZJ(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static String LIZ(CommandGood goods, String shareUserName, String beforeReturnData, String userId) throws JSONException {
        Object objFirstOrNull;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(goods, "goods");
        Intrinsics.checkNotNullParameter(shareUserName, "shareUserName");
        Intrinsics.checkNotNullParameter(beforeReturnData, "beforeReturnData");
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        UrlModel img = goods.getImg();
        if (img != null && (urlList = img.getUrlList()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
        } else {
            objFirstOrNull = null;
        }
        jSONObject2.put("goods_image", objFirstOrNull);
        jSONObject2.put(MiPushMessage.KEY_TITLE, goods.getTitle());
        jSONObject2.put("min_price", LIZJ(goods.getMinPrice()));
        jSONObject2.put("sales", String.valueOf(goods.getSales()));
        jSONObject2.put("max_price", LIZJ(goods.getMaxPrice()));
        jSONObject2.put("base_min_price", LIZJ(goods.getBaseMinPrice()));
        jSONObject2.put("base_price_prefix", goods.getBasePricePrefix());
        jSONObject2.put("discount_min_price", LIZJ(goods.getDiscountMinPrice()));
        jSONObject2.put("discount_price_prefix", goods.getDiscountPricePrefix());
        jSONObject2.put("marking_price", LIZJ(goods.getMarkingPrice()));
        jSONObject2.put("share_user_name", shareUserName);
        jSONObject2.put("extra_info", beforeReturnData);
        jSONObject2.put("user_id", userId);
        jSONObject.put("goods_reflow_window", jSONObject2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
