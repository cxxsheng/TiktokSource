package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DTW, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DTW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter == null) {
            return "";
        }
        return queryParameter;
    }

    @Deprecated(message = "跳转跟埋点分开调用，合在一起非常容易用错")
    public static Pair LIZ(String str, boolean z) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (str == null) {
            str = "";
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.valueOf(z));
        btmItemBuilder.withBtmPage(ECAppInfoService.INSTANCE.getCurrentActivity());
        return TuplesKt.to("btm_id", btmSDK.createBtmId(btmItemBuilder.build()));
    }

    public static int LJFF(Number number, boolean z) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (z) {
            return C357840Dtj.LIZIZ(Float.valueOf((number.floatValue() * (ScreenUtils.getScreenWidth() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density)) / 375));
        }
        return C357840Dtj.LIZIZ(number);
    }

    public static void LIZJ(String label, String str, Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (jSONObject != null) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("enable_common_ad_track"));
            if ((numValueOf == null || numValueOf.intValue() != 0) && jSONObject != null) {
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
                String strOptString = jSONObject.optString("tag");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                iEShoppingHostService.postAdEvent(strOptString, label, str, strOptString2, jSONObject.optString("log_extra"), map, null, null);
            }
        }
    }

    public static void LJ(String label, String str, String tag, Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (jSONObject != null) {
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("is_from_ad"));
            if ((numValueOf == null || numValueOf.intValue() != 0) && jSONObject != null) {
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
                String strOptString = jSONObject.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                iEShoppingHostService.postAdEvent(tag, label, str, strOptString, jSONObject.optString("log_extra"), map, null, null);
            }
        }
    }
}
