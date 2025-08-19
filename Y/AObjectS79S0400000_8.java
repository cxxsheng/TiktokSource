package Y;

import X.AnonymousClass0974;
import X.C0F5S;
import X.C0FTM;
import X.C389600F9f;
import X.InterfaceC387730F2a;
import Y.AObjectS79S0400000_8;
import androidx.compose.material.SurfaceKt;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS79S0400000_8 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$0(Y.AObjectS79S0400000_8 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.0F5S r6 = (X.C0F5S) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r0 = r7.intValue()
            r1 = r0 & 3
            r0 = 2
            if (r1 != r0) goto L19
            boolean r0 = r6.LJIIZILJ()
            if (r0 == 0) goto L19
            r6.LJIJ()
        L16:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L19:
            java.lang.Object r0 = r5.l0
            X.0F9A r0 = (X.C0F9A) r0
            X.0F9f r2 = r0.b
            java.lang.Object r3 = r5.l1
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            java.lang.Object r4 = r5.l2
            X.0974 r4 = (X.AnonymousClass0974) r4
            r0 = 1239853648(0x49e6aa50, float:1889610.0)
            r6.LJIILJJIL(r0)
            java.lang.Object r0 = r5.l3
            X.0FTL r0 = (X.C0FTL) r0
            boolean r0 = r6.LIZLLL(r0)
            java.lang.Object r1 = r5.l3
            X.0FTL r1 = (X.C0FTL) r1
            java.lang.Object r5 = r6.LJII()
            if (r0 != 0) goto L48
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r5 != r0) goto L52
        L48:
            Y.AObjectS299S0100000_8 r5 = new Y.AObjectS299S0100000_8
            r0 = 20
            r5.<init>(r1, r0)
            r6.LJIILIIL(r5)
        L52:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6.LJJIJIIJI()
            r7 = 0
            X.C388620F5l.LIZ(r2, r3, r4, r5, r6, r7)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS79S0400000_8.invoke$0(Y.AObjectS79S0400000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$2(AObjectS79S0400000_8 aObjectS79S0400000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            final Function1 function1 = (Function1) aObjectS79S0400000_8.l0;
            final C389600F9f c389600F9f = (C389600F9f) aObjectS79S0400000_8.l1;
            final Function0 function0 = (Function0) aObjectS79S0400000_8.l2;
            final AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS79S0400000_8.l3;
            KlayModuleKt.LIZ(null, null, null, null, C0FTM.LIZIZ(c0f5s, 243596258, new Function3<InterfaceC387730F2a, C0F5S, Integer, Unit>() { // from class: X.0F5D
                @Override // kotlin.jvm.functions.Function3
                public final Unit invoke(InterfaceC387730F2a Klay, C0F5S c0f5s2, Integer num) {
                    C0F5S c0f5s3 = c0f5s2;
                    int iIntValue = num.intValue();
                    Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
                    if ((iIntValue & 17) == 16 && c0f5s3.LJIIZILJ()) {
                        c0f5s3.LJIJ();
                    } else {
                        float f = 12;
                        float f2 = 0;
                        SurfaceKt.LIZ(null, C388840F6h.LIZIZ(f, f, f2, f2), 0L, 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s3, -661145570, new AObjectS79S0400000_8(function1, c389600F9f, function0, anonymousClass0974, 1)), c0f5s3, 1572864, 61);
                    }
                    return Unit.INSTANCE;
                }
            }), c0f5s, 24576, 15);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$3(Y.AObjectS79S0400000_8 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS79S0400000_8.invoke$3(Y.AObjectS79S0400000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0473  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS79S0400000_8 r67, java.lang.Object r68, java.lang.Object r69) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS79S0400000_8.invoke$1(Y.AObjectS79S0400000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public AObjectS79S0400000_8(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
