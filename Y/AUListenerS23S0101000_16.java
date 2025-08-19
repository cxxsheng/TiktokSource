package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AUListenerS23S0101000_16 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS23S0101000_16 aUListenerS23S0101000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = ((GenericTemplateEditScene) aUListenerS23S0101000_16.l0).h;
        if (viewGroup != null) {
            viewGroup.setTranslationY(aUListenerS23S0101000_16.i1 + ((1 - r0) * it.getAnimatedFraction()));
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS23S0101000_16 aUListenerS23S0101000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinearLayout linearLayout = ((SlotEditScene) aUListenerS23S0101000_16.l0).e;
        if (linearLayout != null) {
            linearLayout.setTranslationY(aUListenerS23S0101000_16.i1 + ((1 - r0) * it.getAnimatedFraction()));
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS23S0101000_16 aUListenerS23S0101000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((AlbumFolderPage) aUListenerS23S0101000_16.l0).d;
        Intrinsics.checkNotNull(view);
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setTranslationY(((Float) animatedValue).floatValue() * aUListenerS23S0101000_16.i1);
    }

    public static final void onAnimationUpdate$1(AUListenerS23S0101000_16 aUListenerS23S0101000_16, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = ((NewQuickShootTopTabScene) aUListenerS23S0101000_16.l0).s;
        Object animatedValue = it.getAnimatedValue();
        View view = null;
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ((NewQuickShootTopTabScene) aUListenerS23S0101000_16.l0).LLJJL().LIZ(i + ((int) (fFloatValue * aUListenerS23S0101000_16.i1)));
        View view2 = ((NewQuickShootTopTabScene) aUListenerS23S0101000_16.l0).f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
        } else {
            view = view2;
        }
        view.invalidate();
    }

    public static final void onAnimationUpdate$2(AUListenerS23S0101000_16 aUListenerS23S0101000_16, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = ((NewQuickShootTopTabScene) aUListenerS23S0101000_16.l0).q;
        Object animatedValue = it.getAnimatedValue();
        View view = null;
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ((NewQuickShootTopTabScene) aUListenerS23S0101000_16.l0).LLJJL().LIZ(i - ((int) (fFloatValue * aUListenerS23S0101000_16.i1)));
        View view2 = ((NewQuickShootTopTabScene) aUListenerS23S0101000_16.l0).f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
        } else {
            view = view2;
        }
        view.invalidate();
    }

    public AUListenerS23S0101000_16(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
