package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.AppPkgInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.12Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19766512Fg {
    public static final /* synthetic */ int LIZ = 0;

    public static C19766412Ff LIZ(Aweme aweme, AwemeRawAd awemeRawAd, String str, User user) {
        String cloudGameId;
        boolean zIsHorizontalCloudGame;
        String string;
        long jLongValue;
        String string2;
        String logExtra;
        String appName;
        String packageName;
        String appIcon;
        int linkMode;
        int downloadMode;
        String webUrl;
        String webTitle;
        String openUrl;
        String title;
        String downloadUrl;
        String extra;
        AnchorInfo anchorInfo;
        String buttonText;
        String cardUrl;
        String quickAppUrl;
        List<String> urlList;
        boolean zShouldShow;
        String appPkgInfoDeveloperName;
        String appPkgInfoPermissionUrl;
        String appPkgInfoPolicyUrl;
        AppPkgInfo appPkgInfo;
        UrlModel clickTrackUrlList;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        Long groupId;
        Long adId;
        Long creativeId;
        C19766412Ff c19766412Ff = new C19766412Ff();
        String appPkgInfoVersionName = null;
        if (awemeRawAd != null) {
            cloudGameId = awemeRawAd.getCloudGameId();
        } else {
            cloudGameId = null;
        }
        c19766412Ff.LIZ = cloudGameId;
        boolean zIsRealAuthor = false;
        if (awemeRawAd != null) {
            zIsHorizontalCloudGame = awemeRawAd.isHorizontalCloudGame();
        } else {
            zIsHorizontalCloudGame = false;
        }
        c19766412Ff.LIZIZ = zIsHorizontalCloudGame;
        if (awemeRawAd != null && (creativeId = awemeRawAd.getCreativeId()) != null) {
            string = creativeId.toString();
        } else {
            string = null;
        }
        c19766412Ff.LIZJ = string;
        if (awemeRawAd != null && (adId = awemeRawAd.getAdId()) != null) {
            jLongValue = adId.longValue();
        } else {
            jLongValue = 0;
        }
        c19766412Ff.LIZLLL = jLongValue;
        if (awemeRawAd != null && (groupId = awemeRawAd.getGroupId()) != null) {
            string2 = groupId.toString();
        } else {
            string2 = null;
        }
        c19766412Ff.LJ = string2;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        c19766412Ff.LJFF = logExtra;
        if (awemeRawAd != null) {
            appName = awemeRawAd.getAppName();
        } else {
            appName = null;
        }
        c19766412Ff.LJI = appName;
        if (awemeRawAd != null) {
            packageName = awemeRawAd.getPackageName();
        } else {
            packageName = null;
        }
        c19766412Ff.LJII = packageName;
        if (awemeRawAd != null) {
            appIcon = awemeRawAd.getAppIcon();
        } else {
            appIcon = null;
        }
        c19766412Ff.LJIIIIZZ = appIcon;
        if (awemeRawAd != null) {
            linkMode = awemeRawAd.getLinkMode();
        } else {
            linkMode = 0;
        }
        c19766412Ff.LJIIIZ = linkMode;
        if (awemeRawAd != null) {
            downloadMode = awemeRawAd.getDownloadMode();
        } else {
            downloadMode = 0;
        }
        c19766412Ff.LJIIJ = downloadMode;
        if (awemeRawAd != null) {
            awemeRawAd.isSupportMultiple();
            webUrl = awemeRawAd.getWebUrl();
        } else {
            webUrl = null;
        }
        c19766412Ff.LJIIJJI = webUrl;
        if (awemeRawAd != null) {
            webTitle = awemeRawAd.getWebTitle();
        } else {
            webTitle = null;
        }
        c19766412Ff.LJIIL = webTitle;
        if (awemeRawAd != null) {
            openUrl = awemeRawAd.getOpenUrl();
        } else {
            openUrl = null;
        }
        c19766412Ff.LJIILIIL = openUrl;
        if (awemeRawAd != null) {
            title = awemeRawAd.getTitle();
        } else {
            title = null;
        }
        c19766412Ff.LJIILJJIL = title;
        if (awemeRawAd != null && awemeRawAd.isHardAd()) {
            downloadUrl = awemeRawAd.getDownloadUrl();
        } else {
            try {
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                    extra = anchorInfo.getExtra();
                } else {
                    extra = null;
                }
                downloadUrl = JSONObjectProtectorUtils.getString(new JSONObject(extra), "download_url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("soft ad, url:");
                sb.append(downloadUrl);
                ALog.i("XPlayerAdModelUtils", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.gro4.ut.xpl7", "con1txplaadmod", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.w("XPlayerAdModelUtils", Log.getStackTraceString(th));
                if (awemeRawAd != null) {
                    downloadUrl = awemeRawAd.getDownloadUrl();
                }
            }
            if (!StringExtKt.isNotNullOrEmpty(downloadUrl)) {
                if (awemeRawAd != null) {
                    downloadUrl = awemeRawAd.getDownloadUrl();
                } else {
                    downloadUrl = null;
                }
            }
        }
        c19766412Ff.LJIILL = downloadUrl;
        if (awemeRawAd != null) {
            buttonText = awemeRawAd.getButtonText();
        } else {
            buttonText = null;
        }
        c19766412Ff.LJIILLIIL = buttonText;
        if (awemeRawAd != null && (cardInfos = awemeRawAd.getCardInfos()) != null && (cardStruct = cardInfos.get("7")) != null) {
            cardUrl = cardStruct.getCardUrl();
        } else {
            cardUrl = null;
        }
        c19766412Ff.LJIIZILJ = cardUrl;
        if (awemeRawAd != null) {
            quickAppUrl = awemeRawAd.getQuickAppUrl();
        } else {
            quickAppUrl = null;
        }
        c19766412Ff.LJIJ = quickAppUrl;
        if (awemeRawAd != null && (clickTrackUrlList = awemeRawAd.getClickTrackUrlList()) != null) {
            urlList = clickTrackUrlList.getUrlList();
        } else {
            urlList = null;
        }
        c19766412Ff.LJIJI = urlList;
        if (awemeRawAd != null && (appPkgInfo = awemeRawAd.getAppPkgInfo()) != null) {
            zShouldShow = appPkgInfo.shouldShow();
        } else {
            zShouldShow = false;
        }
        c19766412Ff.LJIJJ = zShouldShow;
        if (awemeRawAd != null) {
            appPkgInfoDeveloperName = awemeRawAd.getAppPkgInfoDeveloperName();
        } else {
            appPkgInfoDeveloperName = null;
        }
        c19766412Ff.LJIJJLI = appPkgInfoDeveloperName;
        if (awemeRawAd != null) {
            appPkgInfoPermissionUrl = awemeRawAd.getAppPkgInfoPermissionUrl();
        } else {
            appPkgInfoPermissionUrl = null;
        }
        c19766412Ff.LJIL = appPkgInfoPermissionUrl;
        if (awemeRawAd != null) {
            appPkgInfoPolicyUrl = awemeRawAd.getAppPkgInfoPolicyUrl();
        } else {
            appPkgInfoPolicyUrl = null;
        }
        c19766412Ff.LJJ = appPkgInfoPolicyUrl;
        if (awemeRawAd != null) {
            appPkgInfoVersionName = awemeRawAd.getAppPkgInfoVersionName();
        }
        c19766412Ff.LJJI = appPkgInfoVersionName;
        c19766412Ff.LJJIFFI = str;
        if (awemeRawAd != null) {
            zIsRealAuthor = awemeRawAd.isRealAuthor();
        }
        c19766412Ff.LJJII = zIsRealAuthor;
        c19766412Ff.LJJIII = user;
        return c19766412Ff;
    }
}
