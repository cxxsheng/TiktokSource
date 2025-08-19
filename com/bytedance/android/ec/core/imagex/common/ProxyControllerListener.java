package com.bytedance.android.ec.core.imagex.common;

import X.C022U;
import X.C022V;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S1200000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS24S1400000_26;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class ProxyControllerListener extends BaseControllerListener<ImageInfo> implements C022U<ControllerListener<? super ImageInfo>> {
    public final /* synthetic */ C022V<ControllerListener<? super ImageInfo>> LIZ;

    @Override // X.C022U
    public final void LIZ(Function1<? super ControllerListener<? super ImageInfo>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.LIZ(block);
    }

    public ProxyControllerListener(ControllerListener<? super ImageInfo> controllerListener) {
        this.LIZ = new C022V<>(controllerListener);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onRelease(String str) {
        LIZ(new ALambdaS88S1000000_37(str, 0));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onControllerStart(ImageRequest imageRequest, long j) {
        LIZ(new ALambdaS61S0100100_37(imageRequest, j, 0));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        LIZ(new ALambdaS162S1100000_37(str, th, 3));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        LIZ(new ALambdaS162S1100000_37(str, obj, 6));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onFailure(String str, Throwable th) {
        LIZ(new ALambdaS162S1100000_37(str, th, 2));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, Object obj) {
        LIZ(new ALambdaS162S1100000_37(str, (ImageInfo) obj, 4));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public void onRelease(String str, ImageRequest imageRequest) {
        LIZ(new ALambdaS162S1100000_37(str, imageRequest, 5));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public void onFailure(String str, ImageRequest imageRequest, Throwable th) {
        LIZ(new ALambdaS118S1200000_37(str, imageRequest, th, 0));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        LIZ(new ALambdaS118S1200000_37(str, imageInfo, animatable, 2));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        LIZ(new ALambdaS118S1200000_37(str, imageInfo, animatable, 1));
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public /* bridge */ /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
        onFinalImageSet(str, imageInfo, animatable, imageRequest, (Map<Object, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map<Object, Object> map) {
        LIZ(new ALambdaS24S1400000_26(str, imageInfo, animatable, imageRequest, map, 0));
    }
}
