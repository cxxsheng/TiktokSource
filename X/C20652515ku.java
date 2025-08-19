package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20652515ku {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fecom_share_product_lynx_card%2FshareProductQR%2Ftemplate.js";
        }
        return (String) callScope.getCallResult().value;
    }

    public static String LIZ(Context context, SharePackage sharePackage) throws JSONException {
        UrlModel urlModel;
        String string;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle extras = sharePackage.getExtras();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(MiPushMessage.KEY_TITLE, extras.getString(MiPushMessage.KEY_TITLE));
            jSONObject2.put("share_price_desc", extras.getString("share_price_desc"));
            jSONObject2.put("share_price", extras.getString("share_price"));
            Serializable serializable = extras.getSerializable("video_cover");
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            if (urlModel == null || (urlList = urlModel.getUrlList()) == null || (string = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                string = extras.getString("goods_image");
            }
            jSONObject2.put("goods_image", string);
            jSONObject2.put("container_height", UnitUtils.px2dp(ScreenUtils.getFullScreenHeight(context)) - UnitUtils.px2dp(DeviceUtils.getNavigationBarHeight(context) + UIUtils.getStatusBarHeight(context)));
            jSONObject2.put("user_id", ECUserService.INSTANCE.getCurrentUserId());
            jSONObject2.put("extra_info", extras.getString("before_share_data"));
            jSONObject2.put("is_market_panel", extras.getBoolean("is_market_panel", false) ? 1 : 0);
            jSONObject.put("goods_qr_detail", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.goo7.goo15", "ggooqrjstr2", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
