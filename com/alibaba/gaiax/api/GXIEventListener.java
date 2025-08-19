package com.alibaba.gaiax.api;

import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public interface GXIEventListener {

    public static final class DefaultImpls {
        public static void onAnimationEvent(GXIEventListener gXIEventListener, GXAnimation gxAnimation) {
            Intrinsics.checkNotNullParameter(gxAnimation, "gxAnimation");
        }

        public static void onGestureEvent(GXIEventListener gXIEventListener, GXGesture gxGesture) {
            Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
        }

        public static void onScrollEvent(GXIEventListener gXIEventListener, GXScroll gxScroll) {
            Intrinsics.checkNotNullParameter(gxScroll, "gxScroll");
        }
    }

    void onAnimationEvent(GXAnimation gXAnimation);

    void onGestureEvent(GXGesture gXGesture);

    void onScrollEvent(GXScroll gXScroll);
}
