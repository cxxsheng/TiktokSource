package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import java.io.DataOutputStream;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0HRM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRM {
    static {
        new ArrayList();
    }

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("-cloudMsg.zip");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str.substring(0, iLastIndexOf));
        sb2.append("-cloudMsg.zip");
        return StringBuilderCache.release(sb2);
    }

    public static void LIZIZ(C0HRO c0hro) throws Throwable {
        int i;
        C0HRP c0hrp = c0hro.LJIIIIZZ;
        if (c0hrp != null && c0hrp.LIZIZ().size() != 0 && !c0hro.LIZIZ) {
            if (!c0hro.LJIIIZ && System.currentTimeMillis() - c0hro.LIZ < 0) {
                return;
            }
            CloudMessageManager.getInstance().getClass();
            Context context = CloudMessageManager.LJI;
            if (context == null) {
                return;
            }
            try {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                    return;
                }
                if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                    return;
                }
                if (!c0hro.LJIIJ) {
                    c0hro.LJIILJJIL = c0hro.LJIIIIZZ.LIZIZ();
                } else if (c0hro.LJIIIIZZ.LIZIZ().size() != 1 && !c0hro.LJIIJJI) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : c0hro.LJIIIIZZ.LIZIZ()) {
                        File file = new File(str);
                        File file2 = new File(file.getParent(), LIZ(file.getName()));
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                        C0HRZ.LIZIZ(file2.getAbsolutePath(), str);
                        arrayList.add(file2.getAbsolutePath());
                    }
                    c0hro.LJIILJJIL = arrayList;
                } else {
                    File file3 = new File(c0hro.LJIIIIZZ.LIZIZ().get(0));
                    File file4 = new File(file3.getParent(), LIZ(file3.getName()));
                    if (file4.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                    }
                    C0HRZ.LIZIZ(file4.getAbsolutePath(), (String[]) c0hro.LJIIIIZZ.LIZIZ().toArray(new String[c0hro.LJIIIIZZ.LIZIZ().size()]));
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(file4.getAbsolutePath());
                    c0hro.LJIILJJIL = arrayList2;
                }
                String str2 = C0HRK.LIZ;
                boolean z = false;
                for (int i2 = 0; i2 < c0hro.LJIILJJIL.size(); i2++) {
                    File file5 = new File(c0hro.LJIILJJIL.get(i2));
                    if (file5.exists()) {
                        if (i2 < c0hro.LJIILJJIL.size() - 1) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        if (c0hro.LJIILIIL) {
                            i = c0hro.LIZLLL;
                        }
                        boolean zLIZ = C0HRK.LIZ(C0HRK.LIZ, file5, i, c0hro.LJII, c0hro.LIZJ, c0hro.LJ, c0hro.LJFF, c0hro.LJI);
                        if (zLIZ && c0hro.LJIIJ) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                        }
                        if (i2 == 0) {
                            z = zLIZ;
                        } else if (z && zLIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
                if (c0hro.LJIIL && z) {
                    Iterator<String> it = c0hro.LJIIIIZZ.LIZIZ().iterator();
                    while (it.hasNext()) {
                        File file6 = new File(it.next());
                        if (file6.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file6);
                        }
                    }
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.DataOutputStream, java.io.FilterOutputStream] */
    public static void LIZJ(C0HRN c0hrn) {
        ?? r0;
        ?? dataOutputStream;
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uploadInfo=");
            sb.append(c0hrn);
            Logger.d("cloudmessage", StringBuilderCache.release(sb));
        }
        if (TextUtils.isEmpty(c0hrn.LIZJ)) {
            return;
        }
        String str = C0HRK.LIZ;
        int i = c0hrn.LIZLLL;
        String str2 = c0hrn.LIZJ;
        String str3 = c0hrn.LJ;
        long j = c0hrn.LJFF;
        HashMap<String, String> map = c0hrn.LJI;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                try {
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setConnectTimeout(30000);
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setRequestMethod("POST");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Charset", "UTF-8");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "connection", "keep-alive");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("multipart/form-data;boundary=");
                    sb2.append(C0HRK.LIZJ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Content-Type", StringBuilderCache.release(sb2));
                    Map<String, String> map2 = C0HRK.LIZIZ;
                    if (map2 != null && !((HashMap) map2).isEmpty()) {
                        for (Map.Entry entry : ((HashMap) map2).entrySet()) {
                            String str4 = (String) entry.getKey();
                            String str5 = (String) entry.getValue();
                            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, str4, str5);
                            }
                        }
                    }
                    httpURLConnection2.connect();
                    dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("--");
                    String str6 = C0HRK.LIZJ;
                    stringBuffer.append(str6);
                    stringBuffer.append("\r\n");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Content-Disposition: form-data; name=\"status\"\r\n\r\n");
                    sb3.append(i);
                    sb3.append("\r\n");
                    sb3.append("--");
                    sb3.append(str6);
                    sb3.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Content-Disposition: form-data; name=\"cid\"\r\n\r\n");
                    sb4.append(str2);
                    sb4.append("\r\n");
                    sb4.append("--");
                    sb4.append(str6);
                    sb4.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Content-Disposition: form-data; name=\"err_msg\"\r\n\r\n");
                    sb5.append(str3);
                    sb5.append("\r\n");
                    sb5.append("--");
                    sb5.append(str6);
                    sb5.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Content-Disposition: form-data; name=\"aid\"\r\n\r\n");
                    CloudMessageManager.getInstance();
                    sb6.append("");
                    sb6.append("\r\n");
                    sb6.append("--");
                    sb6.append(str6);
                    sb6.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Content-Disposition: form-data; name=\"update_version_code\"\r\n\r\n");
                    CloudMessageManager.getInstance();
                    sb7.append("");
                    sb7.append("\r\n");
                    sb7.append("--");
                    sb7.append(str6);
                    sb7.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("Content-Disposition: form-data; name=\"operate_time\"\r\n\r\n");
                    sb8.append(j);
                    sb8.append("\r\n");
                    sb8.append("--");
                    sb8.append(str6);
                    sb8.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb8));
                    if (i == 2 || i == 3 || (i == 0 && map != null && !map.isEmpty())) {
                        dataOutputStream.write(stringBuffer.toString().getBytes());
                        C0HRK.LIZIZ(dataOutputStream, map);
                        stringBuffer.setLength(0);
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("Content-Disposition: form-data; name=\"uid\"\r\n\r\n");
                    CloudMessageManager.getInstance();
                    sb9.append(CloudMessageManager.LJIILLIIL);
                    sb9.append("\r\n");
                    sb9.append("--");
                    sb9.append(str6);
                    sb9.append("\r\n");
                    stringBuffer.append(StringBuilderCache.release(sb9));
                    dataOutputStream.write(stringBuffer.toString().getBytes());
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection2) == 200) {
                        httpURLConnection2.disconnect();
                        try {
                            dataOutputStream.close();
                            return;
                        } catch (Throwable th2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            return;
                        }
                    }
                    httpURLConnection2.disconnect();
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = dataOutputStream;
                    r0 = httpURLConnection;
                    httpURLConnection = httpURLConnection2;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (r0 != 0) {
                            r0.close();
                        }
                    } catch (Throwable th4) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (r0 != 0) {
                            try {
                                r0.close();
                                throw th4;
                            } catch (Throwable th5) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                                throw th4;
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
            }
        } catch (Throwable th7) {
            th = th7;
            r0 = 0;
        }
    }
}
