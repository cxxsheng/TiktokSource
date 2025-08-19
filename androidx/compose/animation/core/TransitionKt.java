package androidx.compose.animation.core;

import X.C0F5S;
import X.C0F5X;
import X.C385290Ewu;
import X.C386610Ez2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class TransitionKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.animation.core.Transition.a LIZIZ(androidx.compose.animation.core.Transition r5, X.C386560Eyx r6, java.lang.String r7, X.C0F5S r8, int r9) {
        /*
            r0 = -1714122528(0xffffffff99d490e0, float:-2.19788E-23)
            r8.LJIILJJIL(r0)
            r0 = r9 & 2
            if (r0 == 0) goto Lc
            java.lang.String r7 = "DeferredAnimation"
        Lc:
            r0 = 1157296644(0x44faf204, float:2007.563)
            r8.LJIILJJIL(r0)
            boolean r0 = r8.LJIIJJI(r5)
            java.lang.Object r4 = r8.LJII()
            if (r0 != 0) goto L25
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r4 != r0) goto L2d
        L25:
            androidx.compose.animation.core.Transition$a r4 = new androidx.compose.animation.core.Transition$a
            r4.<init>(r6, r7)
            r8.LJIILIIL(r4)
        L2d:
            r8.LJJIJIIJI()
            androidx.compose.animation.core.Transition$a r4 = (androidx.compose.animation.core.Transition.a) r4
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8
            r0 = 9
            r1.<init>(r5, r4, r0)
            X.C385290Ewu.LIZIZ(r4, r1, r8)
            boolean r0 = r5.LJ()
            if (r0 == 0) goto L7b
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r4.LIZIZ
            java.lang.Object r7 = r0.getValue()
            X.0Ez5 r7 = (X.C386640Ez5) r7
            if (r7 == 0) goto L7b
            androidx.compose.animation.core.Transition<S> r6 = androidx.compose.animation.core.Transition.this
            androidx.compose.animation.core.Transition<S>$d<T, V extends X.0EyT> r5 = r7.a
            kotlin.jvm.functions.Function1<? super S, ? extends T> r1 = r7.c
            X.0EzB r0 = r6.LIZJ()
            java.lang.Object r0 = r0.LIZ()
            java.lang.Object r3 = r1.invoke(r0)
            kotlin.jvm.functions.Function1<? super S, ? extends T> r1 = r7.c
            X.0EzB r0 = r6.LIZJ()
            java.lang.Object r0 = r0.LIZJ()
            java.lang.Object r2 = r1.invoke(r0)
            kotlin.jvm.functions.Function1<? super X.0EzB<S>, ? extends X.0EyJ<T>> r1 = r7.b
            X.0EzB r0 = r6.LIZJ()
            java.lang.Object r0 = r1.invoke(r0)
            X.0EyJ r0 = (X.InterfaceC386160EyJ) r0
            r5.LJIILL(r3, r2, r0)
        L7b:
            r8.LJJIJIIJI()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.LIZIZ(androidx.compose.animation.core.Transition, X.0Eyx, java.lang.String, X.0F5S, int):androidx.compose.animation.core.Transition$a");
    }

    public static final <T> Transition<T> LIZLLL(T t2, String str, C0F5S c0f5s, int i, int i2) {
        c0f5s.LJIILJJIL(2029166765);
        if ((i2 & 2) != 0) {
            str = null;
        }
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        Object obj = C0F5X.LIZIZ;
        if (objLJII == obj) {
            objLJII = new Transition(new C386610Ez2(t2), str);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        Transition<T> transition = (Transition) objLJII;
        transition.LIZ(t2, c0f5s, (i & 8) | 48 | (i & 14));
        c0f5s.LJIILJJIL(1951093734);
        boolean zLJIIJJI = c0f5s.LJIIJJI(transition);
        Object objLJII2 = c0f5s.LJII();
        if (zLJIIJJI || objLJII2 == obj) {
            objLJII2 = new ALambdaS892S0100000_8((Transition) transition, 7);
            c0f5s.LJIILIIL(objLJII2);
        }
        c0f5s.LJJIJIIJI();
        C385290Ewu.LIZIZ(transition, (Function1) objLJII2, c0f5s);
        c0f5s.LJJIJIIJI();
        return transition;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.animation.core.Transition LIZ(androidx.compose.animation.core.Transition r4, androidx.compose.animation.EnterExitState r5, androidx.compose.animation.EnterExitState r6, X.C0F5S r7, int r8) {
        /*
            r0 = -198307638(0xfffffffff42e10ca, float:-5.5163585E31)
            r7.LJIILJJIL(r0)
            r0 = 1157296644(0x44faf204, float:2007.563)
            r7.LJIILJJIL(r0)
            boolean r0 = r7.LJIIJJI(r4)
            java.lang.Object r2 = r7.LJII()
            if (r0 != 0) goto L1f
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r2 != r0) goto L43
        L1f:
            androidx.compose.animation.core.Transition r2 = new androidx.compose.animation.core.Transition
            X.0Ez2 r3 = new X.0Ez2
            r3.<init>(r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r4.LIZIZ
            r1.append(r0)
            java.lang.String r0 = " > "
            r1.append(r0)
            java.lang.String r0 = "EnterExitTransition"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r3, r0)
            r7.LJIILIIL(r2)
        L43:
            r7.LJJIJIIJI()
            androidx.compose.animation.core.Transition r2 = (androidx.compose.animation.core.Transition) r2
            r0 = 1951131101(0x744be5dd, float:6.4617825E31)
            r7.LJIILJJIL(r0)
            boolean r3 = r7.LJIIJJI(r4)
            boolean r0 = r7.LJIIJJI(r2)
            r3 = r3 | r0
            java.lang.Object r1 = r7.LJII()
            if (r3 != 0) goto L66
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L70
        L66:
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8
            r0 = 8
            r1.<init>(r4, r2, r0)
            r7.LJIILIIL(r1)
        L70:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r7.LJJIJIIJI()
            X.C385290Ewu.LIZIZ(r2, r1, r7)
            boolean r0 = r4.LJ()
            if (r0 == 0) goto L87
            long r0 = r4.LJIIJ
            r2.LJII(r0, r5, r6)
        L83:
            r7.LJJIJIIJI()
            return r2
        L87:
            int r0 = r8 >> 3
            r1 = r0 & 8
            int r0 = r8 >> 6
            r0 = r0 & 14
            r1 = r1 | r0
            r2.LJIIIIZZ(r6, r7, r1)
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r2.LJIIIZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.LIZ(androidx.compose.animation.core.Transition, androidx.compose.animation.EnterExitState, androidx.compose.animation.EnterExitState, X.0F5S, int):androidx.compose.animation.core.Transition");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.animation.core.Transition.d LIZJ(androidx.compose.animation.core.Transition r4, java.lang.Object r5, java.lang.Object r6, X.InterfaceC386160EyJ r7, X.C386560Eyx r8, X.C0F5S r9) {
        /*
            r0 = -304821198(0xffffffffedd4cc32, float:-8.23221E27)
            r9.LJIILJJIL(r0)
            r0 = 1157296644(0x44faf204, float:2007.563)
            r9.LJIILJJIL(r0)
            boolean r0 = r9.LJIIJJI(r4)
            java.lang.Object r3 = r9.LJII()
            if (r0 != 0) goto L1f
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r3 != r0) goto L34
        L1f:
            androidx.compose.animation.core.Transition$d r3 = new androidx.compose.animation.core.Transition$d
            kotlin.jvm.functions.Function1 r0 = r8.LIZ()
            java.lang.Object r0 = r0.invoke(r6)
            X.0EyT r0 = (X.AbstractC386260EyT) r0
            r0.LIZLLL()
            r3.<init>(r5, r0, r8)
            r9.LJIILIIL(r3)
        L34:
            r9.LJJIJIIJI()
            androidx.compose.animation.core.Transition$d r3 = (androidx.compose.animation.core.Transition.d) r3
            boolean r0 = r4.LJ()
            if (r0 == 0) goto L76
            r3.LJIILL(r5, r6, r7)
        L42:
            r0 = 1951134899(0x744bf4b3, float:6.463619E31)
            r9.LJIILJJIL(r0)
            boolean r2 = r9.LJIIJJI(r4)
            boolean r0 = r9.LJIIJJI(r3)
            r2 = r2 | r0
            java.lang.Object r1 = r9.LJII()
            if (r2 != 0) goto L60
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L6a
        L60:
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8
            r0 = 10
            r1.<init>(r4, r3, r0)
            r9.LJIILIIL(r1)
        L6a:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r9.LJJIJIIJI()
            X.C385290Ewu.LIZIZ(r3, r1, r9)
            r9.LJJIJIIJI()
            return r3
        L76:
            r3.LJIILLIIL(r6, r7)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.LIZJ(androidx.compose.animation.core.Transition, java.lang.Object, java.lang.Object, X.0EyJ, X.0Eyx, X.0F5S):androidx.compose.animation.core.Transition$d");
    }
}
