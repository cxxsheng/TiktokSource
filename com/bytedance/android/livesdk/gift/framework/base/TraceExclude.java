package com.bytedance.android.livesdk.gift.framework.base;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.FIELD, AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface TraceExclude {
}
