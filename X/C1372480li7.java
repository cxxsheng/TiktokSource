package X;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerFontController;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentTextSizeSlider;
import com.ss.ugc.android.editor.base.view.RoundedFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0li7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372480li7 {
    public ViewGroup LIZ;
    public MomentTextStickerEditText LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public C1371600lgh LJFF;
    public View LJI;
    public View LJII;
    public RoundedFrameLayout LJIIIIZZ;
    public View LJIIIZ;
    public C08TP LJIIJ;
    public MomentTextSizeSlider LJIIJJI;
    public ViewGroup LJIIL;
    public C1372460li5 LJIILIIL;
    public C1372490li8 LJIILJJIL;
    public MomentTextStickerFontController LJIILL;
    public C1372450li4 LJIILLIIL;
    public boolean LJIIZILJ;

    public static void LIZ(View view, boolean z) {
        float f;
        float[] fArr = new float[2];
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 0.5f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
    }
}
