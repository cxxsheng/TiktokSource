package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184571AUy {
    public static final /* synthetic */ int LIZ = 0;

    public static RotateAnimation LJIIIZ() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(800);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setAnimationListener(null);
        return rotateAnimation;
    }

    public static void LJIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Animation animation = view.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        view.clearAnimation();
    }

    public static void LIZLLL(final View detailHeader) {
        Intrinsics.checkNotNullParameter(detailHeader, "detailHeader");
        if (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled()) {
            detailHeader.setVisibility(4);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(detailHeader, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07uv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    detailHeader.setVisibility(0);
                }
            });
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(detailHeader, "scaleX", 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(detailHeader, "scaleY", 1.1f, 1.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat3.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.start();
        }
    }

    public static void LJ(final C2184471AUo detailInfo, final C2184541AUv fromInfo) {
        final ArrayList arrayList;
        Intrinsics.checkNotNullParameter(fromInfo, "fromInfo");
        Intrinsics.checkNotNullParameter(detailInfo, "detailInfo");
        C0MRZ.LIZJ("RedPacketAnimationUtils", "doOpenDetailTransition");
        ValueAnimator valueAnimator = new ValueAnimator();
        float width = fromInfo.LIZIZ.getWidth();
        float height = fromInfo.LIZIZ.getHeight();
        float height2 = fromInfo.LIZJ.getHeight();
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("from_panel_width", fromInfo.LIZJ.getWidth(), width);
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("from_panel_height", height2, height);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(fromInfo.LJ, new int[2]);
        PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("text_alpha", 1.0f, 0.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat("text_margin_top", 0.0f, r2[1]);
        List<View> list = fromInfo.LJIIIIZZ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ViewGroup.LayoutParams layoutParams = ((View) it.next()).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                arrayList.add(Integer.valueOf(((RelativeLayout.LayoutParams) layoutParams).topMargin));
            }
        } else {
            arrayList = null;
        }
        final ViewGroup.LayoutParams layoutParams2 = fromInfo.LJ.getLayoutParams();
        final ViewGroup.LayoutParams layoutParams3 = fromInfo.LIZJ.getLayoutParams();
        valueAnimator.setValues(propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4, propertyValuesHolderOfFloat2, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat("detail_panel_alpha", 0.0f, 1.0f));
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1AUx
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue("from_panel_height");
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                Object animatedValue2 = animation.getAnimatedValue("from_panel_width");
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue2 = ((Float) animatedValue2).floatValue();
                ViewGroup.LayoutParams layoutParams4 = layoutParams3;
                int i = (int) fFloatValue2;
                layoutParams4.width = i;
                layoutParams4.height = (int) fFloatValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fromInfo.LIZJ, layoutParams4);
                ViewGroup.LayoutParams layoutParams5 = layoutParams2;
                layoutParams5.width = i;
                layoutParams5.height = (int) ((fromInfo.LJ.getHeight() * fFloatValue2) / fromInfo.LJ.getWidth());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fromInfo.LJ, layoutParams2);
                fromInfo.LJ.setTranslationY((-animation.getAnimatedFraction()) * fromInfo.LJ.getHeight() * 0.3f);
                View view = detailInfo.LIZIZ;
                Object animatedValue3 = animation.getAnimatedValue("detail_panel_alpha");
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                view.setAlpha(((Float) animatedValue3).floatValue());
                Object animatedValue4 = animation.getAnimatedValue("text_alpha");
                Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue3 = ((Float) animatedValue4).floatValue();
                Object animatedValue5 = animation.getAnimatedValue("text_margin_top");
                Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue4 = ((Float) animatedValue5).floatValue();
                fromInfo.LIZJ.setAlpha(fFloatValue3);
                fromInfo.LIZLLL.setAlpha(fFloatValue3);
                List<View> list2 = fromInfo.LJIIIIZZ;
                if (list2 != null) {
                    List<Integer> list3 = arrayList;
                    int i2 = 0;
                    for (Object obj : list2) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ViewGroup.LayoutParams layoutParams6 = ((View) obj).getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                        if (list3 != null) {
                            iIntValue = list3.get(i2).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        layoutParams7.topMargin = (int) (iIntValue + fFloatValue4);
                        i2 = i3;
                    }
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.1AUu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AbstractC2184481AUp abstractC2184481AUp = fromInfo.LIZ;
                if (abstractC2184481AUp != null) {
                    abstractC2184481AUp.LJIIIIZZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                detailInfo.LIZIZ.setVisibility(0);
            }
        });
        valueAnimator.setDuration(300L);
        valueAnimator.start();
    }

    public static void LJFF(final C2184441AUl fromPanel, final View detailPanel, final Function0 callback) {
        Intrinsics.checkNotNullParameter(fromPanel, "fromPanel");
        Intrinsics.checkNotNullParameter(detailPanel, "detailPanel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        fromPanel.LIZIZ.animate().alpha(0.0f).setDuration(130L).withEndAction(new Runnable() { // from class: X.1AUj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                fromPanel.LIZ.LJIIIIZZ();
                View view = detailPanel;
                final Function0<Unit> function0 = callback;
                view.setVisibility(0);
                view.setAlpha(0.0f);
                view.animate().alpha(1.0f).setDuration(300L).withStartAction(new Runnable() { // from class: X.0Jb1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                }).start();
            }
        }).start();
    }

    public static void LIZJ(final View panelLayout, final View maskView, final Function0 function0) {
        Intrinsics.checkNotNullParameter(panelLayout, "panelLayout");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        float width = panelLayout.getWidth();
        if (width <= 0.0f) {
            TimonTransmit.android_view_View_post(panelLayout, new Runnable() { // from class: X.0WDj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2184571AUy.LIZJ(panelLayout, maskView, function0);
                }
            });
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(panelLayout, "translationX", 0.0f, width);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03YX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                maskView.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static void LJI(final C2184541AUv fromInfo, final C2184471AUo detailInfo, final View maskView) {
        Intrinsics.checkNotNullParameter(fromInfo, "fromInfo");
        Intrinsics.checkNotNullParameter(detailInfo, "detailInfo");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        float width = detailInfo.LIZIZ.getWidth();
        if (width <= 0.0f) {
            TimonTransmit.android_view_View_post(detailInfo.LIZIZ, new Runnable() { // from class: X.1AV0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2184571AUy.LJI(fromInfo, detailInfo, maskView);
                }
            });
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(detailInfo.LIZIZ, "translationX", width, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1AUw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AbstractC2184481AUp abstractC2184481AUp = fromInfo.LIZ;
                if (abstractC2184481AUp != null) {
                    abstractC2184481AUp.LJIIIIZZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                fromInfo.LIZIZ.setVisibility(8);
                maskView.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static void LIZIZ(View view, List listView, boolean z) {
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator it = listView.iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            if (z) {
                view2.setVisibility(0);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "scaleX", 0.0f, 1.1f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "scaleY", 0.0f, 1.1f);
            Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3}).iterator();
            while (it2.hasNext()) {
                ((ObjectAnimator) it2.next()).setDuration(300L);
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "scaleX", 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, "scaleY", 1.1f, 1.0f);
            Iterator it3 = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat4, objectAnimatorOfFloat5}).iterator();
            while (it3.hasNext()) {
                ((ObjectAnimator) it3.next()).setDuration(200L);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).before(objectAnimatorOfFloat4).before(objectAnimatorOfFloat5);
            animatorSet.start();
        }
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat6.setDuration(300L);
        objectAnimatorOfFloat6.start();
    }

    public static void LIZ(final View maskView, final View view, final View view2, final Function0 callback) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (view == null) {
            callback.invoke();
            maskView.setVisibility(8);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maskView, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(130L);
        objectAnimatorOfFloat2.setDuration(130L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03YP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = view2;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke();
                view.setVisibility(8);
                maskView.setVisibility(8);
                maskView.setAlpha(1.0f);
            }
        });
        animatorSet.start();
    }

    public static void LJIIIIZZ(final View maskView, final View view, final View view2, final Function0 callback) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (view == null) {
            callback.invoke();
            maskView.setVisibility(8);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.25f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.25f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat2.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Z7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = view2;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke();
                view.setVisibility(8);
                maskView.setVisibility(8);
            }
        });
        animatorSet.start();
    }

    public static void LJIIJ(View view, int i, final C1AV1 c1av1, long j) {
        if (view != null) {
            try {
                int height = view.getHeight();
                int iDp2px = UnitUtils.dp2px(i);
                view.setVisibility(0);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, iDp2px);
                valueAnimatorOfInt.setDuration(j);
                valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 163));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.1AUz
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        C1AV1 c1av12 = c1av1;
                        if (c1av12 != null) {
                            c1av12.onEndCallback();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        C1AV1 c1av12 = c1av1;
                        if (c1av12 != null) {
                            c1av12.onStartCallback();
                        }
                    }
                });
                valueAnimatorOfInt.start();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.red24", "hechaani", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJII(FragmentActivity ctx, View maskView, View panelLayout, final View cancelBtn) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(panelLayout, "panelLayout");
        Intrinsics.checkNotNullParameter(cancelBtn, "cancelBtn");
        cancelBtn.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maskView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(120L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(panelLayout, "scaleX", 0.0f, 1.02f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(panelLayout, "scaleY", 0.0f, 1.02f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat3.setDuration(200L);
        final ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(panelLayout, "scaleX", 1.02f, 1.0f);
        final ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(panelLayout, "scaleY", 1.02f, 1.0f);
        objectAnimatorOfFloat4.setDuration(100L);
        objectAnimatorOfFloat5.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03aR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                animatorSet2.start();
                cancelBtn.setVisibility(0);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
    }
}
