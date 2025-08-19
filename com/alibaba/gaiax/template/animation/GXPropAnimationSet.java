package com.alibaba.gaiax.template.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.template.GXColor;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.GXSize;
import com.alibaba.gaiax.utils.GXExtJsonKt;
import com.alibaba.gaiax.utils.JsonExt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class GXPropAnimationSet implements GXIAnimation, GXIPropAnimation {
    public static final Companion Companion = new Companion();
    public GXPropOrderingType ordering = GXPropOrderingType.TOGETHER;
    public final List<GXIPropAnimation> animations = new ArrayList();

    public static abstract class GXPropValue {
        public static final Companion Companion = new Companion();

        public static final class GXPropValueColor extends GXPropValue {
            public static final Companion Companion = new Companion();
            public final GXColor valueFrom;
            public final GXColor valueTo;

            public final GXColor getValueFrom() {
                return this.valueFrom;
            }

            public final GXColor getValueTo() {
                return this.valueTo;
            }

            public static final class Companion {
                public final GXPropValueColor create(JSONObject data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    JsonExt jsonExt = JsonExt.INSTANCE;
                    String stringExt = jsonExt.getStringExt(data, "valueFrom");
                    String stringExt2 = jsonExt.getStringExt(data, "valueTo");
                    if (stringExt.length() > 0 && stringExt.length() > 0) {
                        GXColor.Companion companion = GXColor.Companion;
                        GXColor gXColorCreate = companion.create(stringExt);
                        GXColor gXColorCreate2 = companion.create(stringExt2);
                        if (gXColorCreate != null && gXColorCreate2 != null) {
                            return new GXPropValueColor(gXColorCreate, gXColorCreate2);
                        }
                        return null;
                    }
                    return null;
                }
            }

            public GXPropValueColor(GXColor valueFrom, GXColor valueTo) {
                Intrinsics.checkNotNullParameter(valueFrom, "valueFrom");
                Intrinsics.checkNotNullParameter(valueTo, "valueTo");
                this.valueFrom = valueFrom;
                this.valueTo = valueTo;
            }
        }

        public static final class GXPropValueFloat extends GXPropValue {
            public static final Companion Companion = new Companion();
            public final float valueFrom;
            public final float valueTo;

            public final float getValueFrom() {
                return this.valueFrom;
            }

            public final float getValueTo() {
                return this.valueTo;
            }

            public static final class Companion {
                public final GXPropValueFloat create(JSONObject data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    JsonExt jsonExt = JsonExt.INSTANCE;
                    String stringExt = jsonExt.getStringExt(data, "valueFrom");
                    String stringExt2 = jsonExt.getStringExt(data, "valueTo");
                    if (stringExt.length() > 0 && stringExt.length() > 0) {
                        return new GXPropValueFloat(Float.parseFloat(stringExt), Float.parseFloat(stringExt2));
                    }
                    return null;
                }
            }

            public GXPropValueFloat(float f, float f2) {
                this.valueFrom = f;
                this.valueTo = f2;
            }
        }

        public static final class Companion {

            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[GXPropValueType.values().length];
                    $EnumSwitchMapping$0 = iArr;
                    iArr[GXPropValueType.IntType.ordinal()] = 1;
                    iArr[GXPropValueType.FloatType.ordinal()] = 2;
                    iArr[GXPropValueType.ColorType.ordinal()] = 3;
                }
            }

            public final GXPropValue create(JSONObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
                GXPropValueType gXPropValueTypeCreate = GXPropValueType.Companion.create(JsonExt.INSTANCE.getStringExt(data, "valueType"));
                if (gXPropValueTypeCreate != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[gXPropValueTypeCreate.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return GXPropValueColor.Companion.create(data);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return GXPropValueFloat.Companion.create(data);
                    }
                    return GXPropValueFloat.Companion.create(data);
                }
                return null;
            }
        }
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GXPropOrderingType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[GXPropOrderingType.TOGETHER.ordinal()] = 1;
            iArr[GXPropOrderingType.SEQUENTIALLY.ordinal()] = 2;
        }
    }

    public final List<GXIPropAnimation> getAnimations() {
        return this.animations;
    }

    public final GXPropOrderingType getOrdering() {
        return this.ordering;
    }

    public enum GXPropInterpolator {
        LINEAR,
        ACCELERATE,
        DECELERATE,
        STANDARD,
        ANTICIPATE,
        OVERSHOOT,
        SPRING,
        BOUNCE,
        COSINE;

        public static final Companion Companion = new Companion();

        public final Interpolator value() {
            return new LinearInterpolator();
        }

        public static final class Companion {
            public final GXPropInterpolator create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsJVMKt.equals(value, "LINEAR", true)) {
                    return GXPropInterpolator.LINEAR;
                }
                if (StringsKt__StringsJVMKt.equals(value, "ACCELERATE", true)) {
                    return GXPropInterpolator.ACCELERATE;
                }
                if (StringsKt__StringsJVMKt.equals(value, "DECELERATE", true)) {
                    return GXPropInterpolator.DECELERATE;
                }
                if (StringsKt__StringsJVMKt.equals(value, "STANDARD", true)) {
                    return GXPropInterpolator.STANDARD;
                }
                if (StringsKt__StringsJVMKt.equals(value, "ANTICIPATE", true)) {
                    return GXPropInterpolator.ANTICIPATE;
                }
                if (StringsKt__StringsJVMKt.equals(value, "OVERSHOOT", true)) {
                    return GXPropInterpolator.OVERSHOOT;
                }
                if (StringsKt__StringsJVMKt.equals(value, "SPRING", true)) {
                    return GXPropInterpolator.SPRING;
                }
                if (StringsKt__StringsJVMKt.equals(value, "BOUNCE", true)) {
                    return GXPropInterpolator.BOUNCE;
                }
                if (StringsKt__StringsJVMKt.equals(value, "COSINE", true)) {
                    return GXPropInterpolator.COSINE;
                }
                return GXPropInterpolator.STANDARD;
            }
        }
    }

    public final void setOrdering(GXPropOrderingType gXPropOrderingType) {
        Intrinsics.checkNotNullParameter(gXPropOrderingType, "<set-?>");
        this.ordering = gXPropOrderingType;
    }

    /* loaded from: classes42.dex */
    public enum GXPropLoopMode {
        RESET,
        REVERSE;

        public static final Companion Companion = new Companion();

        public static final class Companion {
            public final GXPropLoopMode create(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (StringsKt__StringsJVMKt.equals(data, "'RESET'", true)) {
                    return GXPropLoopMode.RESET;
                }
                if (StringsKt__StringsJVMKt.equals(data, "'REVERSE'", true)) {
                    return GXPropLoopMode.REVERSE;
                }
                return GXPropLoopMode.RESET;
            }
        }
    }

    public enum GXPropOrderingType {
        TOGETHER,
        SEQUENTIALLY;

        public static final Companion Companion = new Companion();

        public static final class Companion {
            public final GXPropOrderingType create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsJVMKt.equals(value, "SEQUENTIALLY", true)) {
                    return GXPropOrderingType.SEQUENTIALLY;
                }
                return GXPropOrderingType.TOGETHER;
            }
        }
    }

    public enum GXPropValueType {
        IntType,
        FloatType,
        ColorType;

        public static final Companion Companion = new Companion();

        public static final class Companion {
            public final GXPropValueType create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int iHashCode = value.hashCode();
                if (iHashCode != -1216325979) {
                    if (iHashCode != -81946127) {
                        if (iHashCode == 1906481816 && value.equals("'floatType'")) {
                            return GXPropValueType.FloatType;
                        }
                        return null;
                    }
                    if (value.equals("'colorType'")) {
                        return GXPropValueType.ColorType;
                    }
                    return null;
                }
                if (value.equals("'intType'")) {
                    return GXPropValueType.IntType;
                }
                return null;
            }
        }
    }

    public static final class Companion {
        public final GXPropAnimationSet create(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray;
            if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("animators")) == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            GXPropAnimationSet gXPropAnimationSet = new GXPropAnimationSet();
            GXExtJsonKt.forEach(jSONArrayOptJSONArray, new ALambdaS933S0100000_49(gXPropAnimationSet, 1));
            String strOptString = jSONObject.optString("ordering", null);
            if (strOptString != null) {
                gXPropAnimationSet.setOrdering(GXPropOrderingType.Companion.create(strOptString));
            }
            return gXPropAnimationSet;
        }
    }

    public enum GXPropName {
        POSITION_X,
        POSITION_Y,
        OPACITY,
        SCALE,
        SCALE_X,
        SCALE_Y,
        ROTATION,
        RENDER_COLOR;

        public static final Companion Companion = new Companion();

        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GXPropName.values().length];
                $EnumSwitchMapping$0 = iArr;
                iArr[GXPropName.POSITION_X.ordinal()] = 1;
                iArr[GXPropName.POSITION_Y.ordinal()] = 2;
                iArr[GXPropName.OPACITY.ordinal()] = 3;
                iArr[GXPropName.SCALE.ordinal()] = 4;
                iArr[GXPropName.SCALE_X.ordinal()] = 5;
                iArr[GXPropName.SCALE_Y.ordinal()] = 6;
                iArr[GXPropName.ROTATION.ordinal()] = 7;
            }
        }

        public static final class Companion {
            public final GXPropName create(String str) {
                if (StringsKt__StringsJVMKt.equals(str, "'positionX'", true)) {
                    return GXPropName.POSITION_X;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'positionY'", true)) {
                    return GXPropName.POSITION_Y;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'opacity'", true)) {
                    return GXPropName.OPACITY;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'scale'", true)) {
                    return GXPropName.SCALE;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'scaleX'", true)) {
                    return GXPropName.SCALE_X;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'scaleY'", true)) {
                    return GXPropName.SCALE_Y;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'rotation'", true)) {
                    return GXPropName.ROTATION;
                }
                if (StringsKt__StringsJVMKt.equals(str, "'renderColor'", true)) {
                    return GXPropName.RENDER_COLOR;
                }
                return null;
            }
        }

        private final void setOpacity(View view, float f) {
            view.setAlpha(f);
        }

        private final void setRotation(View view, float f) {
            view.setRotation(f);
        }

        private final void setScaleX(View view, float f) {
            view.setScaleX(f);
        }

        private final void setScaleY(View view, float f) {
            view.setScaleY(f);
        }

        private final void setPositionX(View view, float f) {
            view.setTranslationX(GXSize.Companion.dpToPx(f));
        }

        private final void setPositionY(View view, float f) {
            view.setTranslationY(GXSize.Companion.dpToPx(f));
        }

        private final void setRenderColor(View view, int i) {
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i);
            } else {
                view.setBackgroundColor(i);
            }
        }

        public final void setColorValue(View targetView, int i) {
            Intrinsics.checkNotNullParameter(targetView, "targetView");
            setRenderColor(targetView, i);
        }

        public final void setValue(View targetView, float f) {
            Intrinsics.checkNotNullParameter(targetView, "targetView");
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    setPositionX(targetView, f);
                    break;
                case 2:
                    setPositionY(targetView, f);
                    break;
                case 3:
                    setOpacity(targetView, f);
                    break;
                case 4:
                    setScaleX(targetView, f);
                    setScaleY(targetView, f);
                    break;
                case 5:
                    setScaleX(targetView, f);
                    break;
                case 6:
                    setScaleY(targetView, f);
                    break;
                case 7:
                    setRotation(targetView, f);
                    break;
            }
        }
    }

    @Override // com.alibaba.gaiax.template.animation.GXIPropAnimation
    public Animator createAnimator(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        AnimatorSet animatorSet = new AnimatorSet();
        int i = WhenMappings.$EnumSwitchMapping$0[this.ordering.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = this.animations.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GXIPropAnimation) it.next()).createAnimator(targetView));
                }
                animatorSet.playSequentially(arrayList);
                return animatorSet;
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = this.animations.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((GXIPropAnimation) it2.next()).createAnimator(targetView));
            }
            animatorSet.playTogether(arrayList2);
        }
        return animatorSet;
    }

    private final void playAnimation(final GXTemplateContext gXTemplateContext, final GXNode gXNode, final View view) {
        AnimatorSet propAnimatorSet;
        if (gXNode.getPropAnimatorSet() == null) {
            Animator animatorCreateAnimator = createAnimator(view);
            if (animatorCreateAnimator != null) {
                gXNode.setPropAnimatorSet((AnimatorSet) animatorCreateAnimator);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.animation.AnimatorSet");
            }
        }
        if (gXNode.isAnimating() || ((propAnimatorSet = gXNode.getPropAnimatorSet()) != null && propAnimatorSet.isRunning())) {
            AnimatorSet propAnimatorSet2 = gXNode.getPropAnimatorSet();
            if (propAnimatorSet2 != null) {
                propAnimatorSet2.cancel();
            }
            gXNode.setAnimating(false);
        }
        AnimatorSet propAnimatorSet3 = gXNode.getPropAnimatorSet();
        if (propAnimatorSet3 != null) {
            propAnimatorSet3.removeAllListeners();
        }
        AnimatorSet propAnimatorSet4 = gXNode.getPropAnimatorSet();
        if (propAnimatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(propAnimatorSet4, new GXDefaultAnimatorListener() { // from class: com.alibaba.gaiax.template.animation.GXPropAnimationSet.playAnimation.1
                public DelegateAnimatorListener _d_p;

                @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    gXNode.setAnimating(false);
                }

                @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    GXIEventListener eventListener;
                    gXNode.setAnimating(false);
                    GXTemplateData templateData = gXTemplateContext.getTemplateData();
                    if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                        GXAnimation gXAnimation = new GXAnimation();
                        gXAnimation.setState("END");
                        gXAnimation.setNodeId(gXNode.getId());
                        gXAnimation.setView(view);
                        eventListener.onAnimationEvent(gXAnimation);
                    }
                }

                @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    GXIEventListener eventListener;
                    GXTemplateData templateData = gXTemplateContext.getTemplateData();
                    if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                        GXAnimation gXAnimation = new GXAnimation();
                        gXAnimation.setState("START");
                        gXAnimation.setNodeId(gXNode.getId());
                        gXAnimation.setView(view);
                        eventListener.onAnimationEvent(gXAnimation);
                    }
                }
            });
        }
        AnimatorSet propAnimatorSet5 = gXNode.getPropAnimatorSet();
        if (propAnimatorSet5 != null) {
            propAnimatorSet5.start();
        }
    }

    @Override // com.alibaba.gaiax.template.animation.GXIAnimation
    public void executeAnimation(GXIExpression gXIExpression, GXIExpression gXIExpression2, GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject gxTemplateData) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
        View view = gxNode.getView();
        if (view != null) {
            playAnimation(gxTemplateContext, gxNode, view);
        }
    }
}
