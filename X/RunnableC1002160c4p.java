package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0c4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1002160c4p implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PoiSearchBar a;
    public final /* synthetic */ Map<String, String> b;

    public RunnableC1002160c4p(PoiSearchBar poiSearchBar, Map<String, String> map) {
        this.a = poiSearchBar;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnimatorSet animatorSetLIZ;
        AnimatorSet animatorSetLIZ2;
        ObjectAnimator objectAnimatorOfFloat;
        final String str;
        PoiSearchBar poiSearchBar = this.a;
        View viewLJIIIZ = poiSearchBar.getNearbyC2SearchBarService().LJIIIZ(poiSearchBar.a.LJFF);
        ObjectAnimator objectAnimatorOfFloat2 = null;
        if (viewLJIIIZ != null) {
            animatorSetLIZ = C1824706yY.LIZ(1.0f, 1.05f, viewLJIIIZ);
            animatorSetLIZ.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f));
            animatorSetLIZ.setDuration(100L);
            animatorSetLIZ2 = C1824706yY.LIZ(1.05f, 1.0f, viewLJIIIZ);
            animatorSetLIZ2.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
            animatorSetLIZ2.setDuration(100L);
            animatorSetLIZ2.setStartDelay(100L);
        } else {
            animatorSetLIZ = null;
            animatorSetLIZ2 = null;
        }
        View viewLIZ = poiSearchBar.LIZ(R.id.bpb);
        if (viewLIZ != null) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLIZ, "alpha", 1.0f, 0.5f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(30L);
            objectAnimatorOfFloat.setStartDelay(200L);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewLIZ, "alpha", 0.5f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            objectAnimatorOfFloat2.setDuration(30L);
            objectAnimatorOfFloat2.setStartDelay(230L);
        } else {
            objectAnimatorOfFloat = null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorSetLIZ, animatorSetLIZ2, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        Map<String, String> map = this.b;
        if (map != null && (str = map.get("schema")) != null) {
            final PoiSearchBar poiSearchBar2 = this.a;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0cE1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onAnimationCancel(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PoiSearchBar poiSearchBar3 = poiSearchBar2;
                    poiSearchBar3.u1 = false;
                    if (poiSearchBar3.g1) {
                        Word word = poiSearchBar3.f12110m;
                        if (word != null && word.isCardEffect()) {
                            PoiSearchBar poiSearchBar4 = poiSearchBar2;
                            poiSearchBar4.LJJIFFI(poiSearchBar4.f12110m);
                        }
                        SmartRouter.buildRoute(poiSearchBar2.getActivity(), str).open();
                    }
                }
            });
            animatorSet.start();
        }
    }
}
