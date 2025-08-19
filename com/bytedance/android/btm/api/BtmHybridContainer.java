package com.bytedance.android.btm.api;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.CLASS, AnnotationTarget.VALUE_PARAMETER})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes17.dex */
public @interface BtmHybridContainer {
}
