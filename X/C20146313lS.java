package X;

import Y.ARunnableS171S0200000_40;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.RequestException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.13lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20146313lS {
    public static final TransmitHandler LIZ;
    public static final Charset LIZIZ;
    public static final TransmitThreadPoolExecutor LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Util_<clinit>_mainThreadHandler");
        LIZ = transmitHandler;
        LIZIZ = Charset.forName("UTF-8");
        LIZJ = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    public static void LIZIZ(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void LJIIIIZZ(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            LIZ.post(runnable);
        }
    }

    public static boolean LJIIIZ(String str) {
        if (str != null) {
            if (str.startsWith("http://") || str.startsWith("https://")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static List<String> LJFF(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                if (LJIIIZ(str)) {
                    arrayList.add(str);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public static void LJII(Runnable runnable) {
        boolean z;
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LIZJ.execute(runnable);
            C13VE.LJFF("TAG_PROXY_UTIL", "invoke in pool thread", null);
        } else {
            runnable.run();
            C13VE.LJFF("TAG_PROXY_UTIL", "invoke calling thread", null);
        }
    }

    public static List<String> LJIILIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!TextUtils.isEmpty(str2)) {
                String strTrim = str2.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    arrayList.add(strTrim);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static String LJIILL(List<C20146213lR> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (C20146213lR c20146213lR : list) {
                sb.append(c20146213lR.LIZ);
                sb.append(": ");
                sb.append(c20146213lR.LIZIZ);
                sb.append("\r\n");
            }
            return sb.toString();
        }
        return "";
    }

    public static int LJIIJ(C20146713lW c20146713lW) {
        int iLastIndexOf;
        if (c20146713lW == null) {
            return -1;
        }
        int i = c20146713lW.b;
        if (i == 200) {
            return LJIILJJIL(c20146713lW.LIZIZ("Content-Length", null), -1);
        }
        if (i == 206) {
            String strLIZIZ = c20146713lW.LIZIZ("Content-Range", null);
            if (!TextUtils.isEmpty(strLIZIZ) && (iLastIndexOf = strLIZIZ.lastIndexOf("/")) >= 0 && iLastIndexOf < strLIZIZ.length() - 1) {
                return LJIILJJIL(strLIZIZ.substring(iLastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    public static void LIZJ(List<C20146213lR> list) {
        if (list == null) {
            return;
        }
        C13VE.LJ("TAG_PROXY_PRE_FILTER", list.toString(), null);
        LJIIJJI("Host", list);
        LJIIJJI("Keep-Alive", list);
        List listLJI = LJI("Connection", list);
        if (listLJI != null && !listLJI.isEmpty()) {
            Iterator it = listLJI.iterator();
            while (it.hasNext()) {
                List<String> listLJIILIIL = LJIILIIL(((C20146213lR) it.next()).LIZIZ);
                if (listLJIILIIL != null) {
                    Iterator<String> it2 = listLJIILIIL.iterator();
                    while (it2.hasNext()) {
                        LJIIJJI(it2.next(), list);
                    }
                }
            }
        }
        LJIIJJI("Connection", list);
        List listLJI2 = LJI("Proxy-Connection", list);
        if (listLJI2 != null && !listLJI2.isEmpty()) {
            Iterator it3 = listLJI2.iterator();
            while (it3.hasNext()) {
                List<String> listLJIILIIL2 = LJIILIIL(((C20146213lR) it3.next()).LIZIZ);
                if (listLJIILIIL2 != null) {
                    Iterator<String> it4 = listLJIILIIL2.iterator();
                    while (it4.hasNext()) {
                        LJIIJJI(it4.next(), list);
                    }
                }
            }
        }
        LJIIJJI("Proxy-Connection", list);
        C13VE.LJ("TAG_PROXY_PRE_FILTER", list.toString(), null);
    }

    public static int LJIILJJIL(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static void LJIIJJI(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C20146213lR) it.next()).LIZ.equalsIgnoreCase(str)) {
                it.remove();
            }
        }
    }

    public static List LJI(String str, List list) {
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            C20146213lR c20146213lR = (C20146213lR) it.next();
            if (c20146213lR.LIZ.equalsIgnoreCase(str)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c20146213lR);
            }
        }
        return arrayList;
    }

    public static String LIZLLL(C19843112de c19843112de, int i) {
        StringBuilder sb = new StringBuilder();
        if (i <= 0) {
            sb.append("HTTP/1.1 200 OK\r\n");
        } else {
            sb.append("HTTP/1.1 206 Partial Content\r\n");
        }
        sb.append("Accept-Ranges: bytes\r\nContent-Type: ");
        sb.append(c19843112de.LIZIZ);
        sb.append("\r\n");
        if (i <= 0) {
            sb.append("Content-Length: ");
            sb.append(c19843112de.LIZJ);
            sb.append("\r\n");
        } else {
            sb.append("Content-Range: bytes ");
            sb.append(i);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(c19843112de.LIZJ - 1);
            sb.append("/");
            sb.append(c19843112de.LIZJ);
            sb.append("\r\nContent-Length: ");
            sb.append(c19843112de.LIZJ - i);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        String string = sb.toString();
        C13VE.LJ("TAG_PROXY_WRITE_TO_MP", string, null);
        return string;
    }

    public static String LJ(C20146713lW c20146713lW, int i) {
        boolean z;
        String strMessage;
        String strMessage2;
        int iLJIIJ;
        int i2 = c20146713lW.b;
        boolean z2 = true;
        if (i2 >= 200 && i2 < 300) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c20146713lW.LIZJ().toUpperCase());
        sb.append(' ');
        sb.append(c20146713lW.b);
        sb.append(' ');
        SsResponse<?> ssResponse = c20146713lW.d;
        if (ssResponse != null) {
            strMessage = ssResponse.raw().getReason();
        } else {
            strMessage = c20146713lW.e.message();
        }
        sb.append(strMessage);
        sb.append("\r\n");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c20146713lW.LIZJ().toUpperCase());
        sb2.append(" ");
        sb2.append(c20146713lW.b);
        sb2.append(" ");
        SsResponse<?> ssResponse2 = c20146713lW.d;
        if (ssResponse2 != null) {
            strMessage2 = ssResponse2.raw().getReason();
        } else {
            strMessage2 = c20146713lW.e.message();
        }
        sb2.append(strMessage2);
        C13VE.LJ("TAG_PROXY_headers", StringBuilderCache.release(sb2), null);
        List<C20146213lR> list = c20146713lW.c;
        LIZJ(list);
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C20146213lR c20146213lR = (C20146213lR) it.next();
            String str = c20146213lR.LIZ;
            String str2 = c20146213lR.LIZIZ;
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append("\r\n");
            if ("Content-Range".equalsIgnoreCase(str) || ("Accept-Ranges".equalsIgnoreCase(str) && "bytes".equalsIgnoreCase(str2))) {
                z2 = false;
            }
        }
        if (z2 && (iLJIIJ = LJIIJ(c20146713lW)) > 0) {
            sb.append("Content-Range: bytes ");
            sb.append(Math.max(i, 0));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(iLJIIJ - 1);
            sb.append("/");
            sb.append(iLJIIJ);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        String string = sb.toString();
        C13VE.LJ("TAG_PROXY_WRITE_TO_MP", string, null);
        return string;
    }

    public static void LIZ(C20146713lW c20146713lW, boolean z, boolean z2) throws IOException {
        boolean z3;
        boolean z4;
        final InterfaceC20059713Ua interfaceC20059713Ua;
        C19843112de c19843112deLIZIZ;
        String string = null;
        if (c20146713lW != null) {
            int i = c20146713lW.b;
            int i2 = 0;
            if (i >= 200 && i < 300) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("response code: ");
                sb.append(c20146713lW.b);
                C13VE.LIZJ("TAG_PROXY_Response", StringBuilderCache.release(sb), null);
                C20146813lX c20146813lX = c20146713lW.a;
                final JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("Range", c20146813lX.LIZ("Range"));
                    jSONObject.put("Vpwp-Type", c20146813lX.LIZ("Vpwp-Type"));
                    jSONObject.put("Vpwp-Mp-Range", c20146813lX.LIZ("Vpwp-Mp-Range"));
                    jSONObject.put("Content-Range", c20146713lW.LIZIZ("Content-Range", null));
                    jSONObject.put("Content-Type", c20146713lW.LIZIZ("Content-Type", null));
                    jSONObject.put("Content-Length", c20146713lW.LIZIZ("Content-Length", null));
                    jSONObject.put("url", c20146713lW.a.LIZ);
                    String strLIZ = c20146813lX.LIZ("Vpwp-Key");
                    jSONObject.put("Vpwp-Key", strLIZ);
                    if (LJIILJJIL(c20146813lX.LIZ("Vpwp-Flag"), 0) == 1) {
                        i2 = 1;
                    }
                    C19842712da c19842712da = Proxy.LIZJ;
                    if (c19842712da != null && (c19843112deLIZIZ = c19842712da.LIZIZ(i2, strLIZ)) != null) {
                        jSONObject.put("DB-Content-Type", c19843112deLIZIZ.LIZIZ);
                        jSONObject.put("DB-Content-Length", c19843112deLIZIZ.LIZJ);
                        jSONObject.put("DB-extra", c19843112deLIZIZ.LJ);
                    }
                } catch (Throwable unused) {
                }
                if (c20146713lW.b == 416 && (interfaceC20059713Ua = Proxy.LJFF) != null) {
                    LJIIIIZZ(new Runnable() { // from class: X.13Uc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC20059713Ua interfaceC20059713Ua2 = interfaceC20059713Ua;
                            JSONObject jSONObject2 = jSONObject;
                            C13UT c13ut = (C13UT) interfaceC20059713Ua2;
                            c13ut.getClass();
                            if (!PlayerSettingCenter.getDisableRedundantMonitor()) {
                                C20059413Tx.LIZIZ().isDebug();
                                C20059413Tx.LIZLLL.execute(new ARunnableS171S0200000_40(c13ut, jSONObject2, 4));
                            }
                        }
                    });
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("response code: ");
                sb2.append(c20146713lW.b);
                sb2.append(" Error extra: ");
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                throw new RequestException(StringBuilderCache.release(sb2), c20146713lW.b);
            }
            String strLIZIZ = c20146713lW.LIZIZ("Content-Type", null);
            if (strLIZIZ != null && (strLIZIZ.startsWith("video/") || "application/octet-stream".equals(strLIZIZ) || "binary/octet-stream".equals(strLIZIZ))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 || (strLIZIZ != null && strLIZIZ.startsWith("audio/"))) {
                int iLJIIJ = LJIIJ(c20146713lW);
                if (iLJIIJ > 0) {
                    if (z) {
                        if (!"http/1.0".equalsIgnoreCase(c20146713lW.LIZJ())) {
                            String strLIZIZ2 = c20146713lW.LIZIZ("Accept-Ranges", null);
                            if (c20146713lW.b != 206 && (strLIZIZ2 == null || !strLIZIZ2.contains("bytes"))) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Accept-Ranges: ");
                                sb3.append(strLIZIZ2);
                                sb3.append(", url: ");
                                sb3.append(c20146713lW.a.LIZ);
                                C13VE.LIZJ("TAG_PROXY_Response", StringBuilderCache.release(sb3), null);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Accept-Ranges: ");
                                sb4.append(strLIZIZ2);
                                sb4.append(", url: ");
                                sb4.append(c20146713lW.a.LIZ);
                                throw new RequestException(StringBuilderCache.release(sb4), 14);
                            }
                        } else {
                            throw new RequestException("http/1.0 do not support range request.", 13);
                        }
                    }
                    if (z2 && c20146713lW.LIZ() == null) {
                        C13VE.LIZJ("TAG_PROXY_Response", "response body null", null);
                        throw new RequestException("response body null", 10);
                    }
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Content-Length: ");
                sb5.append(iLJIIJ);
                C13VE.LIZJ("TAG_PROXY_Response", StringBuilderCache.release(sb5), null);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Content-Length: ");
                sb6.append(iLJIIJ);
                throw new RequestException(StringBuilderCache.release(sb6), 12);
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Content-Type: ");
            sb7.append(strLIZIZ);
            sb7.append(", url: ");
            sb7.append(c20146713lW.a.LIZ);
            C13VE.LIZJ("TAG_PROXY_Response", StringBuilderCache.release(sb7), null);
            if (strLIZIZ != null && strLIZIZ.startsWith("text/")) {
                InputStream inputStreamLIZ = c20146713lW.LIZ();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamLIZ));
                StringBuilder sb8 = new StringBuilder();
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append(line);
                                sb9.append("\n");
                                sb8.append(StringBuilderCache.release(sb9));
                            }
                        } catch (Throwable th) {
                            try {
                                inputStreamLIZ.close();
                                throw th;
                            } catch (IOException e) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                throw th;
                            }
                        }
                    } catch (IOException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    try {
                        break;
                    } catch (IOException e3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
                inputStreamLIZ.close();
                string = sb8.toString();
                int length = string.length();
                int length2 = LivePhotoEditExperiments.DEFAULT;
                if (length <= 500) {
                    length2 = string.length();
                }
                if (!TextUtils.isEmpty(string)) {
                    string = string.substring(0, length2 - 1);
                }
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("Content-Type: ");
            sb10.append(strLIZIZ);
            sb10.append(", extra:");
            sb10.append(string);
            sb10.append(", url: ");
            sb10.append(c20146713lW.a.LIZ);
            throw new RequestException(StringBuilderCache.release(sb10), 11);
        }
        C13VE.LIZJ("TAG_PROXY_Response", "response null", null);
        throw new RequestException("response null", 10);
    }

    public static C19843112de LJIIL(C20146713lW c20146713lW, final C19842712da c19842712da, String str, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        final C19843112de c19843112deLIZIZ = c19842712da.LIZIZ(i, str);
        if (c19843112deLIZIZ == null) {
            int iLJIIJ = LJIIJ(c20146713lW);
            String strLIZIZ = c20146713lW.LIZIZ("Content-Type", null);
            if (iLJIIJ > 0 && !TextUtils.isEmpty(strLIZIZ)) {
                C20146813lX c20146813lX = c20146713lW.a;
                String str2 = c20146813lX.LIZ;
                String strLJIILL = LJIILL(c20146813lX.LIZJ);
                String strLJIILL2 = LJIILL(c20146713lW.c);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("requestUrl", str2);
                    jSONObject.put("requestHeaders", strLJIILL);
                    jSONObject.put("responseHeaders", strLJIILL2);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Throwable unused) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                c19843112deLIZIZ = new C19843112de(str, strLIZIZ, iLJIIJ, i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                Map<String, C19843112de> map = c19842712da.LIZ.get(i);
                if (map != null) {
                    map.put(str, c19843112deLIZIZ);
                }
                c19842712da.LIZJ.execute(new Runnable() { // from class: X.12dd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (c19842712da.LIZLLL == null) {
                                C19842712da c19842712da2 = c19842712da;
                                c19842712da2.LIZLLL = c19842712da2.LIZIZ.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                            } else {
                                c19842712da.LIZLLL.clearBindings();
                            }
                            c19842712da.LIZLLL.bindString(1, c19843112deLIZIZ.LIZ);
                            c19842712da.LIZLLL.bindString(2, c19843112deLIZIZ.LIZIZ);
                            c19842712da.LIZLLL.bindLong(3, c19843112deLIZIZ.LIZJ);
                            c19842712da.LIZLLL.bindLong(4, c19843112deLIZIZ.LIZLLL);
                            c19842712da.LIZLLL.bindString(5, c19843112deLIZIZ.LJ);
                            c19842712da.LIZLLL.executeInsert();
                        } catch (Throwable unused2) {
                        }
                    }
                });
            }
        }
        return c19843112deLIZIZ;
    }
}
