package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.OpenUrlModel;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554340qRR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1554520qRj LIZ(Aweme aweme, ContextProviderFactory contextProviderFactory, String str, String str2, int i) {
        String openUrl;
        String webUrl;
        String webTitle;
        int preloadWeb;
        PreloadData preloadData;
        int webType;
        String downloadUrl;
        String packageName;
        String appName;
        boolean zLJII;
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
        String lightWebUrl;
        String type;
        int systemOrigin;
        List<OpenUrlModel> openUrls;
        Long groupId;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(aweme);
        WeChatMiniAppInfo weChatMiniAppInfo = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        c1554270qRK.LJIJ(openUrl);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            webUrl = awemeRawAdLIZIZ2.getWebUrl();
        } else {
            webUrl = null;
        }
        c1554270qRK.LJJIFFI(webUrl);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            webTitle = awemeRawAdLIZIZ3.getWebTitle();
        } else {
            webTitle = null;
        }
        c1554270qRK.LJJI(webTitle);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            preloadWeb = awemeRawAdLIZIZ4.getPreloadWeb();
        } else {
            preloadWeb = 0;
        }
        c1554270qRK.LIZ.LIZIZ.LJIIIZ = preloadWeb;
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 == null || (preloadData = awemeRawAdLIZIZ5.getPreloadData()) == null) {
            preloadData = new PreloadData();
        }
        c1554270qRK.LIZ.LIZIZ.LJIIIIZZ = preloadData;
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 != null) {
            webType = awemeRawAdLIZIZ6.getWebType();
        } else {
            webType = 0;
        }
        c1554270qRK.LIZ.LIZIZ.LJIIJJI = webType;
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null) {
            downloadUrl = awemeRawAdLIZIZ7.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        c1554270qRK.LJIIJ(downloadUrl);
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ8 != null) {
            packageName = awemeRawAdLIZIZ8.getPackageName();
        } else {
            packageName = null;
        }
        c1554270qRK.LJIJI(packageName);
        AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ9 != null) {
            appName = awemeRawAdLIZIZ9.getAppName();
        } else {
            appName = null;
        }
        c1554270qRK.LIZLLL(appName);
        if (aweme != null) {
            zLJII = AwemeRawAdExtensions.LJII(aweme);
        } else {
            zLJII = false;
        }
        c1554270qRK.LIZ.LJFF.LJ = zLJII;
        c1554270qRK.LIZJ(i);
        AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ10 != null) {
            zIsDisableDownloadDialog = awemeRawAdLIZIZ10.isDisableDownloadDialog();
        } else {
            zIsDisableDownloadDialog = true;
        }
        c1554270qRK.LIZ.LJFF.LIZLLL = zIsDisableDownloadDialog;
        AwemeRawAd awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ11 != null) {
            microAppUrl = awemeRawAdLIZIZ11.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        c1554270qRK.LJIILLIIL(microAppUrl);
        AwemeRawAd awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ12 != null) {
            quickAppUrl = awemeRawAdLIZIZ12.getQuickAppUrl();
        } else {
            quickAppUrl = null;
        }
        c1554270qRK.LJIJJ(quickAppUrl);
        AwemeRawAd awemeRawAdLIZIZ13 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ13 != null) {
            zIsReportEnable = awemeRawAdLIZIZ13.isReportEnable();
        } else {
            zIsReportEnable = false;
        }
        c1554270qRK.LIZ.LIZIZ.LJFF = zIsReportEnable;
        AwemeRawAd awemeRawAdLIZIZ14 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ14 != null) {
            useOrdinaryWeb = awemeRawAdLIZIZ14.getUseOrdinaryWeb();
        } else {
            useOrdinaryWeb = true;
        }
        c1554270qRK.LJJ(useOrdinaryWeb);
        AwemeRawAd awemeRawAdLIZIZ15 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ15 != null) {
            downloadMode = awemeRawAdLIZIZ15.getDownloadMode();
        } else {
            downloadMode = 0;
        }
        c1554270qRK.LJIIIIZZ(downloadMode);
        AwemeRawAd awemeRawAdLIZIZ16 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ16 != null) {
            linkMode = awemeRawAdLIZIZ16.getLinkMode();
        } else {
            linkMode = 0;
        }
        c1554270qRK.LJIILJJIL(linkMode);
        AwemeRawAd awemeRawAdLIZIZ17 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ17 != null) {
            zIsSupportMultiple = awemeRawAdLIZIZ17.isSupportMultiple();
        } else {
            zIsSupportMultiple = false;
        }
        c1554270qRK.LIZ.LJFF.LJIIIZ = zIsSupportMultiple;
        AwemeRawAd awemeRawAdLIZIZ18 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ18 != null) {
            webUrl2 = awemeRawAdLIZIZ18.getWebUrl();
        } else {
            webUrl2 = null;
        }
        c1554270qRK.LJIIL(webUrl2);
        AwemeRawAd awemeRawAdLIZIZ19 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ19 != null) {
            webTitle2 = awemeRawAdLIZIZ19.getWebTitle();
        } else {
            webTitle2 = null;
        }
        c1554270qRK.LJIIJJI(webTitle2);
        AwemeRawAd awemeRawAdLIZIZ20 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ20 != null) {
            openUrl2 = awemeRawAdLIZIZ20.getOpenUrl();
        } else {
            openUrl2 = null;
        }
        c1554270qRK.LJIIIZ(openUrl2);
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
        } else {
            type = null;
        }
        c1554270qRK.LIZIZ(type);
        AwemeRawAd awemeRawAdLIZIZ26 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ26 != null) {
            systemOrigin = awemeRawAdLIZIZ26.getSystemOrigin();
        } else {
            systemOrigin = 0;
        }
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        c1554520qRj.LIZ.LJFF = systemOrigin;
        c1554520qRj.LJIIIZ = contextProviderFactory;
        AwemeRawAd awemeRawAdLIZIZ27 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ27 != null) {
            weChatMiniAppInfo = awemeRawAdLIZIZ27.getWeChatMiniAppInfo();
        }
        c1554270qRK.LIZ.LJII.LIZIZ = weChatMiniAppInfo;
        if (str != null && str.length() != 0) {
            c1554270qRK.LJIJJLI(str);
        }
        AwemeRawAd awemeRawAdLIZIZ28 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ28 == null || !awemeRawAdLIZIZ28.isUseDefaultColor()) {
            c1554270qRK.LJFF(-1);
        }
        AwemeRawAd awemeRawAdLIZIZ29 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ29 != null && (openUrls = awemeRawAdLIZIZ29.getOpenUrls()) != null && (!openUrls.isEmpty())) {
            Intrinsics.checkNotNullParameter(openUrls, "openUrls");
            C1554600qRr c1554600qRr = c1554270qRK.LIZ.LIZJ;
            c1554600qRr.getClass();
            c1554600qRr.LIZIZ = openUrls;
        }
        return c1554270qRK.LIZ;
    }
}
