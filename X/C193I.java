package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.193I, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193I {
    @JvmStatic
    public static String LIZIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            return awemeRawAd.getDownloadUrl();
        }
        return "";
    }

    @JvmStatic
    public static AwemeSplashInfo LIZJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return null;
        }
        return awemeRawAdLIZIZ.getSplashInfo();
    }

    @JvmStatic
    public static boolean LJ(String str) {
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "__back_url__", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJFF(Aweme aweme) {
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJI(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && awemeRawAd.getSystemOrigin() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static String LIZLLL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return null;
        }
        if (TextUtils.isEmpty(awemeRawAd.getHomepageBottomTextual())) {
            return C817760Vvn.LJ().getString(R.string.__res_0x7f110246);
        }
        return awemeRawAd.getHomepageBottomTextual();
    }

    @JvmStatic
    public static boolean LJII(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && TextUtils.equals(awemeRawAd.getType(), "app")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIIIIZZ(Aweme aweme) {
        JSONObject logExtraJSONObject;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject()) == null || logExtraJSONObject.optInt("iaa_playlet", 0) != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIILL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || TextUtils.isEmpty(awemeRawAd.getWebUrl())) {
            return false;
        }
        if (awemeRawAd.getAnimationType() != 1 && awemeRawAd.getAnimationType() != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static String LIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            String learnMoreBgColor = awemeRawAd.getLearnMoreBgColor();
            if (TextUtils.isEmpty(learnMoreBgColor)) {
                return C817760Vvn.LJ().getString(R.color.__res_0x7f0611a5);
            }
            return learnMoreBgColor;
        }
        return C817760Vvn.LJ().getString(R.color.__res_0x7f0611a5);
    }

    @JvmStatic
    public static boolean LJIIL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && !awemeRawAd.isHardAd()) {
            if (awemeRawAd.getOriginalSystemOrigin() != 72 || C0G0D.LJI(Integer.valueOf(awemeRawAd.getLocalAssetType())) > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIIJJI(String str) {
        if (!TextUtils.equals(str, "general_search") && !TextUtils.equals(str, "search_result") && !TextUtils.equals(str, "search_ecommerce") && !TextUtils.equals(str, "search_order_center") && !TextUtils.equals(str, "search_product_detail") && !TextUtils.equals(str, "search_result_live") && !TextUtils.equals(str, "search_order_center_tab_live") && !TextUtils.equals(str, "search_order_list") && !TextUtils.equals(str, "search_order_search")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIILIIL(AwemeRawAd awemeRawAd, boolean z) {
        if (awemeRawAd == null || !awemeRawAd.isAppAd()) {
            return false;
        }
        if (TextUtils.isEmpty(awemeRawAd.getLightWebUrl()) && !z) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIIIZ(Aweme aweme, String str) {
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJIIJJI(str)) {
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getLocalAssetType());
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIIJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ.isHardAd() && LJIIJJI(str)) {
            if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getLocalAssetType());
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) > 0 || aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getOriginalSystemOrigin() != 72) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIILJJIL(UrlModel urlModel, String str, String str2) {
        List<String> urlList;
        if (!TextUtils.equals(str, "redpacket")) {
            return false;
        }
        if ((urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) && TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }
}
