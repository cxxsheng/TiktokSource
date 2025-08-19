package X;

import com.bytedance.ies.powerpreload.outer.PreloadInitConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882180yyD {
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    @JvmStatic
    public static void LIZ(PreloadInitConfig preloadInitConfig) {
        C1152180fyn c1152180fyn = new C1152180fyn(new ALambdaS921S0100000_37(preloadInitConfig, 97));
        Object obj = c1152180fyn.LIZIZ;
        if (obj == null) {
            synchronized (c1152180fyn) {
                Object obj2 = c1152180fyn.LIZIZ;
                if (obj2 != null) {
                    c1152180fyn.LIZ = null;
                    obj = obj2;
                } else {
                    Function1<? super A, ? extends T> function1 = c1152180fyn.LIZ;
                    if (function1 == 0) {
                        Intrinsics.throwNpe();
                    }
                    ?? Invoke = function1.invoke(preloadInitConfig);
                    c1152180fyn.LIZIZ = Invoke;
                    c1152180fyn.LIZ = null;
                    obj = Invoke;
                }
            }
        }
        C1882170yyC c1882170yyC = (C1882170yyC) obj;
        C1882170yyC.LIZIZ = c1882170yyC;
        if (c1882170yyC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
        }
    }
}
