package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C634702Sw {
    public static final String LIZ(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/", false, 2, (Object) null)) {
            return suffix;
        }
        return LIZIZ(str, suffix);
    }

    public static final String LIZIZ(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (str.length() == 0) {
            return suffix;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "://", 0, false, 6, (Object) null);
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 >= 0) {
            if (iLastIndexOf$default + 2 == iLastIndexOf$default2 && iLastIndexOf$default >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('/');
                sb.append(suffix);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            String strSubstring = str.substring(0, iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            sb2.append('/');
            sb2.append(suffix);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append('/');
        sb3.append(suffix);
        return StringBuilderCache.release(sb3);
    }
}
