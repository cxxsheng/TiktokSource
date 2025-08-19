package com.alibaba.gaiax.template.animation;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.animation.GXPropAnimationSet;
import com.alibaba.gaiax.utils.JsonExt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXPropAnimation implements GXIPropAnimation {
    public static final Companion Companion = new Companion();
    public static ArgbEvaluator argbEvaluator;
    public long delay;
    public int duration;
    public GXPropAnimationSet.GXPropInterpolator interpolator;
    public int loopCount;
    public GXPropAnimationSet.GXPropLoopMode loopMode;
    public final GXPropAnimationSet.GXPropName name;
    public final GXPropAnimationSet.GXPropValue value;

    @Override // com.alibaba.gaiax.template.animation.GXIAnimation
    public void executeAnimation(GXIExpression gXIExpression, GXIExpression gXIExpression2, GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject gxTemplateData) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
    }

    public static final class Companion {
        public final ArgbEvaluator getArgbEvaluator() {
            return GXPropAnimation.argbEvaluator;
        }

        public final void setArgbEvaluator(ArgbEvaluator argbEvaluator) {
            GXPropAnimation.argbEvaluator = argbEvaluator;
        }

        public final GXPropAnimation create(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            GXPropAnimationSet.GXPropName gXPropNameCreate = GXPropAnimationSet.GXPropName.Companion.create(data.optString("propName", null));
            GXPropAnimationSet.GXPropValue gXPropValueCreate = GXPropAnimationSet.GXPropValue.Companion.create(data);
            if (gXPropNameCreate == null || gXPropValueCreate == null) {
                return null;
            }
            GXPropAnimation gXPropAnimation = new GXPropAnimation(gXPropNameCreate, gXPropValueCreate);
            String strOptString = data.optString("duration", null);
            if (strOptString != null) {
                gXPropAnimation.setDuration(Integer.parseInt(strOptString));
            }
            String strOptString2 = data.optString("interpolator", null);
            if (strOptString2 != null) {
                gXPropAnimation.setInterpolator(GXPropAnimationSet.GXPropInterpolator.Companion.create(strOptString2));
            }
            String strOptString3 = data.optString("loopMode", null);
            if (strOptString3 != null) {
                gXPropAnimation.setLoopMode(GXPropAnimationSet.GXPropLoopMode.Companion.create(strOptString3));
            }
            if (data.has("loop") && JsonExt.INSTANCE.getBooleanExt(data, "loop")) {
                gXPropAnimation.setLoopCount(UserPublishActiveness.INVALID_VALUE);
            } else if (data.has("loopCount")) {
                if (gXPropAnimation.getLoopMode() == GXPropAnimationSet.GXPropLoopMode.REVERSE) {
                    gXPropAnimation.setLoopCount(Math.max(1, (data.optInt("loopCount") * 2) - 1));
                } else {
                    gXPropAnimation.setLoopCount(Math.max(0, data.optInt("loopCount") - 1));
                }
            }
            if (data.has("delay")) {
                gXPropAnimation.setDelay(data.optLong("delay"));
            }
            return gXPropAnimation;
        }
    }

    public final long getDelay() {
        return this.delay;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final GXPropAnimationSet.GXPropInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final int getLoopCount() {
        return this.loopCount;
    }

    public final GXPropAnimationSet.GXPropLoopMode getLoopMode() {
        return this.loopMode;
    }

    public final GXPropAnimationSet.GXPropName getName() {
        return this.name;
    }

    public final GXPropAnimationSet.GXPropValue getValue() {
        return this.value;
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setLoopCount(int i) {
        this.loopCount = i;
    }

    public final void setInterpolator(GXPropAnimationSet.GXPropInterpolator gXPropInterpolator) {
        Intrinsics.checkNotNullParameter(gXPropInterpolator, "<set-?>");
        this.interpolator = gXPropInterpolator;
    }

    public final void setLoopMode(GXPropAnimationSet.GXPropLoopMode gXPropLoopMode) {
        Intrinsics.checkNotNullParameter(gXPropLoopMode, "<set-?>");
        this.loopMode = gXPropLoopMode;
    }

    @Override // com.alibaba.gaiax.template.animation.GXIPropAnimation
    public Animator createAnimator(final View targetView) {
        int i;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setRepeatCount(this.loopCount);
        if (this.loopMode == GXPropAnimationSet.GXPropLoopMode.RESET) {
            i = 1;
        } else {
            i = 2;
        }
        valueAnimator.setRepeatMode(i);
        valueAnimator.setDuration(this.duration);
        valueAnimator.setInterpolator(this.interpolator.value());
        GXPropAnimationSet.GXPropValue gXPropValue = this.value;
        if (gXPropValue instanceof GXPropAnimationSet.GXPropValue.GXPropValueFloat) {
            valueAnimator.setFloatValues(((GXPropAnimationSet.GXPropValue.GXPropValueFloat) gXPropValue).getValueFrom(), ((GXPropAnimationSet.GXPropValue.GXPropValueFloat) this.value).getValueTo());
        } else if (gXPropValue instanceof GXPropAnimationSet.GXPropValue.GXPropValueColor) {
            if (argbEvaluator == null) {
                argbEvaluator = new ArgbEvaluator();
            }
            valueAnimator.setEvaluator(argbEvaluator);
            valueAnimator.setIntValues(((GXPropAnimationSet.GXPropValue.GXPropValueColor) this.value).getValueFrom().value(null), ((GXPropAnimationSet.GXPropValue.GXPropValueColor) this.value).getValueTo().value(null));
        }
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.gaiax.template.animation.GXPropAnimation.createAnimator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (it.getAnimatedValue() instanceof Float) {
                    GXPropAnimationSet.GXPropName name = GXPropAnimation.this.getName();
                    View view = targetView;
                    Object animatedValue = it.getAnimatedValue();
                    if (animatedValue != null) {
                        name.setValue(view, ((Float) animatedValue).floatValue());
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                }
                if (!(it.getAnimatedValue() instanceof Integer)) {
                    return;
                }
                GXPropAnimationSet.GXPropName name2 = GXPropAnimation.this.getName();
                View view2 = targetView;
                Object animatedValue2 = it.getAnimatedValue();
                if (animatedValue2 != null) {
                    name2.setColorValue(view2, ((Integer) animatedValue2).intValue());
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        });
        valueAnimator.setStartDelay(this.delay);
        return valueAnimator;
    }

    public GXPropAnimation(GXPropAnimationSet.GXPropName name, GXPropAnimationSet.GXPropValue value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
        this.duration = 300;
        this.interpolator = GXPropAnimationSet.GXPropInterpolator.STANDARD;
        this.loopMode = GXPropAnimationSet.GXPropLoopMode.RESET;
    }
}
