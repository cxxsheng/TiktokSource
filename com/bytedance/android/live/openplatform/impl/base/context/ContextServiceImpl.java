package com.bytedance.android.live.openplatform.impl.base.context;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes25.dex */
public @interface ContextServiceImpl {
    String audienceService() default "";

    String liveAnchorService() default "";

    String previewAnchorService() default "";
}
