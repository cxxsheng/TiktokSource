package X;

import O.O;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.CookiePolicy;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* renamed from: X.12cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19838612cv implements InterfaceC19838212cr {
    public static final /* synthetic */ int LIZJ = 0;
    public ExecutorService LIZ;
    public final C1280510jJm LIZIZ;

    static {
        new Object() { // from class: X.12cz
        };
    }

    public C19838612cv() {
        try {
            if (Setting.LIZLLL().LIZJ("sdk_enable_setting_with_cookie", false)) {
                this.LIZIZ = new C1280510jJm(CookiePolicy.ACCEPT_ALL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.ht.def9", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final byte[] LJ(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int i = inputStream.read(bArr, 0, 2048);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public final HttpURLConnection LIZJ(C19838112cq c19838112cq) throws JSONException, IOException {
        List list;
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(c19838112cq.LIZIZ));
        httpURLConnection.setConnectTimeout(c19838112cq.LJ);
        httpURLConnection.setReadTimeout(c19838112cq.LJ);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        Map<String, String> map = c19838112cq.LIZ;
        if (map != null) {
            for (String str : map.keySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, str, c19838112cq.LIZ.get(str));
            }
        }
        try {
            C1280510jJm c1280510jJm = this.LIZIZ;
            if (c1280510jJm != null) {
                Map<String, List<String>> map2 = c1280510jJm.get(new URI(c19838112cq.LIZIZ), new HashMap());
                StringBuilder sb = new StringBuilder();
                if (map2 != null && (list = (List) ((HashMap) map2).get("Cookie")) != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                    }
                }
                String string = sb.toString();
                if (!string.isEmpty()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpURLConnection, "Cookie", string);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.ht.def9", "opcon12", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!"POST".equals(c19838112cq.LIZJ) && !"PUT".equals(c19838112cq.LIZJ) && !"PATCH".equals(c19838112cq.LIZJ)) {
            if (!TextUtils.isEmpty(c19838112cq.LIZJ)) {
                httpURLConnection.setRequestMethod(c19838112cq.LIZJ);
            } else {
                httpURLConnection.setRequestMethod("GET");
                return httpURLConnection;
            }
        } else {
            httpURLConnection.setRequestMethod(c19838112cq.LIZJ);
            if (c19838112cq.LIZLLL != null) {
                httpURLConnection.setDoOutput(true);
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.write(c19838112cq.LIZLLL.getBytes());
                dataOutputStream.close();
                return httpURLConnection;
            }
        }
        return httpURLConnection;
    }

    @Override // X.InterfaceC19838212cr
    public final void LIZ(final C19838112cq c19838112cq, final C19837912co c19837912co) {
        Runnable runnable = new Runnable() { // from class: X.12cu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19838012cp c19838012cp = new C19838012cp();
                HttpURLConnection httpURLConnectionLIZJ = null;
                try {
                    try {
                        httpURLConnectionLIZJ = this.c.LIZJ(c19838112cq);
                        Map<String, List<String>> headerFields = httpURLConnectionLIZJ.getHeaderFields();
                        C1280510jJm c1280510jJm = this.c.LIZIZ;
                        if (c1280510jJm != null) {
                            c1280510jJm.put(new URI(c19838112cq.LIZIZ), headerFields);
                        }
                        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionLIZJ);
                        InterfaceC19838412ct interfaceC19838412ct = c19837912co;
                        if (interfaceC19838412ct != null) {
                            ((C19837912co) interfaceC19838412ct).LIZIZ = headerFields;
                        }
                        c19838012cp.LIZ = String.valueOf(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                        if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 200 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode <= 299) {
                            c19838012cp.LIZIZ = this.c.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionLIZJ));
                        } else {
                            c19838012cp.LIZLLL = this.c.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnectionLIZJ), c19837912co);
                        }
                        InterfaceC19838412ct interfaceC19838412ct2 = c19837912co;
                        if (interfaceC19838412ct2 != null) {
                            ((C19837912co) interfaceC19838412ct2).LIZ(c19838012cp);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.ht.DefaultHttpAdapter$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C21704019q7.LIZIZ(O.C("DefaultHttpAdapter sendRequest", Log.getStackTraceString(e)));
                        c19838012cp.LIZ = GeckoXAdapter.INVALID_BUCKET_ID;
                        c19838012cp.LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
                        c19838012cp.LIZLLL = e.getMessage();
                        InterfaceC19838412ct interfaceC19838412ct3 = c19837912co;
                        if (interfaceC19838412ct3 != null) {
                            ((C19837912co) interfaceC19838412ct3).LIZ(c19838012cp);
                        }
                        boolean z = e instanceof IOException;
                        if (httpURLConnectionLIZJ == null) {
                            return;
                        }
                    }
                    httpURLConnectionLIZJ.disconnect();
                } catch (Throwable th) {
                    if (httpURLConnectionLIZJ != null) {
                        httpURLConnectionLIZJ.disconnect();
                    }
                    throw th;
                }
            }
        };
        if (this.LIZ == null) {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3);
        }
        this.LIZ.execute(runnable);
    }

    public final String LIZLLL(InputStream inputStream, InterfaceC19838412ct interfaceC19838412ct) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        char[] cArr = new char[2048];
        while (true) {
            int i = bufferedReader.read(cArr);
            if (i != -1) {
                sb.append(cArr, 0, i);
                if (interfaceC19838412ct != null) {
                    sb.length();
                }
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    @Override // X.InterfaceC19838212cr
    public final void LIZIZ(C19838112cq c19838112cq, C19837912co c19837912co, boolean z) {
        LIZ(c19838112cq, c19837912co);
    }
}
