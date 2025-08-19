package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224330hrA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, View view, String str, String shopId, String btm) {
        PageFinder pageFinderVia;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(btm, "btm");
        ECUrlBuilder eCUrlBuilder = new ECUrlBuilder("//aweme/scan");
        eCUrlBuilder.addParam("finishAfterScan", "false");
        eCUrlBuilder.addParam("scan_fragment_tags", "2");
        eCUrlBuilder.addParam("enter_from", "discovery");
        eCUrlBuilder.addParam("search_from", "search_store");
        eCUrlBuilder.addParam("enter_from_second", str);
        eCUrlBuilder.addParam("previous_page", "shop");
        eCUrlBuilder.addParam("enable_goods_scan", ProfileManager.VERSION);
        eCUrlBuilder.addParam("scan_type", "2");
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[6];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("photo_search_previous_page", "shop");
        if (str == null) {
            str = "";
        }
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("enter_from_second", str);
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("search_entrance", "shop_photo_search");
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("search_type", "search_store");
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("shop_id", shopId);
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("search_channel", "ecom_mms_goods_shop");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eCUrlBuilder.addParam("search_scan_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strBuild = eCUrlBuilder.build();
        if (view != null) {
            pageFinderVia = PageFinder.via(view);
        } else {
            pageFinderVia = PageFinder.via(context);
        }
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Intrinsics.checkNotNull(pageFinderVia);
        eCRouterService.openSchema(context, C605970Niy.LIZ(null, pageFinderVia, strBuild, btm));
    }
}
