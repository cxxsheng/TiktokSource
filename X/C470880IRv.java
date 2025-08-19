package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.0IRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470880IRv {
    public static Set<String> LIZ;
    public static List<String> LIZIZ;

    public static void LIZIZ() {
        if (LIZ == null) {
            LIZ = new HashSet();
            String strLIZLLL = C470890IRw.LIZ.LIZLLL();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                for (String str : strLIZLLL.split(";")) {
                    if (str != null) {
                        ((HashSet) LIZ).add(str.trim());
                    }
                }
            }
        }
        if (LIZIZ == null) {
            LIZIZ = new ArrayList();
            String strLJ = C470890IRw.LIZ.LJ();
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = ".gov.cn";
            }
            for (String str2 : strLJ.split(";")) {
                if (str2 != null) {
                    ((ArrayList) LIZIZ).add(str2.trim());
                }
            }
        }
    }

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new URL(str).getHost();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.saf23", "ghosornu", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZIZ("SafeBrowsingWhitelist", "Failed to parse url: " + str + " - with exception: " + e);
            return null;
        }
    }

    public static boolean LIZJ(String str) {
        Set<String> set;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHostWhitelistedOrNotSure url: ");
        sb.append(str);
        C1181120gjT.LIZIZ("SafeBrowsingWhitelist", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str) || (set = LIZ) == null || ((HashSet) set).isEmpty() || ((HashSet) LIZ).contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(String str) {
        int iIndexOf;
        List<String> list = LIZIZ;
        if (list != null && !((ArrayList) list).isEmpty() && !TextUtils.isEmpty(str)) {
            String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host)) {
                Iterator it = ((ArrayList) LIZIZ).iterator();
                while (it.hasNext()) {
                    if (host.endsWith((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        String strLIZ = LIZ(str);
        if (LIZJ(strLIZ) || strLIZ == null || (iIndexOf = strLIZ.indexOf(".")) <= 0) {
            return true;
        }
        return LIZJ(strLIZ.substring(iIndexOf + 1));
    }
}
