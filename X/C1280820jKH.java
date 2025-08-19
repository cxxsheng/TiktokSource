package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0jKH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280820jKH {
    public static String LIZIZ(Throwable th) {
        PrintWriter printWriter;
        String string = null;
        try {
            StringWriter stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                Throwable cause = th.getCause();
                if (cause != null) {
                    cause.printStackTrace(printWriter);
                    Throwable cause2 = cause.getCause();
                    if (cause2 != null) {
                        cause2.printStackTrace(printWriter);
                    }
                }
                string = stringWriter.toString();
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ttn.ut.TtnetUtil", "outthr3sta4tra1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return string;
                } finally {
                    if (printWriter != null) {
                        printWriter.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            printWriter = null;
        }
        return string;
    }

    public static void LIZJ(String str, List<String> list) {
        if (!StringUtils.isEmpty(str) && list != null) {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!StringUtils.isEmpty(str2) && !LIZ(str2, list)) {
                    list.add(str2.trim());
                }
            }
        }
    }

    public static void LIZLLL(LRUCache<String, Retrofit> lRUCache, Interceptor interceptor) {
        if (lRUCache != null && lRUCache.LJ() > 0) {
            Map<String, Retrofit> map = lRUCache.map();
            Collection<Retrofit> collectionValues = map.values();
            synchronized (map) {
                Iterator<Retrofit> it = collectionValues.iterator();
                while (it.hasNext()) {
                    List<Interceptor> listInterceptors = it.next().interceptors();
                    if (listInterceptors != null && !listInterceptors.contains(interceptor)) {
                        listInterceptors.add(interceptor);
                    }
                }
            }
        }
    }

    public static void LJ(LRUCache<String, Retrofit> lRUCache, Interceptor interceptor) {
        if (lRUCache != null && lRUCache.LJ() > 0) {
            Map<String, Retrofit> map = lRUCache.map();
            Collection<Retrofit> collectionValues = map.values();
            synchronized (map) {
                Iterator<Retrofit> it = collectionValues.iterator();
                while (it.hasNext()) {
                    List<Interceptor> listInterceptors = it.next().interceptors();
                    if (listInterceptors != null) {
                        listInterceptors.remove(interceptor);
                    }
                }
            }
        }
    }

    public static boolean LIZ(String str, List<String> list) {
        boolean zEndsWith;
        if (!StringUtils.isEmpty(str) && !Lists.isEmpty(list)) {
            for (String str2 : list) {
                if (!StringUtils.isEmpty(str2)) {
                    if (C1280550jJq.LJ) {
                        if (str.endsWith(str2)) {
                            return true;
                        }
                    } else if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                        if (!str.equalsIgnoreCase(str2)) {
                            String lowerCase = str.toLowerCase();
                            if (str2.startsWith(".")) {
                                zEndsWith = lowerCase.endsWith(str2.toLowerCase());
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(".");
                                sb.append(str2.toLowerCase());
                                zEndsWith = lowerCase.endsWith(StringBuilderCache.release(sb));
                            }
                            if (zEndsWith) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
