package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0GjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427920GjT {
    public static final String LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (StringsKt__StringsJVMKt.endsWith$default(path, separator, false, 2, null)) {
            String path2 = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            return path2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getPath());
        sb.append(separator);
        return StringBuilderCache.release(sb);
    }
}
