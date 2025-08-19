package X;

import X.C0EV9;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import io.github.alexzhirkevich.compottie.LottieAnimatableImpl;
import io.github.alexzhirkevich.compottie.LottieCancellationBehavior;
import io.github.alexzhirkevich.compottie.LottieComposition;
import kotlin.jvm.internal.PropertyReference0Impl;

/* renamed from: X.0EwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385030EwU {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C372440EcB LIZ(LottieComposition lottieComposition, C0EV8 c0ev8, boolean z, int i, boolean z2, C0F5S c0f5s, int i2, int i3) {
        boolean z3;
        float fLIZIZ;
        boolean z4;
        int iIntValue = i;
        boolean z5 = z2;
        boolean z6 = z;
        C0EV8 c0ev82 = c0ev8;
        c0f5s.LJIILJJIL(1992228823);
        LottieCancellationBehavior lottieCancellationBehavior = null;
        if ((i3 & 2) != 0) {
            c0ev82 = null;
        }
        if ((i3 & 16) != 0) {
            z6 = true;
        }
        if ((i3 & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i3 & 512) != 0) {
            if (lottieComposition != null) {
                fLIZIZ = lottieComposition.LIZLLL.LIZIZ();
            } else {
                fLIZIZ = 1.0f;
            }
        } else {
            fLIZIZ = 0.0f;
        }
        if ((i3 & 1024) != 0) {
            if (lottieComposition != null) {
                iIntValue = ((Number) lottieComposition.LIZJ.getValue()).intValue();
            } else {
                iIntValue = 1;
            }
        }
        if ((i3 & 2048) != 0) {
            lottieCancellationBehavior = LottieCancellationBehavior.Immediately;
        }
        if ((i3 & 8192) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            z5 = false;
        }
        int i4 = i2 << 18;
        final LottieAnimatableImpl lottieAnimatableImplLIZ = C385170Ewi.LIZ(lottieComposition, z6, z3, false, null, fLIZIZ, iIntValue, lottieCancellationBehavior, false, c0f5s, (i4 & 3670016) | (i4 & 29360128) | (i4 & 234881024), 0);
        int i5 = i2 << 9;
        C372440EcB c372440EcBLIZIZ = LIZIZ(lottieComposition, new PropertyReference0Impl(lottieAnimatableImplLIZ) { // from class: io.github.alexzhirkevich.compottie.LottiePainterKt$rememberLottiePainter$4
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C0EV9) this.receiver).getValue();
            }
        }, c0ev82, null, null, false, z4, false, false, z5, c0f5s, (i5 & 29360128) | (i5 & 3670016) | ((i2 << 12) & 1879048192), (i2 >> 18) & 14, 256);
        c0f5s.LJJIJIIJI();
        return c372440EcBLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C372440EcB LIZIZ(io.github.alexzhirkevich.compottie.LottieComposition r29, kotlin.jvm.functions.Function0 r30, X.C0EV8 r31, X.C0EVB r32, X.InterfaceC369580EUf r33, boolean r34, boolean r35, boolean r36, boolean r37, boolean r38, X.C0F5S r39, int r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C385030EwU.LIZIZ(io.github.alexzhirkevich.compottie.LottieComposition, kotlin.jvm.functions.Function0, X.0EV8, X.0EVB, X.0EUf, boolean, boolean, boolean, boolean, boolean, X.0F5S, int, int, int):X.0EcB");
    }
}
