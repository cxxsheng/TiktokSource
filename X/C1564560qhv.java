package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.experiment.LinkMigrationExperiment;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.feed.model.IndicatorData;
import com.ss.android.ugc.aweme.feed.model.NewButtonInfo;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0qhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564560qhv {
    public static int LIZ = -1;

    @JvmStatic
    public static final boolean LJIIZILJ() {
        if (LIZ == -1) {
            LinkMigrationExperiment.LIZ.getClass();
            LIZ = ((Boolean) LinkMigrationExperiment.LIZIZ.getValue()).booleanValue() ? 1 : 0;
        }
        if (LIZ == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LJIIIZ(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            return null;
        }
        return awemeSplashInfoLJIILLIIL.getAwesomeSplashId();
    }

    @JvmStatic
    public static final boolean LJIILIIL(CardStruct cardStruct) {
        if (cardStruct == null || cardStruct.getCardType() != 16) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(CardStruct cardStruct) {
        if (cardStruct == null || cardStruct.getCardType() != 17) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final CardStruct LJFF(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null) {
            return cardInfos.get("5");
        }
        return null;
    }

    @JvmStatic
    public static final String LJI(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getFormUrl();
            }
            return null;
        }
        return "";
    }

    @JvmStatic
    public static final String LJII(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getWebUrl();
            }
            return null;
        }
        return "";
    }

    @JvmStatic
    public static final String LJIIIIZZ(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getType();
            }
            return null;
        }
        return "";
    }

    @JvmStatic
    public static final boolean LJIILJJIL(CardStruct cardStruct) {
        if (cardStruct == null) {
            return false;
        }
        if (cardStruct.getCardType() != 8 && cardStruct.getCardType() != 9) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getPlayFunModel() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(Aweme aweme) {
        String openUrl;
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String microAppUrl = null;
        if (awemeRawAdLIZIZ != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            microAppUrl = awemeRawAdLIZIZ2.getMicroAppUrl();
        }
        if (!BdpApiUtils.isAppBrandSchema(openUrl) && (!BdpApiUtils.isAppBrandSchema(microAppUrl) || AbstractC1566370qkq.LJJII(openUrl))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIJ(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String str = null;
        imageProductDataLJJ = null;
        ImageProductData imageProductDataLJJ = null;
        if (awemeRawAdLIZIZ != null) {
            if (aweme != null && (list = aweme.images) != null) {
                imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(list.size() - 1, aweme);
            }
            String openUrl = awemeRawAdLIZIZ.getOpenUrl();
            if (imageProductDataLJJ != null && imageProductDataLJJ.LIZJ() != null) {
                openUrl = imageProductDataLJJ.LIZJ();
            }
            str = openUrl;
        }
        return AbstractC1566370qkq.LJJII(str);
    }

    @JvmStatic
    public static final boolean LJIIL(Aweme aweme) {
        User author;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
                return true;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getAdStyleType() == 27) {
                return true;
            }
            if (aweme.isMultiImage() && (author = aweme.getAuthor()) != null && author.isLive()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null) {
            return false;
        }
        ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(C1672940tWj.LIZ, aweme);
        String microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
        if (imageProductDataLJJ != null) {
            microAppUrl = imageProductDataLJJ.LIZ();
        }
        if (TextUtils.isEmpty(microAppUrl)) {
            microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
        }
        return BdpApiUtils.isAppBrandSchema(microAppUrl);
    }

    @JvmStatic
    public static final boolean LJIJ(Aweme aweme) {
        boolean z;
        NewButtonInfo conversionArea;
        Integer showTextLink;
        AwemePlayFunModel playFunModel;
        NewButtonInfo newButtonInfo;
        Integer showTextLink2;
        boolean z2 = false;
        if (aweme == null || !aweme.isAd()) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (playFunModel = awemeRawAdLIZIZ.getPlayFunModel()) != null && (newButtonInfo = playFunModel.getNewButtonInfo()) != null && (showTextLink2 = newButtonInfo.getShowTextLink()) != null && showTextLink2.intValue() == 1) {
            z = true;
        } else {
            z = false;
            if (awemeRawAdLIZIZ != null) {
            }
            return z | z2;
        }
        IndicatorData indicatorData = awemeRawAdLIZIZ.getIndicatorData();
        if (indicatorData != null && (conversionArea = indicatorData.getConversionArea()) != null && (showTextLink = conversionArea.getShowTextLink()) != null && showTextLink.intValue() == 1) {
            z2 = true;
        }
        return z | z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d2  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.os.Bundle LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme r16) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1564560qhv.LJIIJJI(com.ss.android.ugc.aweme.feed.model.Aweme):android.os.Bundle");
    }

    @JvmStatic
    public static final <T> T LJ(String str, Class<T> cls) {
        try {
            return (T) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), str, (Class) cls);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.add30", "fj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @JvmStatic
    public static final Bundle LIZ(Context context, Bundle bundle, Aweme aweme) {
        if (context != null && aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            bundle.putString("aweme_id", aweme.getAid());
            bundle.putBoolean("control_request_url", true);
        }
        return bundle;
    }

    @JvmStatic
    public static final Bundle LIZJ(Context context, Bundle bundle, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (context == null || aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return bundle;
        }
        bundle.putString("bundle_web_title", awemeRawAdLIZIZ.getWebTitle());
        boolean z = true;
        bundle.putBoolean("bundle_nav_bar_status_padding", true);
        if (awemeRawAdLIZIZ.isUseDefaultColor()) {
            bundle.putInt("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary));
        } else {
            bundle.putInt("bundle_webview_background", -1);
        }
        bundle.putBoolean("show_report", awemeRawAdLIZIZ.isReportEnable());
        bundle.putBoolean("use_ordinary_web", awemeRawAdLIZIZ.getUseOrdinaryWeb());
        if (awemeRawAdLIZIZ.getWebviewProgressBar() != 1) {
            z = false;
        }
        bundle.putBoolean("webview_progress_bar", z);
        return bundle;
    }

    @JvmStatic
    public static final Bundle LIZIZ(Context context, Bundle bundle, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String webTitle;
        String siteId;
        List<AdLynxContainerModel> adLynxContainerModel;
        String strLJI;
        CardStruct cardStruct;
        JSONObject cardData;
        if (context == null || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return bundle;
        }
        Long creativeId = awemeRawAdLIZIZ.getCreativeId();
        bundle.putString("bundle_download_app_extra", String.valueOf(awemeRawAdLIZIZ.getCreativeId()));
        String downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
        if (!TextUtils.isEmpty(downloadUrl)) {
            bundle.putBoolean("bundle_is_from_app_ad", true);
            bundle.putString("bundle_download_url", downloadUrl);
            bundle.putString("bundle_ad_quick_app_url", awemeRawAdLIZIZ.getQuickAppUrl());
            bundle.putString("aweme_package_name", awemeRawAdLIZIZ.getPackageName());
            if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getAppName())) {
                bundle.putString("bundle_download_app_name", awemeRawAdLIZIZ.getAppName());
            }
            bundle.putInt("bundle_download_mode", awemeRawAdLIZIZ.getDownloadMode());
            bundle.putInt("bundle_link_mode", awemeRawAdLIZIZ.getLinkMode());
            bundle.putBoolean("bundle_support_multiple_download", awemeRawAdLIZIZ.isSupportMultiple());
            bundle.putString("bundle_open_url", awemeRawAdLIZIZ.getOpenUrl());
            bundle.putString("bundle_web_url", awemeRawAdLIZIZ.getWebUrl());
        }
        bundle.putString("bundle_download_app_log_extra", awemeRawAdLIZIZ.getLogExtra());
        if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getSource())) {
            webTitle = awemeRawAdLIZIZ.getSource();
        } else {
            webTitle = awemeRawAdLIZIZ.getWebTitle();
        }
        bundle.putString("bundle_download_app_name", webTitle);
        bundle.putBoolean("bundle_disable_download_dialog", awemeRawAdLIZIZ.isDisableDownloadDialog());
        Map<String, CardStruct> cardInfos = awemeRawAdLIZIZ.getCardInfos();
        if (cardInfos != null && (cardStruct = cardInfos.get("3")) != null && (cardData = cardStruct.getCardData()) != null && cardData.length() > 0) {
            String strOptString = cardData.optString("compliance_data");
            if (!TextUtils.isEmpty(strOptString)) {
                bundle.putString("compliance_data", strOptString);
            }
        }
        String packageName = awemeRawAdLIZIZ.getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            bundle.putString("aweme_package_name", packageName);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AnonymousClass1980.LJIIL(context, aweme));
        String str = "";
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        bundle.putString("aweme_json_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Long groupId = awemeRawAdLIZIZ.getGroupId();
        long jLongValue = 0;
        if (groupId != null && groupId.longValue() != 0) {
            bundle.putString("aweme_group_id", groupId.toString());
        }
        Long creativeId2 = awemeRawAdLIZIZ.getCreativeId();
        if (creativeId2 == null || creativeId2.longValue() != 0) {
            bundle.putString("aweme_creative_id", String.valueOf(creativeId));
        }
        Long creativeId3 = awemeRawAdLIZIZ.getCreativeId();
        if (creativeId3 != null) {
            jLongValue = creativeId3.longValue();
        }
        bundle.putLong("ad_id", jLongValue);
        bundle.putString("ad_type", awemeRawAdLIZIZ.getType());
        bundle.putInt("ad_system_origin", awemeRawAdLIZIZ.getSystemOrigin());
        bundle.putInt("web_type", awemeRawAdLIZIZ.getWebType());
        PreloadData preloadData = awemeRawAdLIZIZ.getPreloadData();
        if (preloadData == null || (siteId = preloadData.getSiteId()) == null) {
            siteId = "";
        }
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null && (strLJI = iAdLandPagePreloadServiceLJIILL.LJI(awemeRawAdLIZIZ.getCreativeId(), siteId, "feed", awemeRawAdLIZIZ.getChannelName())) != null) {
            str = strLJI;
        }
        bundle.putString("preload_channel_name", str);
        bundle.putInt("preload_web_status", awemeRawAdLIZIZ.getPreloadWeb());
        bundle.putInt("preload_is_web_url", 1);
        bundle.putString("commerce_enter_from", "feedad");
        bundle.putBoolean("enable_web_report", awemeRawAdLIZIZ.isEnableWebReport());
        bundle.putBoolean("bundle_forbidden_jump", true);
        bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        Bundle bundle2 = new Bundle();
        if (awemeRawAdLIZIZ2 != null) {
            boolean z = !TextUtils.isEmpty(awemeRawAdLIZIZ2.getLynxWebBottomButton());
            String lynxButtonUrl = awemeRawAdLIZIZ2.getLynxButtonUrl();
            String lynxWebBottomButton = awemeRawAdLIZIZ2.getLynxWebBottomButton();
            if ((TextUtils.isEmpty(lynxButtonUrl) || TextUtils.isEmpty(lynxWebBottomButton)) && (adLynxContainerModel = awemeRawAdLIZIZ2.getAdLynxContainerModel()) != null) {
                Iterator<AdLynxContainerModel> it = adLynxContainerModel.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AdLynxContainerModel next = it.next();
                    if (next.getLynxType() == 3) {
                        z = !TextUtils.isEmpty(next.getLynxRawData());
                        lynxButtonUrl = next.getTemplateUrl();
                        lynxWebBottomButton = next.getLynxRawData();
                        break;
                    }
                }
            }
            if (!TextUtils.isEmpty(lynxButtonUrl) && !TextUtils.isEmpty(lynxWebBottomButton)) {
                bundle2.putBoolean("bundle_show_lynx_bottom_label", z);
                bundle2.putString("bundle_lynx_bottom_label_template_url", lynxButtonUrl);
                bundle2.putString("bundle_lynx_bottom_label_data", lynxWebBottomButton);
            }
        }
        bundle.putAll(bundle2);
        bundle.putBoolean("hide_web_button", awemeRawAdLIZIZ.isHideWebButton());
        return bundle;
    }
}
