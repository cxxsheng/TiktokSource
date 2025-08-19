package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744290T1k {
    public static String LIZ(String rootDir) {
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1893500zGT.LIZ(rootDir));
        sb.append("text_sticker_");
        sb.append(System.currentTimeMillis());
        sb.append(".png");
        return StringBuilderCache.release(sb);
    }
}
