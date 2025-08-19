package com.bytedance.android.horizon.ui;

/* loaded from: classes28.dex */
public interface ScrollInterceptor {
    boolean forbidScrollHorizontally();

    boolean interceptLastSlideLeft();

    boolean interceptSlideLeft();

    boolean interceptSlideRight();

    boolean notInterceptFromActionDown();

    void onInterceptLastSlideLeft();

    void onInterceptSlideLeft();

    void onInterceptSlideRight();
}
