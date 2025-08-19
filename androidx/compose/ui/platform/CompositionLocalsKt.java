package androidx.compose.ui.platform;

import X.C0F5S;
import X.C0FCB;
import X.C0FH7;
import X.C0FK8;
import X.C1IOV;
import X.C385940Exx;
import X.C393570FOm;
import X.InterfaceC376370EiW;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS77S0301000_8;

/* loaded from: classes54.dex */
public final class CompositionLocalsKt {
    public static final C385940Exx LIZ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(37));
    public static final C385940Exx LIZIZ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(38));
    public static final C385940Exx LIZJ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(39));
    public static final C385940Exx LIZLLL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(40));
    public static final C385940Exx LJ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(41));
    public static final C385940Exx LJFF = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(42));
    public static final C385940Exx LJI = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(44));
    public static final C385940Exx LJII = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(43));
    public static final C385940Exx LJIIIIZZ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(45));
    public static final C385940Exx LJIIIZ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(46));
    public static final C385940Exx LJIIJ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(47));
    public static final C385940Exx LJIIJJI = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(50));
    public static final C385940Exx LJIIL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(49));
    public static final C385940Exx LJIILIIL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(51));
    public static final C385940Exx LJIILJJIL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(52));
    public static final C385940Exx LJIILL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(53));
    public static final C385940Exx LJIILLIIL = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(54));
    public static final C385940Exx LJIIZILJ = new C385940Exx(AFLambdaS304S0000000_8.get$arr$(48));

    public static final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompositionLocal ");
        sb.append(str);
        sb.append(" not present");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final void LIZ(C0FK8 c0fk8, C0FH7 c0fh7, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(874662829);
        if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0fk8)) {
                i5 = 4;
            } else {
                i5 = 2;
            }
            i2 = i5 | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0fh7)) {
                i4 = 32;
            } else {
                i4 = 16;
            }
            i2 |= i4;
        }
        if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function2)) {
                i3 = 256;
            } else {
                i3 = 128;
            }
            i2 |= i3;
        }
        if ((i2 & 731) == 146 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C385940Exx c385940Exx = LJI;
            C0FCB fontLoader = c0fk8.getFontLoader();
            c385940Exx.getClass();
            C385940Exx c385940Exx2 = LJII;
            InterfaceC376370EiW fontFamilyResolver = c0fk8.getFontFamilyResolver();
            c385940Exx2.getClass();
            CompositionLocalKt.LIZIZ(new C393570FOm[]{LIZ.LIZIZ(c0fk8.getAccessibilityManager()), LIZIZ.LIZIZ(c0fk8.getAutofill()), LIZJ.LIZIZ(c0fk8.getAutofillTree()), LIZLLL.LIZIZ(c0fk8.getClipboardManager()), LJ.LIZIZ(c0fk8.getDensity()), LJFF.LIZIZ(c0fk8.getFocusOwner()), new C393570FOm(c385940Exx, fontLoader, false), new C393570FOm(c385940Exx2, fontFamilyResolver, false), LJIIIIZZ.LIZIZ(c0fk8.getHapticFeedBack()), LJIIIZ.LIZIZ(c0fk8.getInputModeManager()), LJIIJ.LIZIZ(c0fk8.getLayoutDirection()), LJIIJJI.LIZIZ(c0fk8.getTextInputService()), LJIIL.LIZIZ(c0fk8.getSoftwareKeyboardController()), LJIILIIL.LIZIZ(c0fk8.getTextToolbar()), LJIILJJIL.LIZIZ(c0fh7), LJIILL.LIZIZ(c0fk8.getViewConfiguration()), LJIILLIIL.LIZIZ(c0fk8.getWindowInfo()), LJIIZILJ.LIZIZ(c0fk8.getPointerIconService())}, function2, composerImplLJIJJLI, ((i2 >> 3) & 112) | 8);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS77S0301000_8(c0fk8, (C0FK8) c0fh7, (C0FH7) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, 3);
        }
    }
}
