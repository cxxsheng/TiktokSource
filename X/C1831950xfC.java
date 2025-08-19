package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.aweme.classroom.homework.view.AlwaysWrapEditText;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0xfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831950xfC {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final InterfaceC1832020xfJ LJFF;
    public final View LJI;
    public final LottieAnimationView LJII;
    public final View LJIIIIZZ;
    public final View LJIIIZ;
    public final View LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final int LJIJJLI;
    public final int LJIL;
    public final int LJJ;
    public final GradientDrawable LJJI;
    public final HashSet<InterfaceC1831990xfG> LJJIFFI;
    public final C1831940xfB LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public final Lazy LJJIJ;
    public boolean LJJIJIIJI;

    public final C1832000xfH LIZ() {
        return (C1832000xfH) this.LJJIIJ.getValue();
    }

    public final C1832000xfH LIZIZ() {
        return (C1832000xfH) this.LJJIJ.getValue();
    }

    public final boolean LIZLLL() {
        if (!LIZIZ().a) {
            if (LIZIZ().isStarted() || !Intrinsics.areEqual(LIZIZ().getAnimatedValue(), Float.valueOf(0.0f))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJFF() {
        LIZ().pause();
        LIZIZ().pause();
        this.LJJII.LIZ = true;
        LJ((C1832000xfH) this.LJJIII.getValue(), Intrinsics.areEqual(((ValueAnimator) this.LJJIII.getValue()).getAnimatedValue(), Float.valueOf(1.0f)));
    }

    public static boolean LIZJ(Animator animator) {
        if (!(animator instanceof C1832000xfH)) {
            animator = null;
        }
        C1832000xfH c1832000xfH = (C1832000xfH) animator;
        if (c1832000xfH != null && c1832000xfH.a) {
            return true;
        }
        return false;
    }

    public static void LJ(C1832000xfH c1832000xfH, boolean z) {
        if (c1832000xfH.isRunning()) {
            if (!c1832000xfH.a) {
                c1832000xfH.reverse();
                Object objClone = c1832000xfH.getListeners().clone();
                if (!(objClone instanceof ArrayList)) {
                    objClone = null;
                }
                ArrayList arrayList = (ArrayList) objClone;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationStart(c1832000xfH);
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            c1832000xfH.reverse();
        }
    }

    public static void LJI(C1832000xfH c1832000xfH, boolean z) {
        if (c1832000xfH.isRunning()) {
            if (c1832000xfH.a) {
                c1832000xfH.reverse();
                Object objClone = c1832000xfH.getListeners().clone();
                if (!(objClone instanceof ArrayList)) {
                    objClone = null;
                }
                ArrayList arrayList = (ArrayList) objClone;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationStart(c1832000xfH);
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            c1832000xfH.start();
        }
    }

    public C1831950xfC(View vRoot, ConstraintLayout vContent, View vContentBg, View vEditAreaBg, AlwaysWrapEditText vEditText, C1831910xf8 editTextBottomMarginGetter, View vEditTextShadow, LottieAnimationView vZoom, View vSubmit, View vTitle, View vDivider) {
        Intrinsics.checkNotNullParameter(vRoot, "vRoot");
        Intrinsics.checkNotNullParameter(vContent, "vContent");
        Intrinsics.checkNotNullParameter(vContentBg, "vContentBg");
        Intrinsics.checkNotNullParameter(vEditAreaBg, "vEditAreaBg");
        Intrinsics.checkNotNullParameter(vEditText, "vEditText");
        Intrinsics.checkNotNullParameter(editTextBottomMarginGetter, "editTextBottomMarginGetter");
        Intrinsics.checkNotNullParameter(vEditTextShadow, "vEditTextShadow");
        Intrinsics.checkNotNullParameter(vZoom, "vZoom");
        Intrinsics.checkNotNullParameter(vSubmit, "vSubmit");
        Intrinsics.checkNotNullParameter(vTitle, "vTitle");
        Intrinsics.checkNotNullParameter(vDivider, "vDivider");
        this.LIZ = vRoot;
        this.LIZIZ = vContent;
        this.LIZJ = vContentBg;
        this.LIZLLL = vEditAreaBg;
        this.LJ = vEditText;
        this.LJFF = editTextBottomMarginGetter;
        this.LJI = vEditTextShadow;
        this.LJII = vZoom;
        this.LJIIIIZZ = vSubmit;
        this.LJIIIZ = vTitle;
        this.LJIIJ = vDivider;
        this.LJIIJJI = 320L;
        this.LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 12;
        this.LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 59, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 8;
        this.LJIILLIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIJJLI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Drawable background = vEditAreaBg.getBackground();
        this.LJJI = (GradientDrawable) (background instanceof GradientDrawable ? background : null);
        this.LJJIFFI = new HashSet<>();
        this.LJJII = new C1831940xfB();
        vContent.setVisibility(4);
        vZoom.setAlpha(0.0f);
        vSubmit.setAlpha(0.0f);
        vTitle.setAlpha(0.0f);
        vDivider.setAlpha(0.0f);
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 234));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 233));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 235));
    }
}
