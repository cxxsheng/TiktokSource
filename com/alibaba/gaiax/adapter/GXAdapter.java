package com.alibaba.gaiax.adapter;

import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXAdapter implements GXTemplateEngine.GXIAdapter {
    @Override // com.alibaba.gaiax.GXTemplateEngine.GXIAdapter
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GXRegisterCenter companion = GXRegisterCenter.Companion.getInstance();
        companion.registerExtensionLottieAnimation(new GXExtensionLottieAnimation());
        companion.registerExtensionExpression((GXRegisterCenterApi.GXIExtensionExpression) new GXExtensionMultiVersionExpression());
        companion.registerExtensionViewSupport("image", GXAdapterImageView.class);
        companion.registerExtensionViewSupport("lottie", (Function1<? super Context, ? extends View>) new ALambdaS930S0100000_46(context, 0));
        LightenConfig.Builder builderNewBuilder = LightenConfig.newBuilder(context);
        builderNewBuilder.forceInit(true);
        Lighten.init(builderNewBuilder.build());
    }
}
