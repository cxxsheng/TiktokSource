package X;

import android.util.Pair;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Headers;
import okhttp3.OkHttpClient;

/* renamed from: X.13lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20147013lZ {
    public static OkHttpClient LIZ;
    public static final Map<Long, C20118113gu> LIZIZ = new ConcurrentHashMap();
    public static final Map<Long, Pair<String, List<InetAddress>>> LIZJ = new ConcurrentHashMap();

    public static String LIZ(Headers headers) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < headers.size(); i++) {
            if ("Server-Timing".equals(headers.name(i))) {
                sb.append(headers.value(i));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0) {
            return sb.toString().substring(0, sb.length() - 1);
        }
        return "";
    }
}
