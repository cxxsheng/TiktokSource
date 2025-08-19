package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556560qV1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Bundle LIZ(AdInfo adInfo) {
        if (adInfo == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("ad_id", adInfo.getCreativeId());
        bundle.putString("bundle_download_app_log_extra", adInfo.getLogExtra());
        bundle.putString("ad_type", adInfo.getType());
        bundle.putString("bundle_open_url", adInfo.getOpenUrl());
        bundle.putString("bundle_web_url", adInfo.getWebUrl());
        bundle.putString("bundle_web_title", adInfo.getWebTitle());
        bundle.putString("aweme_creative_id", String.valueOf(adInfo.getCreativeId()));
        bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
        bundle.putBoolean("bundle_forbidden_jump", true);
        bundle.putString("creative_id", String.valueOf(adInfo.getCreativeId()));
        bundle.putInt("bundle_app_ad_from", 7);
        String downloadUrl = adInfo.getDownloadUrl();
        if (downloadUrl != null && downloadUrl.length() > 0) {
            bundle.putString("bundle_download_url", adInfo.getDownloadUrl());
            bundle.putBoolean("bundle_is_from_app_ad", true);
            bundle.putString("bundle_download_app_name", adInfo.getAppName());
            bundle.putInt("bundle_link_mode", adInfo.getLinkMode());
            bundle.putString("aweme_package_name", adInfo.getPackageName());
            bundle.putString(Constants.PACKAGE_NAME, adInfo.getPackageName());
            bundle.putInt("bundle_download_mode", adInfo.getDownloadMode());
        }
        return bundle;
    }
}
