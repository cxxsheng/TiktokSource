package Y;

import X.C0L2Q;
import X.C0L2T;
import X.C1370670lfC;
import X.C1G59;
import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.ss.android.ugc.aweme.dsp.playlist.edit.PreviewBoxView;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.LineProgressBarView;
import com.ss.android.ugc.aweme.progressbar.switch1.ImagesEditSwitchComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AUListenerS197S0100000_12 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
        }
    }

    public AUListenerS197S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewOffsetBehavior viewOffsetBehavior = (ViewOffsetBehavior) ((CoordinatorLayout.Behavior) aUListenerS197S0100000_12.l0);
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        viewOffsetBehavior.setTopAndBottomOffset(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LineProgressBarView lineProgressBarViewLLLILZJ = ((EcAssetListScene) aUListenerS197S0100000_12.l0).LLLILZJ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        lineProgressBarViewLLLILZJ.setProgress(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$5(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpinnerProgressDrawable spinnerProgressDrawable = (SpinnerProgressDrawable) aUListenerS197S0100000_12.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        spinnerProgressDrawable.setProgress(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$6(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpinnerProgressDrawable spinnerProgressDrawable = (SpinnerProgressDrawable) aUListenerS197S0100000_12.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        spinnerProgressDrawable.setProgress(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PreviewBoxView previewBoxView = (PreviewBoxView) aUListenerS197S0100000_12.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        previewBoxView.j = ((Float) animatedValue).floatValue();
        PreviewBoxView previewBoxView2 = (PreviewBoxView) aUListenerS197S0100000_12.l0;
        previewBoxView2.setAlpha(previewBoxView2.j);
        ((PreviewBoxView) aUListenerS197S0100000_12.l0).getClass();
    }

    public static final void onAnimationUpdate$3(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView) aUListenerS197S0100000_12.l0).g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView previewBoxView = (com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView) aUListenerS197S0100000_12.l0;
        previewBoxView.setAlpha(previewBoxView.g);
        C0L2T c0l2t = ((com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView) aUListenerS197S0100000_12.l0).l;
        if (c0l2t != null) {
            c0l2t.LIZIZ(valueAnimator.getAnimatedFraction());
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((ImagesEditSwitchComponent) aUListenerS197S0100000_12.l0).x.LJI(Float.valueOf(fFloatValue));
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:onAnimationUpdate] progressEvent: ");
        sb.append(fFloatValue);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public static final void onAnimationUpdate$7(AUListenerS197S0100000_12 aUListenerS197S0100000_12, ValueAnimator valueAnimator) {
        ((com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView) aUListenerS197S0100000_12.l0).i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView previewBoxView = (com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView) aUListenerS197S0100000_12.l0;
        previewBoxView.setAlpha(previewBoxView.i);
        C0L2Q c0l2q = ((com.ss.android.ugc.aweme.teen.profile.editprofile.view.PreviewBoxView) aUListenerS197S0100000_12.l0).k;
        if (c0l2q != null) {
            c0l2q.LIZIZ(valueAnimator.getAnimatedFraction());
        }
    }
}
