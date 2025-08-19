package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;

/* renamed from: X.0AR9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR9 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('-');
        sb.append(UUID.randomUUID());
        return StringBuilderCache.release(sb);
    }
}
