package com.alibaba.gaiax.template.animation;

import android.view.View;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.view.GXViewExtKt;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.factory.GXExpressionFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXAnimationBinding {
    public static final Companion Companion = new Companion();
    public final GXIAnimation gxAnimation;
    public final GXIExpression gxAnimationExpression;
    public final GXIExpression gxState;
    public final boolean trigger;
    public final String type;

    public final GXIAnimation getGxAnimation() {
        return this.gxAnimation;
    }

    public final GXIExpression getGxAnimationExpression() {
        return this.gxAnimationExpression;
    }

    public final GXIExpression getGxState() {
        return this.gxState;
    }

    public final boolean getTrigger() {
        return this.trigger;
    }

    public final String getType() {
        return this.type;
    }

    public static final class Companion {
        public final GXAnimationBinding create(String str, JSONObject data) {
            GXIExpression gXIExpressionCreate;
            Intrinsics.checkNotNullParameter(data, "data");
            String strOptString = data.optString("type", null);
            if (strOptString != null) {
                boolean zOptBoolean = data.optBoolean("trigger");
                if (data.has("state")) {
                    gXIExpressionCreate = GXExpressionFactory.INSTANCE.create(str, data.optString("state", null));
                } else {
                    gXIExpressionCreate = null;
                }
                GXIExpression gXIExpressionCreate2 = GXExpressionFactory.INSTANCE.create(str, data);
                if (StringsKt__StringsJVMKt.equals(strOptString, "'LOTTIE'", true)) {
                    JSONObject jSONObjectOptJSONObject = data.optJSONObject("lottieAnimator");
                    if (jSONObjectOptJSONObject != null) {
                        data = jSONObjectOptJSONObject;
                    }
                    GXLottieAnimation gXLottieAnimationCreate = GXLottieAnimation.Companion.create(str, data);
                    if (gXLottieAnimationCreate == null) {
                        return null;
                    }
                    return new GXAnimationBinding(strOptString, zOptBoolean, gXIExpressionCreate, gXLottieAnimationCreate, gXIExpressionCreate2);
                }
                if (StringsKt__StringsJVMKt.equals(strOptString, "'PROP'", true)) {
                    GXPropAnimationSet gXPropAnimationSetCreate = GXPropAnimationSet.Companion.create(data.optJSONObject("propAnimatorSet"));
                    if (gXPropAnimationSetCreate != null) {
                        return new GXAnimationBinding(strOptString, zOptBoolean, gXIExpressionCreate, gXPropAnimationSetCreate, gXIExpressionCreate2);
                    }
                }
            }
            return null;
        }
    }

    public final void executeAnimation(GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject gxTemplateData) {
        Object objValue;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
        View view = gxNode.getView();
        if (view != null) {
            GXViewExtKt.resetPropAnimation(view);
        }
        GXIExpression gXIExpression = this.gxState;
        if (gXIExpression != null) {
            objValue = gXIExpression.value(gxTemplateData);
        } else {
            objValue = null;
        }
        if (this.trigger && Intrinsics.areEqual(GXExpressionFactory.INSTANCE.isTrue(gxTemplateContext.getTemplateInfo().getExpVersion(), objValue), Boolean.TRUE)) {
            this.gxAnimation.executeAnimation(this.gxState, this.gxAnimationExpression, gxTemplateContext, gxNode, gxTemplateData);
        } else {
            if (this.trigger) {
                return;
            }
            this.gxAnimation.executeAnimation(this.gxState, this.gxAnimationExpression, gxTemplateContext, gxNode, gxTemplateData);
        }
    }

    public GXAnimationBinding(String type, boolean z, GXIExpression gXIExpression, GXIAnimation gxAnimation, GXIExpression gXIExpression2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(gxAnimation, "gxAnimation");
        this.type = type;
        this.trigger = z;
        this.gxState = gXIExpression;
        this.gxAnimation = gxAnimation;
        this.gxAnimationExpression = gXIExpression2;
    }
}
