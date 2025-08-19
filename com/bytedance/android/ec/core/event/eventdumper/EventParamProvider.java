package com.bytedance.android.ec.core.event.eventdumper;

/* loaded from: classes53.dex */
public @interface EventParamProvider {
    String[] targetEvent() default {};

    String value();
}
