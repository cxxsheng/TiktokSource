package com.bytedance.android.btm.api;

import kotlin.Deprecated;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Deprecated(message = "use registerPageClass/registerPageInstance instead.")
@Target(allowedTargets = {AnnotationTarget.CLASS, AnnotationTarget.VALUE_PARAMETER})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes44.dex */
public @interface BtmPage {
    boolean auto() default true;

    boolean singleton() default false;

    String value() default "";
}
