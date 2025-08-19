package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550910qLu {
    @JvmStatic
    public static final C1554520qRj LIZ(Aweme aweme, String str) {
        String openUrl;
        String webUrl;
        String webTitle;
        String downloadUrl;
        String packageName;
        String appName;
        boolean zIsDisableDownloadDialog;
        String microAppUrl;
        String quickAppUrl;
        boolean zIsReportEnable;
        boolean useOrdinaryWeb;
        int downloadMode;
        int linkMode;
        boolean zIsSupportMultiple;
        String webUrl2;
        String webTitle2;
        String openUrl2;
        long jLongValue;
        String logExtra;
        Long groupId;
        Long creativeId;
        String couponToken;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(aweme);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String type = null;
        if (awemeRawAdLIZIZ != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null) {
            if (openUrl.length() != 0) {
                Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    couponToken = awemeRawAdLIZIZ2.getCouponToken();
                } else {
                    couponToken = null;
                }
                openUrl = builderBuildUpon.appendQueryParameter("live_ad_coupon_token", couponToken).toString();
                Intrinsics.checkNotNullExpressionValue(openUrl, "toString(...)");
            }
        } else {
            openUrl = null;
        }
        c1554270qRK.LJIJ(openUrl);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            webUrl = awemeRawAdLIZIZ3.getWebUrl();
        } else {
            webUrl = null;
        }
        c1554270qRK.LJJIFFI(webUrl);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            webTitle = awemeRawAdLIZIZ4.getWebTitle();
        } else {
            webTitle = null;
        }
        c1554270qRK.LJJI(webTitle);
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null) {
            downloadUrl = awemeRawAdLIZIZ5.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        c1554270qRK.LJIIJ(downloadUrl);
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 != null) {
            packageName = awemeRawAdLIZIZ6.getPackageName();
        } else {
            packageName = null;
        }
        c1554270qRK.LJIJI(packageName);
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null) {
            appName = awemeRawAdLIZIZ7.getAppName();
        } else {
            appName = null;
        }
        c1554270qRK.LIZLLL(appName);
        c1554270qRK.LIZ.LJFF.LJ = AwemeRawAdExtensions.LJII(aweme);
        c1554270qRK.LIZJ(5);
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ8 != null) {
            zIsDisableDownloadDialog = awemeRawAdLIZIZ8.isDisableDownloadDialog();
        } else {
            zIsDisableDownloadDialog = true;
        }
        c1554270qRK.LIZ.LJFF.LIZLLL = zIsDisableDownloadDialog;
        AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ9 != null) {
            microAppUrl = awemeRawAdLIZIZ9.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        c1554270qRK.LJIILLIIL(microAppUrl);
        AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ10 != null) {
            quickAppUrl = awemeRawAdLIZIZ10.getQuickAppUrl();
        } else {
            quickAppUrl = null;
        }
        c1554270qRK.LJIJJ(quickAppUrl);
        AwemeRawAd awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ11 != null) {
            zIsReportEnable = awemeRawAdLIZIZ11.isReportEnable();
        } else {
            zIsReportEnable = false;
        }
        c1554270qRK.LIZ.LIZIZ.LJFF = zIsReportEnable;
        AwemeRawAd awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ12 != null) {
            useOrdinaryWeb = awemeRawAdLIZIZ12.getUseOrdinaryWeb();
        } else {
            useOrdinaryWeb = true;
        }
        c1554270qRK.LJJ(useOrdinaryWeb);
        AwemeRawAd awemeRawAdLIZIZ13 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ13 != null) {
            downloadMode = awemeRawAdLIZIZ13.getDownloadMode();
        } else {
            downloadMode = 0;
        }
        c1554270qRK.LJIIIIZZ(downloadMode);
        AwemeRawAd awemeRawAdLIZIZ14 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ14 != null) {
            linkMode = awemeRawAdLIZIZ14.getLinkMode();
        } else {
            linkMode = 0;
        }
        c1554270qRK.LJIILJJIL(linkMode);
        AwemeRawAd awemeRawAdLIZIZ15 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ15 != null) {
            zIsSupportMultiple = awemeRawAdLIZIZ15.isSupportMultiple();
        } else {
            zIsSupportMultiple = false;
        }
        c1554270qRK.LIZ.LJFF.LJIIIZ = zIsSupportMultiple;
        AwemeRawAd awemeRawAdLIZIZ16 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ16 != null) {
            webUrl2 = awemeRawAdLIZIZ16.getWebUrl();
        } else {
            webUrl2 = null;
        }
        c1554270qRK.LJIIL(webUrl2);
        AwemeRawAd awemeRawAdLIZIZ17 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ17 != null) {
            webTitle2 = awemeRawAdLIZIZ17.getWebTitle();
        } else {
            webTitle2 = null;
        }
        c1554270qRK.LJIIJJI(webTitle2);
        AwemeRawAd awemeRawAdLIZIZ18 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ18 != null) {
            openUrl2 = awemeRawAdLIZIZ18.getOpenUrl();
        } else {
            openUrl2 = null;
        }
        c1554270qRK.LJIIIZ(openUrl2);
        AwemeRawAd awemeRawAdLIZIZ19 = AwemeRawAdExtensions.LIZIZ(aweme);
        long jLongValue2 = 0;
        if (awemeRawAdLIZIZ19 != null && (creativeId = awemeRawAdLIZIZ19.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c1554270qRK.LJI(jLongValue);
        AwemeRawAd awemeRawAdLIZIZ20 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ20 != null) {
            logExtra = awemeRawAdLIZIZ20.getLogExtra();
        } else {
            logExtra = null;
        }
        c1554270qRK.LJIILL(logExtra);
        AwemeRawAd awemeRawAdLIZIZ21 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ21 != null && (groupId = awemeRawAdLIZIZ21.getGroupId()) != null) {
            jLongValue2 = groupId.longValue();
        }
        c1554270qRK.LJIILIIL(jLongValue2);
        c1554270qRK.LJIL("result_ad");
        AwemeRawAd awemeRawAdLIZIZ22 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ22 != null) {
            type = awemeRawAdLIZIZ22.getType();
        }
        c1554270qRK.LIZIZ(type);
        if (str != null && str.length() != 0) {
            c1554270qRK.LJIJJLI(str);
        }
        AwemeRawAd awemeRawAdLIZIZ23 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ23 == null || !awemeRawAdLIZIZ23.isUseDefaultColor()) {
            c1554270qRK.LJFF(-1);
        }
        return c1554270qRK.LIZ;
    }
}
