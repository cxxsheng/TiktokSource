package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.optimizer.live.sdk.base.IHttpExecutor;
import com.ss.optimizer.live.sdk.base.LiveSDKConfig;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/* renamed from: X.0H1J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H1J {
    public final String LIZ;
    public final IHttpExecutor LIZIZ;
    public final List<Pair<String, String>> LIZJ;

    public C0H1J(LiveSDKConfig liveSDKConfig) {
        this.LIZ = liveSDKConfig.apiHost;
        this.LIZIZ = liveSDKConfig.httpExecutor;
        this.LIZJ = liveSDKConfig.commonParams;
    }

    public static String LIZ(String str, List<Pair<String, String>> list) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf(63) < 0) {
            if (list.size() > 0) {
                sb.append("?");
            }
        } else {
            sb.append("&");
        }
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append("&");
            }
            Pair<String, String> pair = list.get(i);
            sb.append((String) pair.first);
            sb.append('=');
            try {
                sb.append(URLEncoder.encode((String) pair.second, "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.ba.HttpApi", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new IllegalArgumentException(e);
            }
        }
        return sb.toString();
    }
}
