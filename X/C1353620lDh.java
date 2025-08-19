package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;

/* renamed from: X.0lDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353620lDh {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("m_");
        sb.append(UUID.randomUUID());
        return StringBuilderCache.release(sb);
    }
}
