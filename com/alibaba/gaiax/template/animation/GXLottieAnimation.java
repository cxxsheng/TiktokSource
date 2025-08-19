package com.alibaba.gaiax.template.animation;

import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.factory.GXExpressionFactory;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public abstract class GXLottieAnimation implements GXIAnimation {
    public static final Companion Companion = new Companion();
    public GXIExpression gxLocalUri;
    public GXIExpression gxRemoteUri;
    public int loopCount;

    @Override // com.alibaba.gaiax.template.animation.GXIAnimation
    public void executeAnimation(GXIExpression gXIExpression, GXIExpression gXIExpression2, GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject gxTemplateData) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
    }

    public final GXIExpression getGxLocalUri() {
        return this.gxLocalUri;
    }

    public final GXIExpression getGxRemoteUri() {
        return this.gxRemoteUri;
    }

    public final int getLoopCount() {
        return this.loopCount;
    }

    public final void setGxLocalUri(GXIExpression gXIExpression) {
        this.gxLocalUri = gXIExpression;
    }

    public final void setGxRemoteUri(GXIExpression gXIExpression) {
        this.gxRemoteUri = gXIExpression;
    }

    public final void setLoopCount(int i) {
        this.loopCount = i;
    }

    public static final class Companion {
        public final GXLottieAnimation create(String str, JSONObject jSONObject) {
            GXRegisterCenter.GXIExtensionLottieAnimation extensionLottieAnimation$GaiaX;
            GXLottieAnimation gXLottieAnimationCreate;
            if (jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("value", null);
            String strOptString2 = jSONObject.optString("url", null);
            if ((strOptString == null && strOptString2 == null) || (extensionLottieAnimation$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionLottieAnimation$GaiaX()) == null || (gXLottieAnimationCreate = extensionLottieAnimation$GaiaX.create()) == null) {
                return null;
            }
            if (strOptString != null) {
                gXLottieAnimationCreate.setGxLocalUri(GXExpressionFactory.INSTANCE.create(str, strOptString));
            }
            if (strOptString2 != null) {
                gXLottieAnimationCreate.setGxRemoteUri(GXExpressionFactory.INSTANCE.create(str, strOptString2));
            }
            if (jSONObject.has("loop") && jSONObject.optBoolean("loop")) {
                gXLottieAnimationCreate.setLoopCount(UserPublishActiveness.INVALID_VALUE);
            } else if (jSONObject.has("loopCount")) {
                gXLottieAnimationCreate.setLoopCount(jSONObject.optInt("loopCount"));
                return gXLottieAnimationCreate;
            }
            return gXLottieAnimationCreate;
        }
    }
}
