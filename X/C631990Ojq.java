package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.0Ojq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631990Ojq {
    public static String LIZJ(String str) {
        if (TextUtils.isEmpty("")) {
            return str;
        }
        return O.C(str, "/");
    }

    public static String LIZ(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z").format(new Date(j));
    }

    public static String LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() >= 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, 9));
            sb.append("****");
            sb.append(str.substring(str.length() - 10));
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static String LIZIZ(String str, String str2) {
        String str3;
        String[] strArrSplit;
        String str4;
        try {
            str3 = (String) C454670HlW.LIZIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.ut.Utils", "getCookieArray", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            str3 = null;
        }
        if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.split(";")) != null) {
            for (int i = 0; i < strArrSplit.length; i++) {
                String str5 = strArrSplit[i];
                if (str5 != null) {
                    strArrSplit[i] = str5.trim();
                }
            }
            if (strArrSplit.length != 0) {
                for (String str6 : strArrSplit) {
                    if (!TextUtils.isEmpty(str6)) {
                        String[] strArrSplit2 = str6.split("=");
                        if (strArrSplit2.length >= 2 && (str4 = strArrSplit2[0]) != null && str4.trim().equalsIgnoreCase(str2)) {
                            return strArrSplit2[1];
                        }
                    }
                }
                return "";
            }
            return "";
        }
        return "";
    }
}
