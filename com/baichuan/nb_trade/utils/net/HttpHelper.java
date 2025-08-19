package com.baichuan.nb_trade.utils.net;

import O.O;
import X.C1268000izb;
import X.C1278940jHF;
import X.C21690519nw;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class HttpHelper {

    public static class HttpHelperException extends Exception {
        public int statusCode;

        public HttpHelperException(Throwable th) {
            super(th);
        }
    }

    public static String LIZJ(String str) throws Exception {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("");
            sb.append("");
            return C1268000izb.LIZ(LIZ(StringBuilderCache.release(sb), "GET", new HashMap(16)));
        } catch (Exception e) {
            if (e instanceof HttpHelperException) {
                throw e;
            }
            throw new HttpHelperException(e);
        }
    }

    public static InputStream LIZ(String str, String str2, Map<String, String> map) throws Throwable {
        try {
            HttpURLConnection httpURLConnectionLIZIZ = LIZIZ(str, str2, map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("method: ");
            sb.append(httpURLConnectionLIZIZ.getRequestMethod());
            StringBuilderCache.release(sb);
            int i = C1278940jHF.LIZ;
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionLIZIZ);
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionLIZIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("http request exception, response code: ");
            sb2.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
            throw new RuntimeException(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            HttpHelperException httpHelperException = new HttpHelperException(e);
            httpHelperException.statusCode = -999;
            throw httpHelperException;
        }
    }

    public static HttpURLConnection LIZIZ(String str, String str2, Map<String, String> map) throws Throwable {
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                if ("POST".equals(str2)) {
                    httpURLConnection.setRequestMethod(str2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("appkey", C21690519nw.LIZ);
                    HashMap map2 = (HashMap) map;
                    jSONObject.put("adzoneid", map2.get("adzoneid"));
                    jSONObject.put("taokeAppkey", map2.get("taokeAppkey"));
                    jSONObject.put("deviceModel", Build.MODEL);
                    jSONObject.put("os", O.C("android", Build.VERSION.RELEASE));
                    jSONObject.put("pcv", "1.0");
                    jSONObject.put("sdkVersion", "1.0.0");
                    jSONObject.put("mcid", "");
                    jSONObject.put("unid", map2.get("unionId"));
                    jSONObject.put("url", map2.get("url"));
                    byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Content-Type", "application/json; charset=utf-8");
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.connect();
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    dataOutputStream = new DataOutputStream(outputStream);
                    try {
                        dataOutputStream.write(bytes);
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        outputStream.close();
                        dataOutputStream2 = dataOutputStream;
                    } catch (Exception e) {
                        e = e;
                        throw new RuntimeException(e);
                    } catch (Throwable th) {
                        th = th;
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                                throw th;
                            } catch (IOException unused) {
                                int i = C1278940jHF.LIZ;
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
                if (dataOutputStream2 != null) {
                    try {
                        dataOutputStream2.close();
                        return httpURLConnection;
                    } catch (IOException unused2) {
                        int i2 = C1278940jHF.LIZ;
                    }
                }
                return httpURLConnection;
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
