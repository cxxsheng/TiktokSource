package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657870PkU {
    public static String LIZ(String key, String exportDiar) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(exportDiar, "exportDiar");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(exportDiar);
        sb.append(key);
        sb.append(".mp4");
        return StringBuilderCache.release(sb);
    }
}
