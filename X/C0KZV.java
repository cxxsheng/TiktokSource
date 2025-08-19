package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0KZV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZV {
    @JvmStatic
    public static final void LIZ(String str) {
        String lowerCase = str.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "rifle", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Rifle-");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        String lowerCase = str.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "rifle", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Rifle-");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }
}
