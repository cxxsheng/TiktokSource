package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C604902Hk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length() != 0 && !StringsKt__StringsJVMKt.endsWith$default(path, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(path);
            sb.append('/');
            return StringBuilderCache.release(sb);
        }
        return path;
    }

    public static String LIZIZ(String path) {
        int i;
        Intrinsics.checkNotNullParameter(path, "path");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1 && (i = iLastIndexOf$default + 1) < path.length()) {
            String strSubstring = path.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }
}
