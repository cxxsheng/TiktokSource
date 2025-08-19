package Y;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyConsoleBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS4S0100002_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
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
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS4S0100002_49 aUListenerS4S0100002_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        UnifyConsoleBar unifyConsoleBar = ((TrimEditPanelScene) aUListenerS4S0100002_49.l0).e;
        UnifyConsoleBar unifyConsoleBar2 = null;
        if (unifyConsoleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
            unifyConsoleBar = null;
        }
        float f = aUListenerS4S0100002_49.f1;
        float f2 = aUListenerS4S0100002_49.f2 - f;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        unifyConsoleBar.setAlpha(f + (f2 * ((Float) animatedValue).floatValue()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alpha = ");
        UnifyConsoleBar unifyConsoleBar3 = ((TrimEditPanelScene) aUListenerS4S0100002_49.l0).e;
        if (unifyConsoleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consoleBar");
        } else {
            unifyConsoleBar2 = unifyConsoleBar3;
        }
        sb.append(unifyConsoleBar2.getAlpha());
        StringBuilderCache.release(sb);
    }

    public static final void onAnimationUpdate$0(AUListenerS4S0100002_49 aUListenerS4S0100002_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((TrimEditPanelScene) aUListenerS4S0100002_49.l0).p;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addRoot");
            view = null;
        }
        float f = aUListenerS4S0100002_49.f1;
        float f2 = aUListenerS4S0100002_49.f2 - f;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(f + (f2 * ((Float) animatedValue).floatValue()));
        RecyclerView recyclerView = ((TrimEditPanelScene) aUListenerS4S0100002_49.l0).c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackRecyclerView");
            recyclerView = null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(((TrimEditPanelScene) aUListenerS4S0100002_49.l0).LLJJIJIL().c - 1);
        if (viewHolderFindViewHolderForAdapterPosition != null && viewHolderFindViewHolderForAdapterPosition.getItemViewType() == 1) {
            View view3 = viewHolderFindViewHolderForAdapterPosition.itemView;
            float f3 = aUListenerS4S0100002_49.f1;
            float f4 = aUListenerS4S0100002_49.f2 - f3;
            Object animatedValue2 = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view3.setAlpha(f3 + (f4 * ((Float) animatedValue2).floatValue()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alpha = ");
        View view4 = ((TrimEditPanelScene) aUListenerS4S0100002_49.l0).p;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addRoot");
        } else {
            view2 = view4;
        }
        sb.append(view2.getAlpha());
        StringBuilderCache.release(sb);
    }

    public AUListenerS4S0100002_49(TrimEditPanelScene trimEditPanelScene, float f, float f2, int i) {
        this.$t = i;
        this.l0 = trimEditPanelScene;
        this.f1 = f;
        this.f2 = f2;
    }
}
