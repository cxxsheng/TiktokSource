package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712640uYl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "se:", false, 2, null);
    }

    public static boolean LIZJ(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "[爱心]", false, 2, (Object) null);
    }

    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        return StringsKt__StringsJVMKt.replace$default(str, "se:", "", false, 4, (Object) null);
    }

    public static String LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt__StringsJVMKt.startsWith$default(key, "se:", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("se:");
            sb.append(key);
            return StringBuilderCache.release(sb);
        }
        return key;
    }
}
