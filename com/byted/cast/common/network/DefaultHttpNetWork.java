package com.byted.cast.common.network;

import com.GlobalProxyLancet;
import com.byted.cast.common.api.IHttpNetWork;
import com.byted.cast.common.api.Response;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class DefaultHttpNetWork implements IHttpNetWork {
    public int timeOut = 10000;

    public void setTimeOut(int i) {
        this.timeOut = i;
    }

    private String is2String(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
            } else {
                return sb.toString().trim();
            }
        }
    }

    @Override // com.byted.cast.common.api.IHttpNetWork
    public Response doGet(String str, Map<String, String> map) throws JSONException, IOException {
        String strIs2String;
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        httpURLConnection.setRequestMethod("GET");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
            }
        }
        httpURLConnection.setConnectTimeout(this.timeOut);
        httpURLConnection.setReadTimeout(this.timeOut);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.connect();
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
        String responseMessage = httpURLConnection.getResponseMessage();
        if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
            strIs2String = is2String(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
        } else {
            strIs2String = null;
        }
        return new Response(null, strIs2String, iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, responseMessage);
    }

    @Override // com.byted.cast.common.api.IHttpNetWork
    public Response doPost(String str, String str2, Map<String, String> map) throws JSONException, IOException {
        String strIs2String;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        httpURLConnection.setRequestMethod("POST");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, entry.getKey(), entry.getValue());
            }
        }
        httpURLConnection.setConnectTimeout(this.timeOut);
        httpURLConnection.setReadTimeout(this.timeOut);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.getOutputStream().write(str2.getBytes("UTF-8"));
        httpURLConnection.connect();
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
        String responseMessage = httpURLConnection.getResponseMessage();
        try {
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 400) {
                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
            } else {
                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection);
            }
            strIs2String = is2String(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream);
        } catch (Exception e) {
            e.printStackTrace();
            strIs2String = null;
        }
        return new Response(null, strIs2String, iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, responseMessage);
    }
}
