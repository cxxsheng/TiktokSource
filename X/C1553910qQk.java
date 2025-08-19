package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553910qQk implements InterfaceC1545530qDE<AwemeRawAd> {
    @Override // X.InterfaceC1545530qDE
    public final /* bridge */ /* synthetic */ Bundle LIZ(AwemeRawAd awemeRawAd) {
        return LIZIZ(awemeRawAd);
    }

    public static Bundle LIZIZ(AwemeRawAd source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Bundle bundleLIZ = new InterfaceC1545530qDE<Object>() { // from class: X.0qQl
            @Override // X.InterfaceC1545530qDE
            public final Bundle LIZ(Object obj) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("bundle_forbidden_jump", true);
                return bundle;
            }
        }.LIZ(null);
        Long groupId = source.getGroupId();
        String logExtra = source.getLogExtra();
        String downloadUrl = source.getDownloadUrl();
        Long creativeId = source.getCreativeId();
        boolean z = false;
        if (creativeId != null && creativeId.longValue() != 0) {
            long jLongValue = creativeId.longValue();
            bundleLIZ.putLong("ad_id", jLongValue);
            bundleLIZ.putString("aweme_creative_id", String.valueOf(jLongValue));
            bundleLIZ.putString("ad_type", source.getType());
            bundleLIZ.putInt("ad_system_origin", source.getSystemOrigin());
            bundleLIZ.putString("bundle_download_app_extra", String.valueOf(jLongValue));
        }
        if (!TextUtils.isEmpty(source.getWebTitle())) {
            bundleLIZ.putString(MiPushMessage.KEY_TITLE, source.getWebTitle());
        } else {
            bundleLIZ.putString(MiPushMessage.KEY_TITLE, " ");
            bundleLIZ.putBoolean("use_webview_title", true);
        }
        bundleLIZ.putBoolean("show_report", source.isReportEnable());
        if (!TextUtils.isEmpty(logExtra)) {
            bundleLIZ.putString("bundle_download_app_log_extra", logExtra);
        }
        bundleLIZ.putBoolean("bundle_disable_download_dialog", source.isDisableDownloadDialog());
        bundleLIZ.putBoolean("hide_web_button", source.isHideWebButton());
        if (!TextUtils.isEmpty(downloadUrl)) {
            bundleLIZ.putBoolean("bundle_is_from_app_ad", true);
            bundleLIZ.putString("bundle_download_url", downloadUrl);
            bundleLIZ.putInt("bundle_download_mode", source.getDownloadMode());
            bundleLIZ.putString("aweme_package_name", source.getPackageName());
            bundleLIZ.putString("bundle_ad_quick_app_url", source.getQuickAppUrl());
            bundleLIZ.putInt("bundle_link_mode", source.getLinkMode());
            bundleLIZ.putBoolean("bundle_support_multiple_download", source.isSupportMultiple());
            bundleLIZ.putString("bundle_web_url", source.getWebUrl());
            bundleLIZ.putString("bundle_web_title", source.getWebTitle());
            if (TextUtils.isEmpty(source.getAppName())) {
                bundleLIZ.putString("bundle_download_app_name", source.getWebTitle());
            } else {
                bundleLIZ.putString("bundle_download_app_name", source.getAppName());
            }
            bundleLIZ.putString("bundle_open_url", source.getOpenUrl());
        }
        if (groupId != null && groupId.longValue() != 0) {
            bundleLIZ.putString("aweme_group_id", groupId.toString());
            bundleLIZ.putLong("group_id", groupId.longValue());
        }
        if (!source.isUseDefaultColor()) {
            bundleLIZ.putInt("bundle_webview_background", -1);
        }
        String cache = SharePrefCache.inst().getJsActlogUrl().getCache();
        if (cache != null && cache.length() > 0) {
            bundleLIZ.putString("ad_js_url", cache);
        }
        bundleLIZ.putString("preload_channel_name", AdLandPagePreloadServiceImpl.LJIILL().LJFF(source));
        bundleLIZ.putInt("preload_web_status", source.getPreloadWeb());
        bundleLIZ.putInt("web_type", source.getWebType());
        bundleLIZ.putBoolean("enable_web_report", source.isEnableWebReport());
        if (source.getWebviewProgressBar() == 1) {
            z = true;
        }
        bundleLIZ.putBoolean("webview_progress_bar", z);
        bundleLIZ.putBoolean("use_ordinary_web", source.getUseOrdinaryWeb());
        if (source.getLynxButtonUrl() != null && source.getLynxWebBottomButton() != null) {
            bundleLIZ.putBoolean("bundle_show_lynx_bottom_label", true);
            bundleLIZ.putString("bundle_lynx_bottom_label_template_url", source.getLynxButtonUrl());
            bundleLIZ.putString("bundle_lynx_bottom_label_data", source.getLynxWebBottomButton());
        }
        return bundleLIZ;
    }
}
