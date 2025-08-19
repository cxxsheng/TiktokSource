package Y;

import X.C1BUP;
import X.C1BVE;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.experiment.C2SlideOpt;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterPageFragment;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ATListenerS459S0200000_46 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS459S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    public static final boolean onTouch$0(ATListenerS459S0200000_46 aTListenerS459S0200000_46, View view, MotionEvent motionEvent) {
        if (((Boolean) C2SlideOpt.LIZ.getValue()).booleanValue()) {
            ((LPPresenter) aTListenerS459S0200000_46.l0).LJIILIIL.onTouchEvent(motionEvent);
            return true;
        }
        ((View.OnTouchListener) ((LPPresenter) aTListenerS459S0200000_46.l0).LJIIL.getValue()).onTouch((View) aTListenerS459S0200000_46.l1, motionEvent);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS459S0200000_46 aTListenerS459S0200000_46, View view, MotionEvent motionEvent) {
        LifecycleOwner viewLifecycleOwner;
        IBusinessEnterEventConsumer.Companion companion = IBusinessEnterEventConsumer.j1;
        Fragment fragment = ((C1BVE) aTListenerS459S0200000_46.l0).LIZ;
        if (fragment != null) {
            viewLifecycleOwner = fragment.getViewLifecycleOwner();
        } else {
            viewLifecycleOwner = null;
        }
        companion.getClass();
        IBusinessEnterEventConsumer iBusinessEnterEventConsumerLIZ = IBusinessEnterEventConsumer.Companion.LIZ(viewLifecycleOwner);
        C1BUP c1bup = (C1BUP) aTListenerS459S0200000_46.l1;
        Intrinsics.checkNotNull(motionEvent);
        iBusinessEnterEventConsumerLIZ.onMotionEvent(c1bup, motionEvent);
        ((C1BUP) aTListenerS459S0200000_46.l1).LJJJJLI(motionEvent, view);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS459S0200000_46 aTListenerS459S0200000_46, View view, MotionEvent motionEvent) {
        PlayletCenterPageFragment playletCenterPageFragment = (PlayletCenterPageFragment) aTListenerS459S0200000_46.l0;
        boolean z = false;
        if (playletCenterPageFragment.v1) {
            z = true;
            ObjectAnimator duration = ObjectAnimator.ofFloat(playletCenterPageFragment.H0, "translationY", playletCenterPageFragment.b1 + playletCenterPageFragment.g1, 0.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            final PlayletCenterPageFragment playletCenterPageFragment2 = (PlayletCenterPageFragment) aTListenerS459S0200000_46.l0;
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1B26
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    PlayletCenterPageFragment playletCenterPageFragment3 = playletCenterPageFragment2;
                    playletCenterPageFragment3.v1 = false;
                    View view2 = playletCenterPageFragment3.Z;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    View view3 = playletCenterPageFragment2.L0;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    playletCenterPageFragment2.hW(false);
                    playletCenterPageFragment2.lW(false);
                }
            });
            duration.start();
            PlayletXTabSkyLightView playletXTabSkyLightView = ((PlayletCenterPageFragment) aTListenerS459S0200000_46.l0).V0;
            if (playletXTabSkyLightView != null) {
                playletXTabSkyLightView.LJ((HashMap) aTListenerS459S0200000_46.l1, Boolean.TRUE, Boolean.FALSE, null);
            }
            MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJ;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(Boolean.FALSE);
            }
        }
        return z;
    }
}
