package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732650v52 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String callerId, String suffix) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(callerId);
        sb.append('-');
        sb.append(suffix);
        return StringBuilderCache.release(sb);
    }
}
