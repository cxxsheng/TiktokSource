package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0ihJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256660ihJ {
    public Map<String, String> LJI;
    public int LJII;
    public Map<String, String> LJIIJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    public final Map<String, String> LIZIZ(Uri uri) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (uri == null) {
            return linkedHashMap;
        }
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.isEmpty(str)) {
                String queryParameter = uri.getQueryParameter(str);
                boolean z = false;
                try {
                    Uri uri2 = Uri.parse(queryParameter);
                    if (uri2.isAbsolute() && uri2.isHierarchical()) {
                        z = true;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.dee9", "isuri", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (z) {
                    this.LJII++;
                    this.LJIIIIZZ = str;
                    this.LJIIIZ = queryParameter;
                    Uri uri3 = Uri.parse(queryParameter);
                    this.LJIIJ = new LinkedHashMap();
                    for (String str2 : uri3.getQueryParameterNames()) {
                        this.LJIIJ.put(str2, uri3.getQueryParameter(str2));
                    }
                }
                linkedHashMap.put(str, queryParameter);
            }
        }
        return linkedHashMap;
    }

    public static C1256660ihJ LIZ(Uri uri) {
        C1256660ihJ c1256660ihJ = new C1256660ihJ();
        if (uri == null) {
            c1256660ihJ.LIZ = "uri_null://uri_null/123456?query=uri_null";
            c1256660ihJ.LIZJ = "uri_null";
            c1256660ihJ.LJFF = "uri_null";
            c1256660ihJ.LIZLLL = "uri_null";
            c1256660ihJ.LJ = "uri_null";
            c1256660ihJ.LIZIZ = "uri_null://uri_null";
            return c1256660ihJ;
        }
        try {
            c1256660ihJ.LIZ = uri.toString();
            c1256660ihJ.LIZJ = uri.getScheme();
            c1256660ihJ.LJFF = uri.getHost();
            new StringBuilder();
            String strC = O.C(uri.getHost(), uri.getPath());
            c1256660ihJ.LIZLLL = strC;
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null && lastPathSegment.length() > 0 && lastPathSegment.matches("[0-9]{2,}")) {
                strC = strC.replace(lastPathSegment, ":id");
            }
            c1256660ihJ.LJ = strC;
            new StringBuilder();
            c1256660ihJ.LIZIZ = O.C(c1256660ihJ.LIZJ, "://", c1256660ihJ.LJ);
            c1256660ihJ.LJI = c1256660ihJ.LIZIZ(uri);
            return c1256660ihJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.dee9", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            c1256660ihJ.LIZ = "error://error/123456?query=error";
            c1256660ihJ.LIZJ = "error";
            c1256660ihJ.LJFF = "error";
            c1256660ihJ.LIZLLL = "error";
            c1256660ihJ.LJ = "error";
            c1256660ihJ.LIZIZ = "error://error";
            return c1256660ihJ;
        }
    }
}
