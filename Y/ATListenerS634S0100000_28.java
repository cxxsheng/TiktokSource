package Y;

import X.AbstractC1309620k4j;
import X.AbstractC1309630k4k;
import X.C1307320k11;
import X.C1328860kZl;
import X.C1383500lzt;
import X.InterfaceC1306000jyt;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.ixigua.videomanage.search.VideoManageSearchHistoryBlock;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.profile.ui.SearchSchoolDialog;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenPinchCleanPresenter;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ATListenerS634S0100000_28 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    public static final boolean onTouch$6(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        return ((SearchSchoolDialog) aTListenerS634S0100000_28.l0).lambda$initEvent$0(view, motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS634S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((TimingCloseActivity) aTListenerS634S0100000_28.l0).W3();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS634S0100000_28.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$3(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS634S0100000_28.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$4(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS634S0100000_28.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$7(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        ((C1307320k11) aTListenerS634S0100000_28.l0).LIZJ();
        return true;
    }

    public static final boolean onTouch$0(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        View view2;
        if (motionEvent.getAction() != 1 || (view2 = ((C1328860kZl) aTListenerS634S0100000_28.l0).LJ) == null) {
            return false;
        }
        return view2.performClick();
    }

    public static final boolean onTouch$12(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        InputMethodManager inputMethodManager;
        Activity activity = (Activity) ((VideoManageSearchHistoryBlock) aTListenerS634S0100000_28.l0).getContext();
        if (activity != null && activity.getCurrentFocus() != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 0);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$5(Y.ATListenerS634S0100000_28 r4, android.view.View r5, android.view.MotionEvent r6) {
        /*
            r3 = 1
            r2 = 0
            if (r6 == 0) goto L30
            int r0 = r6.getAction()
            if (r0 != 0) goto L1b
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel r0 = (com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel) r0
            android.view.View r1 = r0.v()
            if (r1 == 0) goto L19
            r0 = 1056964608(0x3f000000, float:0.5)
            r1.setAlpha(r0)
        L19:
            if (r6 == 0) goto L30
        L1b:
            int r0 = r6.getAction()
            if (r0 != r3) goto L30
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel r0 = (com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel) r0
            android.view.View r1 = r0.v()
            if (r1 == 0) goto L30
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
        L30:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS634S0100000_28.onTouch$5(Y.ATListenerS634S0100000_28, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$9(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        TeenSeekBarWidgetView teenSeekBarWidgetView;
        TeenCustomizedUISeekBar teenCustomizedUISeekBar;
        AbstractC1309630k4k abstractC1309630k4k = ((AbstractC1309620k4j) ((TeenPinchCleanPresenter) aTListenerS634S0100000_28.l0).B.getValue()).h;
        if ((abstractC1309630k4k instanceof TeenSeekBarWidgetView) && (teenSeekBarWidgetView = (TeenSeekBarWidgetView) abstractC1309630k4k) != null && (teenCustomizedUISeekBar = teenSeekBarWidgetView.s) != null) {
            return teenCustomizedUISeekBar.onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        AppCompatEditText appCompatEditText;
        if (motionEvent.getAction() == 1 && (appCompatEditText = (AppCompatEditText) ((TeenSearchFragment) aTListenerS634S0100000_28.l0)._$_findCachedViewById(R.id.z5j)) != null) {
            TeenSearchFragment teenSearchFragment = (TeenSearchFragment) aTListenerS634S0100000_28.l0;
            appCompatEditText.setCursorVisible(true);
            if (TextUtils.isEmpty(String.valueOf(appCompatEditText.getText()))) {
                teenSearchFragment.GV();
                return false;
            }
            Integer value = teenSearchFragment.AV().e.getValue();
            if (value == null || value.intValue() != 3) {
                return false;
            }
            teenSearchFragment.AV().e.setValue(4);
            teenSearchFragment.AV().bl1(String.valueOf(appCompatEditText.getText()));
            return false;
        }
        return false;
    }

    public static final boolean onTouch$11(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(((View) aTListenerS634S0100000_28.l0).getContext(), R.anim.detail_base_start_recode_click_scale_reverse);
                View view2 = (View) aTListenerS634S0100000_28.l0;
                animationLoadAnimation.setInterpolator(new C1383500lzt());
                view2.startAnimation(animationLoadAnimation);
                return false;
            }
            return false;
        }
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(((View) aTListenerS634S0100000_28.l0).getContext(), R.anim.detail_base_start_recode_click_scale);
        View view3 = (View) aTListenerS634S0100000_28.l0;
        animationLoadAnimation2.setInterpolator(new C1383500lzt());
        view3.startAnimation(animationLoadAnimation2);
        return false;
    }

    public static final boolean onTouch$8(ATListenerS634S0100000_28 aTListenerS634S0100000_28, View view, MotionEvent motionEvent) {
        InterfaceC1306000jyt interfaceC1306000jyt;
        float fFloatValue;
        Animator animatorT;
        ViewParent parent;
        ScaleGestureDetector scaleGestureDetector;
        final TeenPinchCleanPresenter teenPinchCleanPresenter = (TeenPinchCleanPresenter) aTListenerS634S0100000_28.l0;
        Intrinsics.checkNotNull(motionEvent);
        if (!teenPinchCleanPresenter.j || (interfaceC1306000jyt = teenPinchCleanPresenter.e) == null || interfaceC1306000jyt.isLandscape() || teenPinchCleanPresenter.l) {
            return false;
        }
        if (motionEvent.getPointerCount() == 2 && (scaleGestureDetector = teenPinchCleanPresenter.h) != null) {
            scaleGestureDetector.onTouchEvent(motionEvent);
        }
        GestureDetector gestureDetector = teenPinchCleanPresenter.i;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && teenPinchCleanPresenter.k) {
            teenPinchCleanPresenter.l = true;
            View view2 = teenPinchCleanPresenter.f;
            if (view2 != null && (parent = view2.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            teenPinchCleanPresenter.k = false;
            teenPinchCleanPresenter.o = 0.0f;
            teenPinchCleanPresenter.p = 0.0f;
            View view3 = teenPinchCleanPresenter.f;
            if (view3 == null) {
                teenPinchCleanPresenter.Y();
                teenPinchCleanPresenter.l = false;
            } else {
                float f = teenPinchCleanPresenter.f12932m;
                Float f2 = teenPinchCleanPresenter.q;
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = teenPinchCleanPresenter.n;
                }
                Animator animatorT2 = TeenPinchCleanPresenter.T(view3, f, fFloatValue, teenPinchCleanPresenter.r, teenPinchCleanPresenter.s);
                View view4 = teenPinchCleanPresenter.g;
                if (view4 != null) {
                    animatorT = TeenPinchCleanPresenter.T(view4, 0.0f, 0.0f, -1, -1);
                } else {
                    animatorT = null;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                if (animatorT != null) {
                    animatorSet.playTogether(animatorT2, animatorT);
                } else {
                    animatorSet.playTogether(animatorT2);
                }
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.setDuration(250L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0k89
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        teenPinchCleanPresenter.Y();
                        teenPinchCleanPresenter.l = false;
                    }
                });
                animatorSet.start();
            }
        }
        return teenPinchCleanPresenter.k;
    }
}
