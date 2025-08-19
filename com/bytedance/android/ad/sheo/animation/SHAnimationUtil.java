package com.bytedance.android.ad.sheo.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SHAnimationUtil {
    public static final SHAnimationUtil INSTANCE = new SHAnimationUtil();

    private final String getPropertyNameByIndex(int i) {
        if (i == 13) {
            return "rotationX";
        }
        if (i == 14) {
            return "rotationY";
        }
        if (i == 36) {
            return "translationX";
        }
        if (i == 37) {
            return "translationY";
        }
        switch (i) {
            case 8:
                return "alpha";
            case 9:
                return "scaleX";
            case 10:
                return "scaleY";
            default:
                return "";
        }
    }

    private final Interpolator getInterpolator(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return new LinearInterpolator();
                        }
                        return new AccelerateDecelerateInterpolator();
                    }
                    return new DecelerateInterpolator();
                }
                return new AccelerateInterpolator();
            }
            return new AccelerateDecelerateInterpolator();
        }
        return new LinearInterpolator();
    }

    public static final void createAnimator$lambda$1(View target, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(target, "$target");
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        Drawable background = target.getBackground();
        if (background instanceof ColorDrawable) {
            ((ColorDrawable) background).setColor(iIntValue);
        } else {
            if (!(background instanceof GradientDrawable)) {
                return;
            }
            ((GradientDrawable) background).setColor(iIntValue);
        }
    }

    public final void playLoopAnimations(View target, List<SHAnimation> animations) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(animations, "animations");
        if (animations.isEmpty()) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Iterator<SHAnimation> it = animations.iterator();
        while (it.hasNext()) {
            arrayList.add(createAnimator(target, it.next()));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    public static final void playTransitionAnimation$lambda$0(View target, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(target, "$target");
        Intrinsics.checkNotNullParameter(it, "it");
        if (target.getBackground() instanceof GradientDrawable) {
            Drawable background = target.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            ((GradientDrawable) background).setColor(((Integer) animatedValue).intValue());
            return;
        }
        if (!(target.getBackground() instanceof ColorDrawable)) {
            return;
        }
        Drawable background2 = target.getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        ((ColorDrawable) background2).setColor(((Integer) animatedValue2).intValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r1.equals("rotationX") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r1.equals("rotationY") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r1.equals("translationX") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r1.equals("translationY") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r1.equals("scaleX") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r1.equals("scaleY") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        return createFloatAnimator(r11, r12, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        return createFloatAnimator(r11, r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r1.equals("opacity") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.animation.Animator createAnimator(final android.view.View r11, com.bytedance.android.ad.sheo.animation.SHAnimation r12) {
        /*
            r10 = this;
            java.lang.String r1 = r12.getProperty()
            int r0 = r1.hashCode()
            r3 = 1
            switch(r0) {
                case -1267206133: goto L12;
                case -1249320806: goto L1b;
                case -1249320805: goto L24;
                case -1225497657: goto L2d;
                case -1225497656: goto L36;
                case -908189618: goto L3f;
                case -908189617: goto L48;
                case 1287124693: goto L51;
                default: goto Lc;
            }
        Lc:
            android.animation.ObjectAnimator r0 = new android.animation.ObjectAnimator
            r0.<init>()
            return r0
        L12:
            java.lang.String r0 = "opacity"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L92
            goto Lc
        L1b:
            java.lang.String r0 = "rotationX"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L92
            goto Lc
        L24:
            java.lang.String r0 = "rotationY"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L92
            goto Lc
        L2d:
            java.lang.String r0 = "translationX"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto Lc
        L36:
            java.lang.String r0 = "translationY"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto Lc
        L3f:
            java.lang.String r0 = "scaleX"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L92
            goto Lc
        L48:
            java.lang.String r0 = "scaleY"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L92
            goto Lc
        L51:
            java.lang.String r0 = "backgroundColor"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            java.util.List r9 = r12.getKeyValues()
            java.util.List r8 = r12.getKeyTimes()
            int r7 = r8.size()
            android.animation.Keyframe[] r6 = new android.animation.Keyframe[r7]
            r5 = 0
            r4 = 0
        L69:
            if (r4 >= r7) goto L98
            java.lang.Object r0 = r8.get(r4)
            java.lang.Number r0 = (java.lang.Number) r0
            float r2 = r0.floatValue()
            java.lang.Object r1 = r9.get(r4)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            android.animation.Keyframe r0 = android.animation.Keyframe.ofInt(r2, r0)
            r6[r4] = r0
            int r4 = r4 + 1
            goto L69
        L8d:
            android.animation.Animator r0 = r10.createFloatAnimator(r11, r12, r3)
            return r0
        L92:
            r0 = 0
            android.animation.Animator r0 = r10.createFloatAnimator(r11, r12, r0)
            return r0
        L98:
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r6, r7)
            android.animation.Keyframe[] r1 = (android.animation.Keyframe[]) r1
            java.lang.String r0 = ""
            android.animation.PropertyValuesHolder r1 = android.animation.PropertyValuesHolder.ofKeyframe(r0, r1)
            android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
            r0.<init>()
            r1.setEvaluator(r0)
            android.animation.PropertyValuesHolder[] r0 = new android.animation.PropertyValuesHolder[r3]
            r0[r5] = r1
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r11, r0)
            java.lang.String r1 = "ofPropertyValuesHolder(target, pvh)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            long r1 = r12.getDuration()
            r0.setDuration(r1)
            int r1 = r12.getRepeatCount()
            r0.setRepeatCount(r1)
            r0.setAutoCancel(r3)
            X.0s41 r1 = new X.0s41
            r1.<init>()
            r0.addUpdateListener(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.sheo.animation.SHAnimationUtil.createAnimator(android.view.View, com.bytedance.android.ad.sheo.animation.SHAnimation):android.animation.Animator");
    }

    private final Animator createFloatAnimator(View view, SHAnimation sHAnimation, boolean z) {
        long jLongValue;
        Keyframe keyframeOfFloat;
        List<Object> keyValues = sHAnimation.getKeyValues();
        List<Float> keyTimes = sHAnimation.getKeyTimes();
        int size = keyTimes.size();
        Keyframe[] keyframeArr = new Keyframe[size];
        int iIntValue = 0;
        for (int i = 0; i < size; i++) {
            Object obj = keyValues.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            Number number = (Number) obj;
            if (z) {
                float fFloatValue = keyTimes.get(i).floatValue();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "target.context");
                keyframeOfFloat = Keyframe.ofFloat(fFloatValue, SHUtils.dp2Px(context, number.floatValue()));
            } else {
                keyframeOfFloat = Keyframe.ofFloat(keyTimes.get(i).floatValue(), number.floatValue());
            }
            keyframeArr[i] = keyframeOfFloat;
        }
        String property = sHAnimation.getProperty();
        if (Intrinsics.areEqual(property, "opacity")) {
            property = "alpha";
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofKeyframe(property, (Keyframe[]) Arrays.copyOf(keyframeArr, size)));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(target, pvh)");
        objectAnimatorOfPropertyValuesHolder.setDuration(sHAnimation.getDuration());
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(sHAnimation.getRepeatCount());
        Long delay = sHAnimation.getDelay();
        if (delay != null) {
            jLongValue = delay.longValue();
        } else {
            jLongValue = 0;
        }
        objectAnimatorOfPropertyValuesHolder.setStartDelay(jLongValue);
        objectAnimatorOfPropertyValuesHolder.setAutoCancel(true);
        Integer timing = sHAnimation.getTiming();
        if (timing != null) {
            iIntValue = timing.intValue();
        }
        objectAnimatorOfPropertyValuesHolder.setInterpolator(getInterpolator(iIntValue));
        return objectAnimatorOfPropertyValuesHolder;
    }

    private final void setAnimatorFloatProperty(int i, ObjectAnimator objectAnimator, Object obj, Object obj2) {
        objectAnimator.setPropertyName(getPropertyNameByIndex(i));
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
        objectAnimator.setFloatValues(((Number) obj).floatValue(), ((Number) obj2).floatValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void playTransitionAnimation(int r7, final android.view.View r8, int r9, java.lang.Object r10, java.lang.Object r11, int r12, int r13, final kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
        /*
            r6 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "to"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.animation.ObjectAnimator r2 = new android.animation.ObjectAnimator
            r2.<init>()
            r0 = 13
            r3 = 1
            if (r7 == r0) goto L57
            r0 = 14
            if (r7 == r0) goto L57
            r0 = 36
            if (r7 == r0) goto L57
            r0 = 37
            if (r7 == r0) goto L57
            r0 = 201(0xc9, float:2.82E-43)
            if (r7 == r0) goto L2d
            switch(r7) {
                case 8: goto L57;
                case 9: goto L57;
                case 10: goto L57;
                default: goto L2c;
            }
        L2c:
            return
        L2d:
            X.0s42 r0 = new X.0s42
            r0.<init>()
            r2.addUpdateListener(r0)
            r0 = 2
            int[] r5 = new int[r0]
            com.bytedance.android.ad.sheo.utils.SHUtils r4 = com.bytedance.android.ad.sheo.utils.SHUtils.INSTANCE
            java.lang.String r10 = (java.lang.String) r10
            r1 = 0
            int r0 = r4.parseColor(r10, r1)
            r5[r1] = r0
            java.lang.String r11 = (java.lang.String) r11
            int r0 = r4.parseColor(r11, r1)
            r5[r3] = r0
            r2.setIntValues(r5)
            android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
            r0.<init>()
            r2.setEvaluator(r0)
            goto L5a
        L57:
            r6.setAnimatorFloatProperty(r7, r2, r10, r11)
        L5a:
            long r0 = (long) r9
            r2.setDuration(r0)
            long r0 = (long) r12
            r2.setStartDelay(r0)
            r2.setTarget(r8)
            android.view.animation.Interpolator r0 = r6.getInterpolator(r13)
            r2.setInterpolator(r0)
            r2.setAutoCancel(r3)
            com.bytedance.android.ad.sheo.animation.SHAnimationUtil$playTransitionAnimation$2 r0 = new com.bytedance.android.ad.sheo.animation.SHAnimationUtil$playTransitionAnimation$2
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r2, r0)
            r2.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.sheo.animation.SHAnimationUtil.playTransitionAnimation(int, android.view.View, int, java.lang.Object, java.lang.Object, int, int, kotlin.jvm.functions.Function0):void");
    }
}
