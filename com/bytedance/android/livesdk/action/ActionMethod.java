package com.bytedance.android.livesdk.action;

/* loaded from: classes25.dex */
public @interface ActionMethod {
    ThreadMode thread() default ThreadMode.POSTING;

    String value();
}
