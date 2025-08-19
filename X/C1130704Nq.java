package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1130704Nq {
    @JvmStatic
    public static final String LIZ(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(roomId);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
