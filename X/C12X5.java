package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.12X5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12X5 {
    public static String LIZIZ() {
        C1501210p3k c1501210p3k = C1501220p3l.LIZ;
        String strOptString = C1488510ojG.LIZ;
        if (c1501210p3k.LIZ != null) {
            strOptString = c1501210p3k.LIZ.optString("poi_api_host", strOptString);
        }
        if (TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(strOptString);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(Map map, byte[] bArr) {
        InterfaceC444410HOa interfaceC444410HOa;
        URL url;
        C1488440oj9 c1488440oj9 = C1488480ojD.LIZ;
        String string = null;
        if (c1488440oj9 != null) {
            interfaceC444410HOa = c1488440oj9.LIZLLL;
        } else {
            interfaceC444410HOa = null;
        }
        if (interfaceC444410HOa != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ());
            sb.append("/api/stats/query_event");
            return interfaceC444410HOa.LIZ(StringBuilderCache.release(sb), map, bArr);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZIZ());
        sb2.append("/api/stats/query_event");
        try {
            url = new URL(StringBuilderCache.release(sb2));
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.p.n.PoiNetworkUtil", "po", "java/net/MalformedURLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            url = null;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
            httpURLConnection.setRequestMethod("POST");
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, (String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.connect();
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
            dataOutputStream.close();
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read();
                    if (i != -1) {
                        byteArrayOutputStream.write(i);
                    } else {
                        string = byteArrayOutputStream.toString();
                        return string;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.p.n.PoiNetworkUtil", "po", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return string;
    }
}
