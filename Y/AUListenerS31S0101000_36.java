package Y;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AUListenerS31S0101000_36 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS31S0101000_36 aUListenerS31S0101000_36, ValueAnimator animation) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).followBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
            view = null;
        }
        int i = (int) fFloatValue;
        view.getLayoutParams().height = i;
        View view3 = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).followBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
            view3 = null;
        }
        view3.setAlpha(fFloatValue / aUListenerS31S0101000_36.i1);
        View view4 = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).followBar;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
        } else {
            view2 = view4;
        }
        view2.requestLayout();
        CoverOffsetServiceLogic coverOffsetServiceLogic = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).getCoverOffsetServiceLogic();
        if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS31S0101000_36 aUListenerS31S0101000_36, ValueAnimator animation) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).followBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
            view = null;
        }
        int i = (int) fFloatValue;
        view.getLayoutParams().height = i;
        View view3 = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).followBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
            view3 = null;
        }
        view3.setAlpha(fFloatValue / aUListenerS31S0101000_36.i1);
        View view4 = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).followBar;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followBar");
        } else {
            view2 = view4;
        }
        view2.requestLayout();
        CoverOffsetServiceLogic coverOffsetServiceLogic = ((FollowTopBarUI) aUListenerS31S0101000_36.l0).getCoverOffsetServiceLogic();
        if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS31S0101000_36 aUListenerS31S0101000_36, ValueAnimator animation) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).friendBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
            view = null;
        }
        int i = (int) fFloatValue;
        view.getLayoutParams().height = i;
        View view3 = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).friendBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
            view3 = null;
        }
        view3.setAlpha(fFloatValue / aUListenerS31S0101000_36.i1);
        View view4 = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).friendBar;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
        } else {
            view2 = view4;
        }
        view2.requestLayout();
        CoverOffsetServiceLogic coverOffsetServiceLogic = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).getCoverOffsetServiceLogic();
        if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS31S0101000_36 aUListenerS31S0101000_36, ValueAnimator animation) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).friendBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
            view = null;
        }
        int i = (int) fFloatValue;
        view.getLayoutParams().height = i;
        View view3 = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).friendBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
            view3 = null;
        }
        view3.setAlpha(fFloatValue / aUListenerS31S0101000_36.i1);
        View view4 = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).friendBar;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendBar");
        } else {
            view2 = view4;
        }
        view2.requestLayout();
        CoverOffsetServiceLogic coverOffsetServiceLogic = ((FriendTopBarUI) aUListenerS31S0101000_36.l0).getCoverOffsetServiceLogic();
        if (coverOffsetServiceLogic != null && (mutableLiveData = coverOffsetServiceLogic.c) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    public AUListenerS31S0101000_36(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
