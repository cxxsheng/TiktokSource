package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.kite_device.network.RangersHttpException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* renamed from: X.0HQW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQW {
    public final Context LIZ;
    public final int LIZIZ;
    public final InterfaceC444220HNh LIZJ;
    public final C0HO3 LIZLLL;
    public final String LJFF;
    public final SharedPreferences LJI;
    public final C0I4Y LJIIIIZZ;
    public final InterfaceC438900H2v LJIIIZ;
    public final String LJIIJ;
    public final ReentrantReadWriteLock LJII = new ReentrantReadWriteLock();
    public volatile C464880I4t LJ = new C464880I4t();

    public final C464880I4t LIZ() {
        this.LJII.readLock().lock();
        try {
            return this.LJ;
        } finally {
            this.LJII.readLock().unlock();
        }
    }

    public C0HQW(C0HQX c0hqx) {
        String str;
        this.LIZ = c0hqx.LIZ;
        this.LIZIZ = c0hqx.LIZIZ;
        InterfaceC444220HNh interfaceC444220HNh = c0hqx.LIZLLL;
        this.LIZJ = interfaceC444220HNh == null ? new InterfaceC444220HNh() { // from class: X.0HO4
            @Override // X.InterfaceC444220HNh
            public final C0HO1 get(String str2, Map<String, String> map) {
                return LIZ("GET", str2, (HashMap) map, null);
            }

            @Override // X.InterfaceC444220HNh
            public final C0HO1 post(String str2, Map<String, String> map, byte[] bArr) {
                return LIZ("POST", str2, (HashMap) map, bArr);
            }

            public static C0HO1 LIZ(String str2, String str3, HashMap<String, String> map, byte[] bArr) throws IOException {
                BufferedReader bufferedReader;
                DataOutputStream dataOutputStream;
                BufferedReader bufferedReader2;
                BufferedReader bufferedReader3;
                if (C0HQY.LJ() && map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("http headers key:");
                            sb.append(entry.getKey());
                            sb.append(" value:");
                            sb.append(entry.getValue());
                            C0HQY.LIZ("[network] ", StringBuilderCache.release(sb));
                        }
                    }
                }
                DataOutputStream dataOutputStream2 = null;
                C0HO1 c0ho1 = null;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str3));
                    if (str2.equals("GET")) {
                        httpURLConnection.setDoOutput(false);
                    } else if (str2.equals("POST")) {
                        httpURLConnection.setDoOutput(true);
                    }
                    httpURLConnection.setRequestMethod(str2);
                    if (map != null && !map.isEmpty()) {
                        for (Map.Entry<String, String> entry2 : map.entrySet()) {
                            if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, entry2.getKey(), entry2.getValue());
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Encoding", "gzip");
                    if (bArr != null && bArr.length > 0) {
                        dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        try {
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            dataOutputStream.close();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = null;
                            dataOutputStream2 = dataOutputStream;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/lang/Throwable", ProfileManager.VERSION);
                                if (!(th instanceof RangersHttpException)) {
                                    C0HO1 c0ho1LIZIZ = C0HO1.LIZIZ(th);
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                                        }
                                    }
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                            return c0ho1LIZIZ;
                                        } catch (IOException e2) {
                                            e = e2;
                                            c0ho1 = c0ho1LIZIZ;
                                            CatcherTrace.reportThrowable(e, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                                            return c0ho1;
                                        }
                                    }
                                    return c0ho1LIZIZ;
                                }
                                throw th;
                            } catch (Throwable th2) {
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                                    }
                                }
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                        throw th2;
                                    } catch (IOException e4) {
                                        CatcherTrace.reportThrowable(e4, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        }
                    } else {
                        dataOutputStream = null;
                    }
                    int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                    if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                        if (httpURLConnection.getContentLength() < 10240) {
                            InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                            if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                                bufferedReader3 = new BufferedReader(new InputStreamReader(new GZIPInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream)));
                            } else {
                                bufferedReader3 = new BufferedReader(new InputStreamReader(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream));
                            }
                            BufferedReader bufferedReader4 = bufferedReader3;
                            StringBuilder sb2 = new StringBuilder(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.available());
                            while (true) {
                                String line = bufferedReader4.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                                sb2.append("\n");
                            }
                            JSONObject jSONObject = new JSONObject(sb2.toString());
                            jSONObject.put("httpCode", CameraPositionSearchWaitTime.DEFAULT);
                            jSONObject.put("Set-Cookie", httpURLConnection.getHeaderField("Set-Cookie"));
                            bufferedReader2 = bufferedReader4;
                            c0ho1 = new C0HO1(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C01XD.LIZIZ(httpURLConnection.getHeaderFields()));
                        } else {
                            C0HQY.LIZIZ("[network] ", "http error~~~~");
                            bufferedReader2 = null;
                        }
                    } else {
                        bufferedReader2 = null;
                        c0ho1 = new C0HO1(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, str3, httpURLConnection.getResponseMessage(), C01XD.LIZIZ(httpURLConnection.getHeaderFields()));
                    }
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                            return c0ho1;
                        } catch (IOException e6) {
                            e = e6;
                            CatcherTrace.reportThrowable(e, "c.b.kite_device.n.DefaultNetworkImpl", "http", "java/io/IOException", ProfileManager.VERSION);
                            return c0ho1;
                        }
                    }
                    return c0ho1;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            }
        } : interfaceC444220HNh;
        this.LIZLLL = new C0HO3();
        this.LJFF = TextUtils.isEmpty(null) ? "https://log.snssdk.com" : null;
        this.LJI = KevaSpAopHook.getSharedPreferences(c0hqx.LIZ, "kite_device_sdk", 0);
        this.LJIIIIZZ = c0hqx.LJ;
        InterfaceC438900H2v interfaceC438900H2v = c0hqx.LJFF;
        this.LJIIIZ = interfaceC438900H2v == null ? new InterfaceC438900H2v() { // from class: X.0H2t
            @Override // X.InterfaceC438900H2v
            public final String LIZJ(TelephonyManager telephonyManager) {
                if (!HeliosOptimize.shouldSkip(102021, telephonyManager)) {
                    Object[] objArr = new Object[0];
                    if (!HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                        extraInfo.setHashTokenValue(-664023409);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            return (String) resultPreInvoke.getReturnValue();
                        }
                    }
                }
                return telephonyManager.getSimOperator();
            }
        } : interfaceC438900H2v;
        if (TextUtils.isEmpty(c0hqx.LJI)) {
            str = "C10000001070";
        } else {
            str = c0hqx.LJI;
        }
        this.LJIIJ = str;
    }
}
