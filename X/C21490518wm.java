package X;

import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21490518wm {
    public static AdRouterParams LIZ(C21505818zF mannorContextHolder, JSONObject jSONObject) {
        String nativeSiteConfig;
        String strLIZIZ;
        JSONObject jSONObjectOptJSONObject;
        String downloadUrl;
        String appName;
        String appIcon;
        String packageName;
        String siteId;
        String appData;
        List<String> listLIZ;
        String nativeSiteAdInfo;
        Long creativeId;
        String webUrl;
        String openUrl;
        String webTitle;
        String type;
        int mDownloadMode;
        String strOptString;
        String strOptString2;
        AdData adData;
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        AdData adData2 = mannorContextHolder.LIZIZ;
        Long adId = null;
        if (adData2 == null) {
            nativeSiteConfig = null;
        } else {
            nativeSiteConfig = adData2.getNativeSiteConfig();
        }
        C1569370qpg c1569370qpgLIZ = C1569390qpi.LIZ(nativeSiteConfig);
        if (c1569370qpgLIZ == null) {
            strLIZIZ = null;
        } else {
            strLIZIZ = c1569370qpgLIZ.LIZIZ();
        }
        if (jSONObject == null) {
            jSONObjectOptJSONObject = null;
        } else {
            jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        }
        AdData adData3 = mannorContextHolder.LIZIZ;
        if (adData3 == null) {
            downloadUrl = null;
        } else {
            downloadUrl = adData3.getDownloadUrl();
        }
        String strLIZ = C927150a7q.LIZ(downloadUrl);
        String str = "";
        if (strLIZ == null && (jSONObjectOptJSONObject == null || (strLIZ = jSONObjectOptJSONObject.optString("download_url", "")) == null)) {
            strLIZ = "";
        }
        AdData adData4 = mannorContextHolder.LIZIZ;
        if (adData4 == null) {
            appName = null;
        } else {
            appName = adData4.getAppName();
        }
        String strLIZ2 = C927150a7q.LIZ(appName);
        if (strLIZ2 == null && (jSONObjectOptJSONObject == null || (strLIZ2 = jSONObjectOptJSONObject.optString("download_app_name", "")) == null)) {
            strLIZ2 = "";
        }
        AdData adData5 = mannorContextHolder.LIZIZ;
        if (adData5 == null) {
            appIcon = null;
        } else {
            appIcon = adData5.getAppIcon();
        }
        String strLIZ3 = C927150a7q.LIZ(appIcon);
        if (strLIZ3 == null) {
            if (jSONObjectOptJSONObject == null) {
                strOptString2 = null;
            } else {
                strOptString2 = jSONObjectOptJSONObject.optString("download_app_icon", "");
            }
            strLIZ3 = C927150a7q.LIZ(strOptString2);
            if (strLIZ3 == null && ((adData = mannorContextHolder.LIZIZ) == null || (strLIZ3 = adData.getAvatarUrl()) == null)) {
                strLIZ3 = "";
            }
        }
        AdData adData6 = mannorContextHolder.LIZIZ;
        if (adData6 == null) {
            packageName = null;
        } else {
            packageName = adData6.getPackageName();
        }
        String strLIZ4 = C927150a7q.LIZ(packageName);
        if (strLIZ4 == null) {
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString(Constants.PACKAGE_NAME, "")) != null) {
                str = strOptString;
            }
        } else {
            str = strLIZ4;
        }
        C1558200qXf c1558200qXf = new C1558200qXf();
        c1558200qXf.LIZ.LJFF.put("style_template", mannorContextHolder.LIZJ);
        c1558200qXf.LIZ.getLynxData().LIZIZ = strLIZIZ;
        AdData adData7 = mannorContextHolder.LIZIZ;
        if (adData7 == null) {
            siteId = null;
        } else {
            siteId = adData7.getSiteId();
        }
        c1558200qXf.LIZ.getLynxData().LIZLLL = siteId;
        AdData adData8 = mannorContextHolder.LIZIZ;
        if (adData8 == null) {
            appData = null;
        } else {
            appData = adData8.getAppData();
        }
        c1558200qXf.LIZ.getLynxData().LJ = appData;
        if (c1569370qpgLIZ == null) {
            listLIZ = null;
        } else {
            listLIZ = c1569370qpgLIZ.LIZ();
        }
        c1558200qXf.LJI(listLIZ);
        AdData adData9 = mannorContextHolder.LIZIZ;
        if (adData9 == null) {
            nativeSiteAdInfo = null;
        } else {
            nativeSiteAdInfo = adData9.getNativeSiteAdInfo();
        }
        c1558200qXf.LIZ.getLynxData().LIZJ = nativeSiteAdInfo;
        AdData adData10 = mannorContextHolder.LIZIZ;
        if (adData10 == null) {
            creativeId = null;
        } else {
            creativeId = adData10.getCreativeId();
        }
        c1558200qXf.LJ(String.valueOf(creativeId));
        c1558200qXf.LJII(mannorContextHolder.LJ);
        AdData adData11 = mannorContextHolder.LIZIZ;
        if (adData11 == null) {
            webUrl = null;
        } else {
            webUrl = adData11.getWebUrl();
        }
        c1558200qXf.LJIIJJI(webUrl);
        AdData adData12 = mannorContextHolder.LIZIZ;
        if (adData12 == null) {
            openUrl = null;
        } else {
            openUrl = adData12.getOpenUrl();
        }
        c1558200qXf.LJIIIIZZ(openUrl);
        AdData adData13 = mannorContextHolder.LIZIZ;
        if (adData13 == null) {
            webTitle = null;
        } else {
            webTitle = adData13.getWebTitle();
        }
        c1558200qXf.LJIIJ(webTitle);
        AdData adData14 = mannorContextHolder.LIZIZ;
        if (adData14 == null) {
            type = null;
        } else {
            type = adData14.getType();
        }
        c1558200qXf.LIZIZ(type);
        c1558200qXf.LIZLLL(strLIZ2);
        c1558200qXf.LJIIIZ(str);
        c1558200qXf.LJFF(strLIZ);
        c1558200qXf.LIZJ(strLIZ3);
        AdData adData15 = mannorContextHolder.LIZIZ;
        if (adData15 == null) {
            mDownloadMode = 0;
        } else {
            mDownloadMode = adData15.getMDownloadMode();
        }
        c1558200qXf.LIZ.getDownloadData().LJII = mDownloadMode;
        AdData adData16 = mannorContextHolder.LIZIZ;
        if (adData16 != null) {
            adId = adData16.getAdId();
        }
        c1558200qXf.LIZ(String.valueOf(adId));
        return c1558200qXf.LIZ;
    }
}
