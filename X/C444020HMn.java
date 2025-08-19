package X;

import android.net.Network;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* renamed from: X.0HMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444020HMn {
    public final String LIZ(Network network, String str, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnection;
        URL url;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            url = new URL(str);
            httpURLConnection = (HttpURLConnection) network.openConnection(url);
        } catch (Throwable th) {
            th = th;
            httpURLConnection = null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MobileDataSDK 强切# 原生http接口链接创建成功 ");
            sb.append(httpURLConnection);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MobileDataSDK 强切# URL=");
            sb2.append(url);
            StringBuilderCache.release(sb2);
            if ("GET".equals("GET")) {
                httpURLConnection.setDoOutput(false);
            } else if ("GET".equals("POST")) {
                httpURLConnection.setDoOutput(true);
            }
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            HashMap map2 = (HashMap) map;
            if (!map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, (String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Encoding", "gzip");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream)));
                } else {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream));
                }
                bufferedReader2 = bufferedReader;
                StringBuilder sb3 = new StringBuilder(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.available());
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        sb3.append(line);
                        sb3.append("\n");
                    } else {
                        String string = sb3.toString();
                        httpURLConnection.disconnect();
                        try {
                            bufferedReader2.close();
                            return string;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.im.DefaultWifiToCellularNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } else {
                httpURLConnection.disconnect();
                return "";
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.b.sd.mobiledata.ne.im.DefaultWifiToCellularNetworkImpl", "http", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("MobileDataSDK ");
                sb4.append(th.getMessage());
                StringBuilderCache.release(sb4);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        return "";
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sd.mobiledata.ne.im.DefaultWifiToCellularNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                        return "";
                    }
                }
                return "";
            } catch (Throwable th3) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        throw th3;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.sd.mobiledata.ne.im.DefaultWifiToCellularNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                        throw th3;
                    }
                }
                throw th3;
            }
        }
    }
}
