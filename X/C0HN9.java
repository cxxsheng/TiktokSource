package X;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HN9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HN9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Handler e;
    public final /* synthetic */ C0HNA f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
        ?? outputStream = this.a;
        HashMap map = this.b;
        String str = this.c;
        int i = this.d;
        final C1295430jhq c1295430jhq = null;
        try {
            if (!TextUtils.isEmpty(outputStream)) {
                try {
                    httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(outputStream));
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        double d = i;
                        int iRound = (int) Math.round(0.6d * d);
                        int iRound2 = (int) Math.round(d * 0.4d);
                        httpURLConnection.setConnectTimeout(iRound);
                        httpURLConnection.setReadTimeout(iRound2);
                        httpURLConnection.setDoOutput(true);
                        for (Map.Entry entry : map.entrySet()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, (String) entry.getKey(), (String) entry.getValue());
                        }
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(str.getBytes());
                            outputStream.flush();
                            outputStream.close();
                            outputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) >= 400) {
                                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection);
                            } else {
                                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                            }
                            C1295430jhq c1295430jhq2 = new C1295430jhq(C0HN8.LIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream), outputStream);
                            httpURLConnection.disconnect();
                            c1295430jhq = c1295430jhq2;
                        } catch (SocketTimeoutException e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.ut.net4", "po", "java/net/SocketTimeoutException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            C1295430jhq c1295430jhq3 = new C1295430jhq(null, -1);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (outputStream != 0) {
                                try {
                                    outputStream.close();
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.ad.sma15.ut.net4", "po", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                            c1295430jhq = c1295430jhq3;
                            this.e.post(new Runnable() { // from class: X.1GPt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    C0HNA c0hna = this.b.f;
                                    C1295430jhq c1295430jhq4 = c1295430jhq;
                                    C2336121GPv c2336121GPv = (C2336121GPv) c0hna;
                                    c2336121GPv.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis() - c2336121GPv.LIZ;
                                    try {
                                        new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
                                    } catch (JSONException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.ad.sma15.SmartPhoneManager$2", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                    }
                                    ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
                                    c2336121GPv.LIZJ.LJFF(c2336121GPv.LIZIZ, c1295430jhq4);
                                }
                            });
                        } catch (IOException e3) {
                            e = e3;
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.ut.net4", "po", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (outputStream != 0) {
                                try {
                                    outputStream.close();
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.a.ad.sma15.ut.net4", "po", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                }
                            }
                            this.e.post(new Runnable() { // from class: X.1GPt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    C0HNA c0hna = this.b.f;
                                    C1295430jhq c1295430jhq4 = c1295430jhq;
                                    C2336121GPv c2336121GPv = (C2336121GPv) c0hna;
                                    c2336121GPv.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis() - c2336121GPv.LIZ;
                                    try {
                                        new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
                                    } catch (JSONException e32) {
                                        CatcherTrace.reportThrowable(e32, "c.s.a.ad.sma15.SmartPhoneManager$2", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e32);
                                    }
                                    ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
                                    c2336121GPv.LIZJ.LJFF(c2336121GPv.LIZIZ, c1295430jhq4);
                                }
                            });
                        }
                    } catch (SocketTimeoutException e5) {
                        e = e5;
                        outputStream = 0;
                    } catch (IOException e6) {
                        e = e6;
                        outputStream = 0;
                    } catch (Throwable th) {
                        th = th;
                        outputStream = 0;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (outputStream != 0) {
                            try {
                                outputStream.close();
                                throw th;
                            } catch (Exception e7) {
                                CatcherTrace.reportThrowable(e7, "c.s.a.ad.sma15.ut.net4", "po", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e8) {
                    e = e8;
                    httpURLConnection = null;
                    outputStream = 0;
                } catch (IOException e9) {
                    e = e9;
                    httpURLConnection = null;
                    outputStream = 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.e.post(new Runnable() { // from class: X.1GPt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C0HNA c0hna = this.b.f;
                    C1295430jhq c1295430jhq4 = c1295430jhq;
                    C2336121GPv c2336121GPv = (C2336121GPv) c0hna;
                    c2336121GPv.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis() - c2336121GPv.LIZ;
                    try {
                        new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
                    } catch (JSONException e32) {
                        CatcherTrace.reportThrowable(e32, "c.s.a.ad.sma15.SmartPhoneManager$2", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e32);
                    }
                    ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
                    c2336121GPv.LIZJ.LJFF(c2336121GPv.LIZIZ, c1295430jhq4);
                }
            });
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public C0HN9(String str, HashMap map, String str2, int i, TransmitHandler transmitHandler, C2336121GPv c2336121GPv) {
        this.a = str;
        this.b = map;
        this.c = str2;
        this.d = i;
        this.e = transmitHandler;
        this.f = c2336121GPv;
    }
}
