package X;

import android.net.Network;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: X.0HMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443970HMi {
    public static void LIZ(Network network, String str, String str2, C0HMZ c0hmz) {
        InputStream inputStream;
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        if (str == null) {
            c0hmz.onFailure();
            return;
        }
        HttpsURLConnection httpsURLConnection2 = null;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        try {
            if (network != null) {
                httpsURLConnection = (HttpsURLConnection) network.openConnection(new URL(str));
            } else {
                httpsURLConnection = (HttpsURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
            }
            try {
                if (httpsURLConnection == null) {
                    c0hmz.onFailure();
                    return;
                }
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDefaultUseCaches(false);
                if (str2 != null) {
                    httpsURLConnection.setDoOutput(true);
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(str2.getBytes());
                        outputStream.flush();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = null;
                        httpsURLConnection2 = httpsURLConnection;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.ad.com.uaid.identity.ut.HttpUtils", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
                            c0hmz.onFailure();
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.ut.HttpUtils", "dopo", "java/io/IOException", ProfileManager.VERSION);
                                    throw new RuntimeException(e);
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ad.com.uaid.identity.ut.HttpUtils", "dopo", "java/io/IOException", ProfileManager.VERSION);
                                    throw new RuntimeException(e2);
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                                throw th2;
                            }
                            throw th2;
                        }
                    }
                } else {
                    outputStream = null;
                }
                httpsURLConnection.connect();
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpsURLConnection) == 200) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpsURLConnection);
                    byte[] bArr = new byte[2048];
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            sb.append(new String(bArr, 0, i, StandardCharsets.UTF_8));
                        }
                    }
                    c0hmz.onResponse(sb.toString());
                } else {
                    c0hmz.onFailure();
                }
                httpsURLConnection.disconnect();
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ad.com.uaid.identity.ut.HttpUtils", "dopo", "java/io/IOException", ProfileManager.VERSION);
                        throw new RuntimeException(e3);
                    }
                }
                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                httpsURLConnection2 = httpsURLConnection;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            outputStream = null;
        }
    }
}
