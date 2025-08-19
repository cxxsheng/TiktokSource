package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0jHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278980jHJ extends AbstractC1256600ihD {
    public static final Pattern LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("/douyin/webcast/reflow/\\d*");

    public C1278980jHJ(Context context) {
        super(context);
    }

    public static boolean LIZLLL(String str) {
        boolean zMatches;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            zMatches = LIZJ.matcher(str).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sho5.sha9", "matlivref7", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            zMatches = false;
        }
        if (!C00CU.LIZ || !zMatches) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(Uri uri) {
        if (uri != null) {
            try {
                String path = uri.getPath();
                if (path == null) {
                    CrashlyticsWrapper.log("tag", "path null");
                    return null;
                }
                if (path.startsWith("/h5/share/")) {
                    return LJ(uri, "/h5/share/");
                }
                if (path.startsWith("/share/")) {
                    return LJ(uri, "/share/");
                }
                if (path.startsWith("/i18n/share/")) {
                    return LJ(uri, "/i18n/share/");
                }
                if (!path.startsWith("/views/product/item2") && !path.startsWith("/views/product/detail")) {
                    if (path.startsWith("/redirect")) {
                        CrashlyticsWrapper.log("tag", "path start with TIKTOK_SHARE_PREFIX_UNITE");
                        return null;
                    }
                    if (LIZLLL(path)) {
                        return "live";
                    }
                } else {
                    return "commerce_product_detail";
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sho5.sha9", "gshty", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return null;
    }

    public static int LJFF(Uri uri) {
        uri.getHost();
        String strLIZIZ = C022H.LIZIZ(uri.toString(), "schema_type");
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                return Integer.parseInt(strLIZIZ);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sho5.sha9", "trgscty", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (CollectionUtils.isEmpty(pathSegments) || pathSegments.size() < 3 || !TextUtils.equals("share", pathSegments.get(0))) {
            return 0;
        }
        String str = pathSegments.get(1);
        pathSegments.get(2);
        return QrCodeImpl.LJIIJJI().LIZLLL(str);
    }

    @Override // X.AbstractC1256600ihD
    public final Uri LIZ(Uri uri) {
        Uri uriLIZJ = null;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sho5.sha9", "gawuri", "java/lang/Exception", ProfileManager.VERSION);
            Log.e("ShareLinkToAwemeScheme", "share link to ameme scheme Exception");
        }
        if (!uri.toString().contains("microapp") && !uri.toString().contains("microgame")) {
            if (!TextUtils.isEmpty(uri.getQueryParameter("redirect_url"))) {
                try {
                    uriLIZJ = Uri.parse(uri.getQueryParameter("redirect_url"));
                    return uriLIZJ;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.sho5.sha9", "gawuri", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return uriLIZJ;
                }
            }
            try {
                uriLIZJ = LIZJ(uri);
                return uriLIZJ;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ap.sho5.sha9", "gawuri", "java/lang/Exception", ProfileManager.VERSION);
                return uriLIZJ;
            }
        }
        String microActualCode = ShareServiceImpl.LIZIZ().getMicroActualCode(uri.toString());
        if (!TextUtils.isEmpty(microActualCode) && !TextUtils.equals(uri.toString(), microActualCode)) {
            uriLIZJ = Uri.parse(microActualCode);
            if (uri.getBooleanQueryParameter("backurl", false)) {
                Uri.Builder builderBuildUpon = uriLIZJ.buildUpon();
                builderBuildUpon.appendQueryParameter("backurl", uri.getQueryParameter("backurl"));
                return builderBuildUpon.build();
            }
            return uriLIZJ;
        }
        try {
            uriLIZJ = LIZJ(uri);
            return uriLIZJ;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ap.sho5.sha9", "gawuri", "java/lang/Exception", ProfileManager.VERSION);
            return uriLIZJ;
        }
        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sho5.sha9", "gawuri", "java/lang/Exception", ProfileManager.VERSION);
        Log.e("ShareLinkToAwemeScheme", "share link to ameme scheme Exception");
        return uriLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LIZJ(android.net.Uri r17) {
        /*
            Method dump skipped, instructions count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1278980jHJ.LIZJ(android.net.Uri):android.net.Uri");
    }

    public static String LJ(Uri uri, String str) {
        String path = uri.getPath();
        int iIndexOf = path.indexOf(str) + str.length();
        return path.substring(iIndexOf, path.indexOf("/", iIndexOf));
    }
}
