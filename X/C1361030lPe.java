package X;

import Y.AUListenerS213S0100000_29;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0lPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361030lPe {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final EnterF2fParams LJ;
    public AnimatorSet LJFF;
    public final CompositeDisposable LJI = new CompositeDisposable();

    public final void LIZ() {
        AnimatorSet animatorSet;
        int i;
        if (this.LIZ != null) {
            EnterF2fParams enterF2fParams = this.LJ;
            if (enterF2fParams != null && enterF2fParams.isUiForHLG()) {
                i = R.drawable.__res_0x7f0820fa;
            } else {
                i = R.drawable.__res_0x7f0820f9;
            }
            View view = this.LIZ;
            view.setBackground(ContextCompat.getDrawable(view.getContext(), i));
            View view2 = this.LIZIZ;
            if (view2 != null) {
                view2.setScaleX(1.0f);
            }
            View view3 = this.LIZIZ;
            if (view3 != null) {
                view3.setScaleY(1.0f);
            }
            View view4 = this.LIZJ;
            if (view4 != null) {
                view4.setTranslationY(0.0f);
            }
            View view5 = this.LIZLLL;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
        }
        this.LJI.clear();
        AnimatorSet animatorSet2 = this.LJFF;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LJFF) != null) {
            animatorSet.cancel();
        }
    }

    public final List<ValueAnimator> LIZIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C085A.LIZ(10.0f), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 81));
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.25f, 1.0f, 0.25f, 1.0f));
        valueAnimatorOfFloat.setDuration(250L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 80));
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setDuration(250L);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{valueAnimatorOfFloat, valueAnimatorOfFloat2});
    }

    public C1361030lPe(View view, View view2, View view3, View view4, EnterF2fParams enterF2fParams) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = view3;
        this.LIZLLL = view4;
        this.LJ = enterF2fParams;
    }
}
