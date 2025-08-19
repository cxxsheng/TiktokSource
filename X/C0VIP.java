package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* renamed from: X.0VIP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VIP {
    public static volatile String LIZ;
    public static volatile String LIZIZ;

    public static void LIZ(String str) {
        LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
        LIZIZ = StringBuilderCache.release(sb);
    }
}
