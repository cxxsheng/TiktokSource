package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.settings.MigrateSifConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.excitingvideo.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558640qYN {
    @JvmStatic
    public static final boolean LIZIZ(AdInfo adInfo) {
        NativeSiteConfig nativeSiteConfig;
        String lynxScheme;
        if (adInfo == null || (nativeSiteConfig = (NativeSiteConfig) GsonProtectorUtils.fromJson(new Gson(), adInfo.getNativeSiteConfig(), NativeSiteConfig.class)) == null || !Intrinsics.areEqual(nativeSiteConfig.getRenderType(), "lynx") || (lynxScheme = nativeSiteConfig.getLynxScheme()) == null || lynxScheme.length() <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(Context context, AdInfo adInfo) throws JSONException {
        String nativeSiteConfig;
        Bundle bundle;
        String str;
        boolean zLIZ;
        MigrateSifConfig migrateSifCong;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleLIZ = C1556560qV1.LIZ(adInfo);
        if (!LIZIZ(adInfo)) {
            return false;
        }
        Gson gson = new Gson();
        String nativeSiteConfig2 = null;
        if (adInfo != null) {
            nativeSiteConfig = adInfo.getNativeSiteConfig();
        } else {
            nativeSiteConfig = null;
        }
        NativeSiteConfig nativeSiteConfig3 = (NativeSiteConfig) GsonProtectorUtils.fromJson(gson, nativeSiteConfig, NativeSiteConfig.class);
        if (nativeSiteConfig3 == null) {
            return false;
        }
        String lynxScheme = nativeSiteConfig3.getLynxScheme();
        if (lynxScheme == null) {
            lynxScheme = "";
        }
        if (adInfo != null) {
            Uri.Builder builderBuildUpon = Uri.parse(lynxScheme).buildUpon();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("siteId", adInfo.getSiteId());
            jSONObject.put("adId", adInfo.getAdId());
            jSONObject.put("creativeId", adInfo.getCreativeId());
            jSONObject.put("logExtra", adInfo.getLogExtra());
            jSONObject.put("webUrl", adInfo.getWebUrl());
            jSONObject.put("pageData", adInfo.getNativeSiteAdInfo());
            jSONObject.put("appData", adInfo.getAppData());
            jSONObject.put("hideReport", 1);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            builderBuildUpon.appendQueryParameter("lynx_landing_page_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            builderBuildUpon.appendQueryParameter("lynx_landing_page_title", adInfo.getWebTitle());
            lynxScheme = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(lynxScheme, "toString(...)");
        }
        if (bundleLIZ == null) {
            bundle = new Bundle();
        } else {
            bundle = bundleLIZ;
        }
        bundle.putBoolean("hide_nav_bar", true);
        bundle.putBoolean("hide_status_bar", false);
        bundle.putBoolean("bundle_nav_bar_status_padding", true);
        List<String> geckoChannel = nativeSiteConfig3.getGeckoChannel();
        if (geckoChannel != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) geckoChannel);
        } else {
            str = null;
        }
        bundle.putString("lynx_channel_name", str);
        bundle.putBoolean("is_lynx_landing_page", true);
        bundle.putBoolean("bundle_show_download_status_bar", true);
        Uri uri = Uri.parse(lynxScheme);
        if (uri.isHierarchical()) {
            bundle.putString("bundle_origin_url", uri.getQueryParameter("fallback_url"));
            if (Intrinsics.areEqual(uri.getQueryParameter("async_layout"), ProfileManager.VERSION)) {
                bundle.putInt("lynx_preset_width_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824));
                bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(context) - C853520XTn.LIZJ(), 1073741824));
                bundle.putBoolean("preset_safe_point", true);
                bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
            }
        }
        C1550360qL1 c1550360qL1 = new C1550360qL1(context);
        c1550360qL1.LIZIZ = lynxScheme;
        c1550360qL1.LIZJ = bundleLIZ;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null && (migrateSifCong = settings.getMigrateSifCong()) != null) {
            zLIZ = migrateSifCong.LIZ();
        } else {
            zLIZ = false;
        }
        c1550360qL1.LJIIJ = zLIZ;
        C1554000qQt c1554000qQt = new C1554000qQt(nativeSiteConfig3.getGeckoChannel(), null, lynxScheme);
        if (adInfo != null) {
            nativeSiteConfig2 = adInfo.getNativeSiteConfig();
        }
        c1550360qL1.LJ = new C1554480qRf(c1554000qQt, nativeSiteConfig2, 4);
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ == null || iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) == null) {
            return false;
        }
        return true;
    }
}
