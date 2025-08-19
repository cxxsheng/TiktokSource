package X;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.0qHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1548420qHt {
    public static boolean LIZJ(String str) {
        if (!StringUtils.isEmpty(str) && ProfileManager.VERSION.equals(str)) {
            return true;
        }
        return false;
    }

    public static Intent LIZIZ(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            Intent intent = new Intent();
            String queryParameter = uri.getQueryParameter("url");
            if (StringUtils.isEmpty(queryParameter)) {
                return null;
            }
            boolean zLIZJ = LIZJ(uri.getQueryParameter("no_hw"));
            boolean zLIZJ2 = LIZJ(uri.getQueryParameter("hide_more"));
            boolean zLIZJ3 = LIZJ(uri.getQueryParameter("hide_bar"));
            boolean zLIZJ4 = LIZJ(uri.getQueryParameter("hide_status_bar"));
            boolean zLIZJ5 = LIZJ(uri.getQueryParameter("hide_nav_bar"));
            boolean zLIZJ6 = LIZJ(uri.getQueryParameter("hide_more"));
            if (zLIZJ3 || zLIZJ5) {
                intent.putExtra("hide_nav_bar", true);
            }
            if (zLIZJ4) {
                intent.putExtra("hide_status_bar", true);
            }
            String queryParameter2 = uri.getQueryParameter("ad_id");
            if (!StringUtils.isEmpty(queryParameter2)) {
                try {
                    intent.putExtra("ad_id", Long.parseLong(queryParameter2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.ba.abs2", "gwecon4int2", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            String strDecode = URLDecoder.decode(queryParameter, "UTF-8");
            intent.setData(Uri.parse(strDecode));
            intent.putExtra("swipe_mode", 2);
            intent.putExtra("show_toolbar", true);
            if (zLIZJ) {
                intent.putExtra("bundle_no_hw_acceleration", true);
            }
            if (zLIZJ2) {
                intent.putExtra("hide_more", true);
            }
            if (!zLIZJ6) {
                intent.putExtra("hide_more", zLIZJ6);
            }
            String queryParameter3 = uri.getQueryParameter(MiPushMessage.KEY_TITLE);
            if (StringUtils.isEmpty(queryParameter3)) {
                queryParameter3 = Uri.parse(strDecode).getQueryParameter(MiPushMessage.KEY_TITLE);
            }
            String queryParameter4 = uri.getQueryParameter("title_extra");
            if (!StringUtils.isEmpty(queryParameter4)) {
                queryParameter3 = queryParameter4;
            }
            if (!StringUtils.isEmpty(queryParameter3)) {
                intent.putExtra(MiPushMessage.KEY_TITLE, queryParameter3);
            } else {
                intent.putExtra(MiPushMessage.KEY_TITLE, " ");
                intent.putExtra("use_webview_title", true);
            }
            String queryParameter5 = uri.getQueryParameter("gd_label");
            if (!StringUtils.isEmpty(queryParameter5)) {
                intent.putExtra("gd_label", queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("gd_ext_json");
            if (!StringUtils.isEmpty(queryParameter6)) {
                intent.putExtra("gd_ext_json", queryParameter6);
            }
            String queryParameter7 = uri.getQueryParameter("webview_track_key");
            if (!StringUtils.isEmpty(queryParameter7)) {
                intent.putExtra("webview_track_key", queryParameter7);
            }
            String queryParameter8 = uri.getQueryParameter("wap_headers");
            if (!StringUtils.isEmpty(queryParameter8)) {
                intent.putExtra("wap_headers", queryParameter8);
                return intent;
            }
            return intent;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.ba.abs2", "gwecon4int2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZ(int i, String str) {
        if (str != null && NetworkUtils.LIZJ(str)) {
            try {
                if (!((ArrayList) C1520340pYb.LIZ(Collections.singletonList("host"), false)).contains(Uri.parse(str).getHost())) {
                    return str;
                }
                StringBuilder sb = new StringBuilder(str);
                if (!str.contains("?")) {
                    sb.append("?");
                } else {
                    sb.append("&");
                }
                sb.append("status_bar_height=" + i);
                return sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.ba.abs2", "apurwstabarhe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }
}
