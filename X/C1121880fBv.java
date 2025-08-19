package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121880fBv {
    public static final String LIZ(String compileFilePath) {
        Intrinsics.checkNotNullParameter(compileFilePath, "compileFilePath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(compileFilePath);
        sb.append("_source");
        return StringBuilderCache.release(sb);
    }
}
