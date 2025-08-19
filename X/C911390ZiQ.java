package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ZiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911390ZiQ {
    public static final boolean LIZ = C911510Zic.LIZ.getValue().getLogEnable();
    public static final String LIZIZ = "LAI-";

    public static void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ && str != null) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LIZIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ && str != null) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LIZJ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LIZLLL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }
}
