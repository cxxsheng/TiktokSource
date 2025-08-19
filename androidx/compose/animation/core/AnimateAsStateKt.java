package androidx.compose.animation.core;

import X.AbstractC386260EyT;
import X.AnonymousClass0974;
import X.C0EV9;
import X.C0EX3;
import X.C0EYM;
import X.C0F47;
import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C370530EXw;
import X.C371070EZy;
import X.C385290Ewu;
import X.C385960Exz;
import X.C386030Ey6;
import X.C386310EyY;
import X.C386400Eyh;
import X.C386410Eyi;
import X.C386550Eyw;
import X.C386750EzG;
import X.C387000Ezf;
import X.C387380F0r;
import X.C388910F6o;
import X.InterfaceC386000Ey3;
import X.InterfaceC386270EyU;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes54.dex */
public final class AnimateAsStateKt {
    public static final C386310EyY<Float> LIZ = C386030Ey6.LIZIZ(0.0f, 0.0f, null, 7);

    static {
        C370530EXw c370530EXw = C386550Eyw.LIZ;
        C386030Ey6.LIZIZ(0.0f, 0.0f, new C386750EzG(0.1f), 3);
        int i = C387000Ezf.LIZLLL;
        C386030Ey6.LIZIZ(0.0f, 0.0f, new C387000Ezf(C386410Eyi.LIZ(0.5f, 0.5f)), 3);
        int i2 = C0EYM.LJ;
        C386030Ey6.LIZIZ(0.0f, 0.0f, new C0EYM(C0EX3.LIZ(0.5f, 0.5f)), 3);
        C386030Ey6.LIZIZ(0.0f, 0.0f, C386550Eyw.LIZ, 3);
        C386030Ey6.LIZIZ(0.0f, 0.0f, 1, 3);
        C386030Ey6.LIZIZ(0.0f, 0.0f, new C387380F0r(C371070EZy.LIZ(1, 1)), 3);
        C386030Ey6.LIZIZ(0.0f, 0.0f, new C0F47(C386400Eyh.LIZ(1, 1)), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0EV9 LIZ(float r12, X.InterfaceC386160EyJ r13, java.lang.String r14, X.C0F5S r15, int r16, int r17) {
        /*
            r9 = r14
            r7 = r13
            r0 = 668842840(0x27ddbb58, float:6.154294E-15)
            r11 = r15
            r11.LJIILJJIL(r0)
            r0 = r17 & 2
            if (r0 == 0) goto Lf
            X.0EyY<java.lang.Float> r7 = androidx.compose.animation.core.AnimateAsStateKt.LIZ
        Lf:
            r0 = r17 & 4
            r3 = 0
            if (r0 == 0) goto L7c
            r4 = 1008981770(0x3c23d70a, float:0.01)
        L17:
            r0 = r17 & 8
            if (r0 == 0) goto L1d
            java.lang.String r9 = "FloatAnimation"
        L1d:
            r10 = 0
            r0 = 841393662(0x3226a5fe, float:9.700214E-9)
            r11.LJIILJJIL(r0)
            X.0EyY<java.lang.Float> r0 = androidx.compose.animation.core.AnimateAsStateKt.LIZ
            r2 = 3
            if (r7 != r0) goto L56
            java.lang.Float r1 = java.lang.Float.valueOf(r4)
            r0 = 1157296644(0x44faf204, float:2007.563)
            r11.LJIILJJIL(r0)
            boolean r0 = r11.LJIIJJI(r1)
            java.lang.Object r7 = r11.LJII()
            if (r0 != 0) goto L46
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r7 != r0) goto L51
        L46:
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            X.0EyY r7 = X.C386030Ey6.LIZIZ(r3, r3, r0, r2)
            r11.LJIILIIL(r7)
        L51:
            r11.LJJIJIIJI()
            X.0Ey3 r7 = (X.InterfaceC386000Ey3) r7
        L56:
            r11.LJJIJIIJI()
            java.lang.Float r5 = java.lang.Float.valueOf(r12)
            X.0Eyx r6 = androidx.compose.animation.core.VectorConvertersKt.LIZ
            java.lang.Float r8 = java.lang.Float.valueOf(r4)
            r12 = r16 & 14
            int r1 = r16 << 3
            r0 = r1 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r0
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r1
            r12 = r12 | r0
            r0 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r0
            r12 = r12 | r1
            r13 = 0
            X.0EV9 r0 = LIZIZ(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11.LJJIJIIJI()
            return r0
        L7c:
            r4 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt.LIZ(float, X.0EyJ, java.lang.String, X.0F5S, int, int):X.0EV9");
    }

    public static final <T, V extends AbstractC386260EyT> C0EV9<T> LIZIZ(T t2, InterfaceC386270EyU<T, V> interfaceC386270EyU, InterfaceC386000Ey3<T> interfaceC386000Ey3, T t3, String str, Function1<? super T, Unit> function1, C0F5S c0f5s, int i, int i2) {
        Function1<? super T, Unit> function12 = function1;
        c0f5s.LJIILJJIL(-1994373980);
        if ((i2 & 4) != 0) {
            c0f5s.LJIILJJIL(-492369756);
            Object objLJII = c0f5s.LJII();
            C0F5S.LIZ.getClass();
            if (objLJII == C0F5X.LIZIZ) {
                objLJII = C386030Ey6.LIZIZ(0.0f, 0.0f, null, 7);
                c0f5s.LJIILIIL(objLJII);
            }
            c0f5s.LJJIJIIJI();
            interfaceC386000Ey3 = (InterfaceC386000Ey3) objLJII;
        }
        if ((i2 & 8) != 0) {
            t3 = null;
        }
        if ((i2 & 32) != 0) {
            function12 = null;
        }
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII2 = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        C0F5Y c0f5y = C0F5X.LIZIZ;
        if (objLJII2 == c0f5y) {
            C388910F6o.LJIILIIL();
            objLJII2 = C388910F6o.LJ(null, C385960Exz.LIZ);
            c0f5s.LJIILIIL(objLJII2);
        }
        c0f5s.LJJIJIIJI();
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII2;
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII3 = c0f5s.LJII();
        if (objLJII3 == c0f5y) {
            objLJII3 = new Animatable(t2, interfaceC386270EyU, t3);
            c0f5s.LJIILIIL(objLJII3);
        }
        c0f5s.LJJIJIIJI();
        Animatable animatable = (Animatable) objLJII3;
        AnonymousClass0974 anonymousClass0974LJIIJJI = C388910F6o.LJIIJJI(function12, c0f5s);
        if (t3 != null && (interfaceC386000Ey3 instanceof C386310EyY)) {
            C386310EyY c386310EyY = (C386310EyY) interfaceC386000Ey3;
            if (!Intrinsics.areEqual(c386310EyY.LIZJ, t3)) {
                interfaceC386000Ey3 = new C386310EyY<>(t3, c386310EyY.LIZ, c386310EyY.LIZIZ);
            }
        }
        AnonymousClass0974 anonymousClass0974LJIIJJI2 = C388910F6o.LJIIJJI(interfaceC386000Ey3, c0f5s);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII4 = c0f5s.LJII();
        if (objLJII4 == c0f5y) {
            objLJII4 = ChannelKt.Channel$default(-1, null, null, 6, null);
            c0f5s.LJIILIIL(objLJII4);
        }
        c0f5s.LJJIJIIJI();
        Channel channel = (Channel) objLJII4;
        c0f5s.LJJIIZ(new ALambdaS533S0200000_8(channel, (Channel<int>) t2, 0));
        C385290Ewu.LIZLLL(channel, new AnimateAsStateKt$animateValueAsState$3(channel, animatable, anonymousClass0974LJIIJJI2, anonymousClass0974LJIIJJI, null), c0f5s);
        C0EV9<T> c0ev9 = (C0EV9) anonymousClass0974.getValue();
        if (c0ev9 == null) {
            c0ev9 = animatable.LIZJ;
        }
        c0f5s.LJJIJIIJI();
        return c0ev9;
    }
}
