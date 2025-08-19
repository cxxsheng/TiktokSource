package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.livelite.network.NameValuePair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0HOM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HOM {
    public final C0HOL LIZ(C0HOL c0hol) {
        String strEncode;
        String str = c0hol.LIZ;
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder(str);
            if (sb.toString().indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("webcast_language", Locale.CHINA.getLanguage());
            linkedHashMap.put("webcast_locale", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.toString());
            StringBuilder sb2 = StringBuilderCache.get();
            String str2 = "";
            sb2.append("");
            sb2.append(C280950At0.LIZ().appId());
            linkedHashMap.put("webcast_app_id", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(C280950At0.LIZ().appName());
            linkedHashMap.put("app_name", StringBuilderCache.release(sb3));
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            StringBuilder sb4 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                try {
                    String strEncode2 = URLEncoder.encode((String) pair.first, "UTF-8");
                    String str3 = (String) pair.second;
                    if (str3 == null) {
                        strEncode = "";
                    } else {
                        try {
                            strEncode = URLEncoder.encode(str3, "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv12.n.ico6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                            throw new IllegalArgumentException(e);
                        }
                    }
                    if (sb4.length() > 0) {
                        sb4.append("&");
                    }
                    sb4.append(strEncode2);
                    sb4.append("=");
                    sb4.append(strEncode);
                } catch (UnsupportedEncodingException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.liv12.n.ico6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    throw new IllegalArgumentException(e2);
                }
            }
            sb.append(sb4.toString());
            c0hol.LIZ = sb.toString();
            C0HOO authAbility = C280950At0.LIZ().getAuthAbility();
            String accessToken = authAbility.getAccessToken();
            if (accessToken != null) {
                List<NameValuePair> list = c0hol.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Bearer ");
                sb5.append(accessToken);
                list.add(new NameValuePair("Authorization", StringBuilderCache.release(sb5)));
                c0hol.LIZIZ.add(new NameValuePair("bd-ticket-guard-target", accessToken));
            }
            String openId = authAbility.getOpenId();
            if (openId != null) {
                c0hol.LIZIZ.add(new NameValuePair("OpenId", openId));
            }
            String strHostUserIdentifier = C280950At0.LIZ().hostUserIdentifier();
            if (!StringUtils.isEmpty(strHostUserIdentifier)) {
                c0hol.LIZIZ.add(new NameValuePair("odin-tt", strHostUserIdentifier));
            }
            if (C280950At0.LIZ().isLocalTestChannel()) {
                c0hol.LIZIZ.add(new NameValuePair("x-app-id", "4207"));
                String deviceId = DeviceRegisterManager.getDeviceId();
                if (!TextUtils.isEmpty(deviceId)) {
                    c0hol.LIZIZ.add(new NameValuePair("x-device-id", deviceId));
                }
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                    str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"debug.ttlive.ppe.env"});
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.liv12.n.sys21", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!TextUtils.isEmpty(str2) && str2 != null && str2.length() > 0) {
                    c0hol.LIZIZ.add(new NameValuePair("X-Tt-Env", str2));
                    c0hol.LIZIZ.add(new NameValuePair("X-Use-Ppe", ProfileManager.VERSION));
                }
            }
        }
        return c0hol;
    }
}
