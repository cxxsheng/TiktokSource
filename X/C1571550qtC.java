package X;

import O.O;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571550qtC {
    public static long LIZJ;
    public static C1571550qtC LIZLLL;
    public final Map<String, C1571640qtL> LIZ = new ConcurrentHashMap();
    public final SharedPreferences LIZIZ;

    public static C1571550qtC LIZ() {
        if (LIZLLL == null) {
            synchronized (C1571550qtC.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1571550qtC();
                }
            }
        }
        return LIZLLL;
    }

    public C1571550qtC() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(SecLinkFacade.LIZ, "sec_config", 0);
        this.LIZIZ = sharedPreferences;
        LIZJ = sharedPreferences.getLong("valid_time", 900000L);
    }

    public final boolean LIZJ(String str) {
        C1571640qtL c1571640qtL = (C1571640qtL) ((ConcurrentHashMap) this.LIZ).get(str);
        if (c1571640qtL == null) {
            return false;
        }
        if (System.currentTimeMillis() - c1571640qtL.LIZ > LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UrlSecLinkCache url : ");
            sb.append(str);
            sb.append(" exceed the time limit.");
            StringBuilderCache.release(sb);
            C1571430qt0.LIZJ("UrlSecLinkCache");
            try {
                ((ConcurrentHashMap) this.LIZ).remove(str);
                ((ConcurrentHashMap) this.LIZ).remove(str + "/");
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ca.UrlSecLinkCache", "rem", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return true;
    }

    public final C1557280qWB LIZIZ(String str, String str2) {
        boolean zLIZJ;
        if (!TextUtils.isEmpty(str)) {
            str2 = str + "_" + str2;
        }
        try {
            boolean zLIZJ2 = LIZJ(str2);
            if (str2.length() > 0) {
                zLIZJ = LIZJ(str2.substring(0, str2.length() - 1));
            } else {
                zLIZJ = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("/");
            boolean zLIZJ3 = LIZJ(StringBuilderCache.release(sb));
            if (zLIZJ2 || zLIZJ || zLIZJ3) {
                C1571640qtL c1571640qtL = (C1571640qtL) ((ConcurrentHashMap) this.LIZ).get(str2);
                if (c1571640qtL != null) {
                    return c1571640qtL.LIZIZ;
                }
                if (str2.length() > 0) {
                    C1571640qtL c1571640qtL2 = (C1571640qtL) ((ConcurrentHashMap) this.LIZ).get(str2.substring(0, str2.length() - 1));
                    if (c1571640qtL2 != null) {
                        return c1571640qtL2.LIZIZ;
                    }
                }
                if (str2.length() > 0) {
                    C1571640qtL c1571640qtL3 = (C1571640qtL) ((ConcurrentHashMap) this.LIZ).get(str2.concat("/"));
                    if (c1571640qtL3 != null) {
                        return c1571640qtL3.LIZIZ;
                    }
                    return null;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ca.UrlSecLinkCache", "gvalca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZLLL(String str, String str2, C1557280qWB c1557280qWB) {
        try {
            Map<String, C1571640qtL> map = this.LIZ;
            if (!TextUtils.isEmpty(str)) {
                new StringBuilder();
                str2 = O.C(str, "_", str2);
            }
            ((ConcurrentHashMap) map).put(str2, new C1571640qtL(c1557280qWB));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.ca.UrlSecLinkCache", "saca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
