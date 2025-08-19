package X;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.jvm.internal.ALambdaS129S0400000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;

/* renamed from: X.0Ey2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385990Ey2 {
    public static final InfiniteTransition LIZJ(int i, C0F5S c0f5s, String str) {
        c0f5s.LJIILJJIL(1013651573);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            objLJII = new InfiniteTransition();
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        InfiniteTransition infiniteTransition = (InfiniteTransition) objLJII;
        infiniteTransition.LIZ(c0f5s, 8);
        c0f5s.LJJIJIIJI();
        return infiniteTransition;
    }

    public static final C385980Ey1 LIZ(InfiniteTransition infiniteTransition, float f, C386080EyB c386080EyB, String str, C0F5S c0f5s, int i, int i2) {
        String str2 = str;
        c0f5s.LJIILJJIL(-644770905);
        if ((i2 & 8) != 0) {
            str2 = "FloatAnimation";
        }
        C385980Ey1 c385980Ey1LIZIZ = LIZIZ(infiniteTransition, Float.valueOf(0.0f), Float.valueOf(f), VectorConvertersKt.LIZ, c386080EyB, str2, c0f5s, 0);
        c0f5s.LJJIJIIJI();
        return c385980Ey1LIZIZ;
    }

    public static final C385980Ey1 LIZIZ(InfiniteTransition infiniteTransition, Object obj, Object obj2, C386560Eyx c386560Eyx, C386080EyB c386080EyB, String str, C0F5S c0f5s, int i) {
        c0f5s.LJIILJJIL(-1062847727);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            objLJII = new C385980Ey1(infiniteTransition, obj, obj2, c386560Eyx, c386080EyB);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        C385980Ey1 c385980Ey1 = (C385980Ey1) objLJII;
        c0f5s.LJJIIZ(new ALambdaS129S0400000_8(obj, c385980Ey1, (C385980Ey1<Object, Object>) obj2, c386080EyB, (C386080EyB<Object>) 0));
        C385290Ewu.LIZIZ(c385980Ey1, new ALambdaS481S0200000_8(infiniteTransition, (InfiniteTransition) c385980Ey1, (C385980Ey1<Object, Object>) 6), c0f5s);
        c0f5s.LJJIJIIJI();
        return c385980Ey1;
    }
}
