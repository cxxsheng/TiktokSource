package cn.com.chinatelecom.account.a;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes3.dex */
public class a {
    public static final String a = "a";

    public static String a(Context context, String str, String str2) throws IOException {
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
        String string = "";
        BufferedReader bufferedReader = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "accept", "*/*");
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setUseCaches(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "Accept-Charset", "UTF-8");
                if (TextUtils.isEmpty(str2)) {
                    httpURLConnection.connect();
                } else {
                    DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream()));
                    dataOutputStream.write(str2.getBytes("UTF-8"));
                    dataOutputStream.flush();
                    dataOutputStream.close();
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                    try {
                        StringBuilder sb = new StringBuilder();
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream));
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                                sb.append("\n");
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                        return string;
                                    }
                                    return string;
                                } catch (Throwable th2) {
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Exception e) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            throw th2;
                                        }
                                    }
                                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                        throw th2;
                                    }
                                    throw th2;
                                }
                            }
                        }
                        string = sb.toString();
                        bufferedReader = bufferedReader2;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                    return string;
                }
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        }
        return string;
    }
}
