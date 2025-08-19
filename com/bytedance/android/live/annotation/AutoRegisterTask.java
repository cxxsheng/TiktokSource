package com.bytedance.android.live.annotation;

import com.bytedance.android.live.initialize.WTOThreadType;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes49.dex */
public @interface AutoRegisterTask {
    boolean lockPeriod() default true;

    String name();

    WTOThreadType threadType() default WTOThreadType.WorkerThread;
}
