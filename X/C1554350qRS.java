package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.OpenUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554350qRS implements InterfaceC877590YOc {
    public static final C1554350qRS LIZ = new C1554350qRS();

    public final C1554520qRj LIZ(Aweme aweme, String str, String str2) {
        String openUrl;
        String webUrl;
        String webTitle;
        int preloadWeb;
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
        boolean searchCardAllowDspAutoJump;
        long jLongValue;
        String logExtra;
        String lightWebUrl;
        List<OpenUrlModel> openUrls;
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
            preloadWeb = awemeRawAdLIZIZ5.getPreloadWeb();
        } else {
            preloadWeb = 0;
        }
        c1554270qRK.LIZ.LIZIZ.LJIIIZ = preloadWeb;
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 != null) {
            downloadUrl = awemeRawAdLIZIZ6.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        c1554270qRK.LJIIJ(downloadUrl);
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null) {
            packageName = awemeRawAdLIZIZ7.getPackageName();
        } else {
            packageName = null;
        }
        c1554270qRK.LJIJI(packageName);
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ8 != null) {
            appName = awemeRawAdLIZIZ8.getAppName();
        } else {
            appName = null;
        }
        c1554270qRK.LIZLLL(appName);
        c1554270qRK.LIZ.LJFF.LJ = AwemeRawAdExtensions.LJII(aweme);
        c1554270qRK.LIZJ(5);
        AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ9 != null) {
            zIsDisableDownloadDialog = awemeRawAdLIZIZ9.isDisableDownloadDialog();
        } else {
            zIsDisableDownloadDialog = true;
        }
        c1554270qRK.LIZ.LJFF.LIZLLL = zIsDisableDownloadDialog;
        AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ10 != null) {
            microAppUrl = awemeRawAdLIZIZ10.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        c1554270qRK.LJIILLIIL(microAppUrl);
        AwemeRawAd awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ11 != null) {
            quickAppUrl = awemeRawAdLIZIZ11.getQuickAppUrl();
        } else {
            quickAppUrl = null;
        }
        c1554270qRK.LJIJJ(quickAppUrl);
        AwemeRawAd awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ12 != null) {
            zIsReportEnable = awemeRawAdLIZIZ12.isReportEnable();
        } else {
            zIsReportEnable = false;
        }
        c1554270qRK.LIZ.LIZIZ.LJFF = zIsReportEnable;
        AwemeRawAd awemeRawAdLIZIZ13 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ13 != null) {
            useOrdinaryWeb = awemeRawAdLIZIZ13.getUseOrdinaryWeb();
        } else {
            useOrdinaryWeb = true;
        }
        c1554270qRK.LJJ(useOrdinaryWeb);
        AwemeRawAd awemeRawAdLIZIZ14 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ14 != null) {
            downloadMode = awemeRawAdLIZIZ14.getDownloadMode();
        } else {
            downloadMode = 0;
        }
        c1554270qRK.LJIIIIZZ(downloadMode);
        AwemeRawAd awemeRawAdLIZIZ15 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ15 != null) {
            linkMode = awemeRawAdLIZIZ15.getLinkMode();
        } else {
            linkMode = 0;
        }
        c1554270qRK.LJIILJJIL(linkMode);
        AwemeRawAd awemeRawAdLIZIZ16 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ16 != null) {
            zIsSupportMultiple = awemeRawAdLIZIZ16.isSupportMultiple();
        } else {
            zIsSupportMultiple = false;
        }
        c1554270qRK.LIZ.LJFF.LJIIIZ = zIsSupportMultiple;
        AwemeRawAd awemeRawAdLIZIZ17 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ17 != null) {
            webUrl2 = awemeRawAdLIZIZ17.getWebUrl();
        } else {
            webUrl2 = null;
        }
        c1554270qRK.LJIIL(webUrl2);
        AwemeRawAd awemeRawAdLIZIZ18 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ18 != null) {
            webTitle2 = awemeRawAdLIZIZ18.getWebTitle();
        } else {
            webTitle2 = null;
        }
        c1554270qRK.LJIIJJI(webTitle2);
        AwemeRawAd awemeRawAdLIZIZ19 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ19 != null) {
            openUrl2 = awemeRawAdLIZIZ19.getOpenUrl();
        } else {
            openUrl2 = null;
        }
        c1554270qRK.LJIIIZ(openUrl2);
        AwemeRawAd awemeRawAdLIZIZ20 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ20 != null) {
            searchCardAllowDspAutoJump = awemeRawAdLIZIZ20.getSearchCardAllowDspAutoJump();
        } else {
            searchCardAllowDspAutoJump = true;
        }
        c1554270qRK.LIZ.LIZJ.LJFF = searchCardAllowDspAutoJump;
        AwemeRawAd awemeRawAdLIZIZ21 = AwemeRawAdExtensions.LIZIZ(aweme);
        long jLongValue2 = 0;
        if (awemeRawAdLIZIZ21 != null && (creativeId = awemeRawAdLIZIZ21.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c1554270qRK.LJI(jLongValue);
        AwemeRawAd awemeRawAdLIZIZ22 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ22 != null) {
            logExtra = awemeRawAdLIZIZ22.getLogExtra();
        } else {
            logExtra = null;
        }
        c1554270qRK.LJIILL(logExtra);
        AwemeRawAd awemeRawAdLIZIZ23 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ23 != null && (groupId = awemeRawAdLIZIZ23.getGroupId()) != null) {
            jLongValue2 = groupId.longValue();
        }
        c1554270qRK.LJIILIIL(jLongValue2);
        c1554270qRK.LJIL(str2);
        c1554270qRK.LIZ.LIZ.LJIJ = Intrinsics.areEqual(str2, "result_ad");
        AwemeRawAd awemeRawAdLIZIZ24 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ24 != null) {
            lightWebUrl = awemeRawAdLIZIZ24.getLightWebUrl();
        } else {
            lightWebUrl = null;
        }
        C1554550qRm c1554550qRm = c1554270qRK.LIZ.LJI;
        if (lightWebUrl == null) {
            lightWebUrl = "";
        }
        c1554550qRm.getClass();
        c1554550qRm.LIZ = lightWebUrl;
        AwemeRawAd awemeRawAdLIZIZ25 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ25 != null) {
            type = awemeRawAdLIZIZ25.getType();
        }
        c1554270qRK.LIZIZ(type);
        c1554270qRK.LIZ.LIZ.LJI = 76;
        if (str != null && str.length() != 0) {
            c1554270qRK.LJIJJLI(str);
        }
        AwemeRawAd awemeRawAdLIZIZ26 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ26 == null || !awemeRawAdLIZIZ26.isUseDefaultColor()) {
            c1554270qRK.LJFF(-1);
        }
        AwemeRawAd awemeRawAdLIZIZ27 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ27 != null && (openUrls = awemeRawAdLIZIZ27.getOpenUrls()) != null && (!openUrls.isEmpty())) {
            Intrinsics.checkNotNullParameter(openUrls, "openUrls");
            C1554600qRr c1554600qRr = c1554270qRK.LIZ.LIZJ;
            c1554600qRr.getClass();
            c1554600qRr.LIZIZ = openUrls;
        }
        return c1554270qRK.LIZ;
    }
}
