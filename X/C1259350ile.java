package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ile, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259350ile {
    public static boolean LIZ(Uri uri) {
        String queryParameter;
        if (uri == null || !"aweme".equals(uri.getHost())) {
            return false;
        }
        try {
            queryParameter = uri.getQueryParameter("gd_label");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.ads1", "fvipus", "java/lang/Throwable", ProfileManager.VERSION);
            queryParameter = "";
        }
        if (!"click_push_recommend".equals(queryParameter) && !"click_push_newvideo".equals(queryParameter) && !"click_push_videoat".equals(queryParameter)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(Uri uri, boolean z) {
        String queryParameter;
        if (LIZ(uri)) {
            C1992607kX.LIZIZ().LIZIZ = uri;
            C1992607kX c1992607kXLIZIZ = C1992607kX.LIZIZ();
            String queryParameter2 = "";
            ArrayList arrayList = new ArrayList();
            if (uri != null) {
                String path = uri.getPath();
                if (LIZ(uri)) {
                    if (!StringUtils.isEmpty(path) && path.startsWith("/detail/")) {
                        arrayList.add(uri.getLastPathSegment());
                    } else if (!StringUtils.isEmpty(path) && path.startsWith("/detail_list")) {
                        try {
                            queryParameter = uri.getQueryParameter("gids");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.ads1", "extaids", "java/lang/Throwable", ProfileManager.VERSION);
                            queryParameter = "";
                        }
                        int i = 0;
                        if (!StringUtils.isEmpty(queryParameter)) {
                            String[] strArrSplit = queryParameter.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            int length = strArrSplit.length;
                            while (i < length) {
                                arrayList.add(strArrSplit[i]);
                                i++;
                            }
                        } else {
                            try {
                                queryParameter2 = uri.getQueryParameter("push_params");
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.ads1", "extaids", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (!StringUtils.isEmpty(queryParameter2)) {
                                try {
                                    String strOptString = new JSONObject(queryParameter2).optString("gids");
                                    if (!StringUtils.isEmpty(strOptString)) {
                                        String[] strArrSplit2 = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        int length2 = strArrSplit2.length;
                                        while (i < length2) {
                                            arrayList.add(strArrSplit2[i]);
                                            i++;
                                        }
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ads1", "extaids", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.ads1", "extaids", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                        }
                    }
                }
            }
            c1992607kXLIZIZ.getClass();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    C1992707kY c1992707kY = new C1992707kY();
                    c1992707kY.LIZ = str;
                    synchronized (c1992607kXLIZIZ) {
                        if (!((ArrayList) c1992607kXLIZIZ.LIZ).contains(c1992707kY)) {
                            ((ArrayList) c1992607kXLIZIZ.LIZ).add(c1992707kY);
                        }
                    }
                }
            }
            C1992607kX.LIZIZ().getClass();
            try {
                if (C1259360ilf.LIZ && z) {
                    String lastPathSegment = "";
                    if (uri != null) {
                        String path2 = uri.getPath();
                        if (LIZ(uri) && !StringUtils.isEmpty(path2) && path2.startsWith("/detail/")) {
                            lastPathSegment = uri.getLastPathSegment();
                        }
                    }
                    C1259320ilb.LJFF.LIZIZ().LIZ(lastPathSegment);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ap.ads1", "dedvi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
