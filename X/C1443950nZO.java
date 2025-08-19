package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443950nZO {
    @JvmStatic
    public static void LIZ(C1443960nZP dot, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(dot, "dot");
    }

    @JvmStatic
    public static void LIZIZ(C1443960nZP dot, String functionStr) {
        Intrinsics.checkNotNullParameter(dot, "dot");
        Intrinsics.checkNotNullParameter(functionStr, "functionStr");
        if (C1443930nZM.LIZ.contains(dot.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("进入");
            sb.append(functionStr);
            sb.append("方法");
            C1484260ocP.LIZLLL("bingyue_dot_log", StringBuilderCache.release(sb), false);
        }
    }
}
