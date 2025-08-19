package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19647211n9 {
    public static String LIZ(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uniqueKey);
        sb.append('_');
        sb.append(roomId);
        return StringBuilderCache.release(sb);
    }
}
