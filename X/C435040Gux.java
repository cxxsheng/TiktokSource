package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* renamed from: X.0Gux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435040Gux {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(UUID.randomUUID().toString());
        return StringBuilderCache.release(sb);
    }
}
