package com.bytedance.android.live.broadcastgame.opengame.service.base;

import X.C1472100oIn;
import X.InterfaceC1466690oA4;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes25.dex */
public @interface PluginServiceImpl {
    Class<? extends InterfaceC1466690oA4> anchorService() default C1472100oIn.class;

    Class<? extends InterfaceC1466690oA4> audienceService() default C1472100oIn.class;
}
