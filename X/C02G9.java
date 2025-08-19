package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* renamed from: X.02G9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G9 {
    public static String LIZ(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    try {
                        sb.append(String.format("&%s=%s", entry.getKey(), URLEncoder.encode(entry.getValue(), "UTF-8")));
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.com.vid155", "urwviid", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            return sb.toString();
        }
        return str;
    }
}
