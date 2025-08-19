package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.0HRK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRK {
    public static String LIZ = "https://mon.zijieapi.com/monitor/collect/c/cloudcontrol/file";
    public static final Map<String, String> LIZIZ = new HashMap();
    public static final String LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cloudMessage");
        sb.append(UUID.randomUUID().toString());
        LIZJ = StringBuilderCache.release(sb);
    }

    public static void LIZIZ(DataOutputStream dataOutputStream, HashMap<String, String> map) throws IOException {
        if (CloudMessageManager.getInstance().LIZLLL != null && CloudMessageManager.getInstance().LIZLLL.size() != 0) {
            dataOutputStream.write("Content-Disposition: form-data; name=\"fileCommon\"; filetype=\"command_commonparams\"; filename=\"common_params.txt\"\r\nContent-Type: text/plain\r\n\r\n".getBytes());
            dataOutputStream.write(C01ZD.LIZIZ(CloudMessageManager.getInstance().LIZLLL).getBytes());
            dataOutputStream.write("\r\n".getBytes());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("--");
            sb.append(LIZJ);
            sb.append("\r\n");
            dataOutputStream.write(StringBuilderCache.release(sb).getBytes());
            dataOutputStream.flush();
        }
        if (map != null && map.size() != 0) {
            dataOutputStream.write("Content-Disposition: form-data; name=\"fileSpecific\"; filetype=\"command_specificparams\"; filename=\"specific_params.txt\"\r\nContent-Type: text/plain\r\n\r\n".getBytes());
            dataOutputStream.write(C01ZD.LIZIZ(map).getBytes());
            dataOutputStream.write("\r\n".getBytes());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("--");
            sb2.append(LIZJ);
            sb2.append("\r\n");
            dataOutputStream.write(StringBuilderCache.release(sb2).getBytes());
            dataOutputStream.flush();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.DataOutputStream, java.io.FilterOutputStream] */
    public static boolean LIZ(String str, File file, int i, String str2, String str3, String str4, long j, HashMap map) {
        ?? r0;
        HttpURLConnection httpURLConnection;
        ?? dataOutputStream;
        if (!TextUtils.isEmpty(str) && file.exists()) {
            HttpURLConnection httpURLConnection2 = null;
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                try {
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod("POST");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Charset", "UTF-8");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "connection", "keep-alive");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("multipart/form-data;boundary=");
                    sb.append(LIZJ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", StringBuilderCache.release(sb));
                    Map<String, String> map2 = LIZIZ;
                    if (map2 != null && !((HashMap) map2).isEmpty()) {
                        for (Map.Entry entry : ((HashMap) map2).entrySet()) {
                            String str5 = (String) entry.getKey();
                            String str6 = (String) entry.getValue();
                            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, str5, str6);
                            }
                        }
                    }
                    httpURLConnection.connect();
                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = 0;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("--");
                String str7 = LIZJ;
                stringBuffer.append(str7);
                stringBuffer.append("\r\n");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Content-Disposition: form-data; name=\"status\"\r\n\r\n");
                sb2.append(i);
                sb2.append("\r\n");
                sb2.append("--");
                sb2.append(str7);
                sb2.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Content-Disposition: form-data; name=\"cid\"\r\n\r\n");
                sb3.append(str3);
                sb3.append("\r\n");
                sb3.append("--");
                sb3.append(str7);
                sb3.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Content-Disposition: form-data; name=\"err_msg\"\r\n\r\n");
                sb4.append(str4);
                sb4.append("\r\n");
                sb4.append("--");
                sb4.append(str7);
                sb4.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Content-Disposition: form-data; name=\"operate_time\"\r\n\r\n");
                sb5.append(j);
                sb5.append("\r\n");
                sb5.append("--");
                sb5.append(str7);
                sb5.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Content-Disposition: form-data; name=\"aid\"\r\n\r\n");
                CloudMessageManager.getInstance();
                sb6.append("");
                sb6.append("\r\n");
                sb6.append("--");
                sb6.append(str7);
                sb6.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Content-Disposition: form-data; name=\"update_version_code\"\r\n\r\n");
                CloudMessageManager.getInstance();
                sb7.append("");
                sb7.append("\r\n");
                sb7.append("--");
                sb7.append(str7);
                sb7.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("Content-Disposition: form-data; name=\"uid\"\r\n\r\n");
                CloudMessageManager.getInstance();
                sb8.append(CloudMessageManager.LJIILLIIL);
                sb8.append("\r\n");
                sb8.append("--");
                sb8.append(str7);
                sb8.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb8));
                if (i == 2 || i == 3 || (i == 0 && map != null && !map.isEmpty())) {
                    dataOutputStream.write(stringBuffer.toString().getBytes());
                    LIZIZ(dataOutputStream, map);
                    stringBuffer.setLength(0);
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("Content-Disposition: form-data; name=\"file\"; filetype=\"");
                sb9.append(str2);
                sb9.append("\"; filename=\"");
                sb9.append(file.getName());
                sb9.append("\"");
                sb9.append("\r\n");
                stringBuffer.append(StringBuilderCache.release(sb9));
                stringBuffer.append("Content-Type: text/plain\r\n");
                stringBuffer.append("\r\n");
                dataOutputStream.write(stringBuffer.toString().getBytes());
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    dataOutputStream.write(bArr, 0, i2);
                }
                fileInputStream.close();
                dataOutputStream.write("\r\n".getBytes());
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("--");
                sb10.append(LIZJ);
                sb10.append("--");
                sb10.append("\r\n");
                dataOutputStream.write(StringBuilderCache.release(sb10).getBytes());
                dataOutputStream.flush();
                dataOutputStream.close();
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                    httpURLConnection.disconnect();
                    try {
                        dataOutputStream.close();
                        return true;
                    } catch (Throwable th3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        return true;
                    }
                }
                httpURLConnection.disconnect();
                try {
                    dataOutputStream.close();
                    return false;
                } catch (Throwable th4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                    return false;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection2 = dataOutputStream;
                r0 = httpURLConnection2;
                httpURLConnection2 = httpURLConnection;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    if (r0 != 0) {
                        try {
                            r0.close();
                            return false;
                        } catch (Throwable th6) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                            return false;
                        }
                    }
                    return false;
                } catch (Throwable th7) {
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    if (r0 != 0) {
                        try {
                            r0.close();
                            throw th7;
                        } catch (Throwable th8) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th8);
                            throw th7;
                        }
                    }
                    throw th7;
                }
            }
        }
        throw new IllegalArgumentException("url and file not be null ");
    }
}
