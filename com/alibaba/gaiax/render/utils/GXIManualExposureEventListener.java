package com.alibaba.gaiax.render.utils;

import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public interface GXIManualExposureEventListener extends GXIEventListener {

    public static final class DefaultImpls {
        public static void onAnimationEvent(GXIManualExposureEventListener gXIManualExposureEventListener, GXAnimation gxAnimation) {
            Intrinsics.checkNotNullParameter(gxAnimation, "gxAnimation");
            GXIEventListener.DefaultImpls.onAnimationEvent(gXIManualExposureEventListener, gxAnimation);
        }

        public static void onGestureEvent(GXIManualExposureEventListener gXIManualExposureEventListener, GXGesture gxGesture) {
            Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
            GXIEventListener.DefaultImpls.onGestureEvent(gXIManualExposureEventListener, gxGesture);
        }

        public static void onScrollEvent(GXIManualExposureEventListener gXIManualExposureEventListener, GXScroll gxScroll) {
            Intrinsics.checkNotNullParameter(gxScroll, "gxScroll");
            GXIEventListener.DefaultImpls.onScrollEvent(gXIManualExposureEventListener, gxScroll);
        }
    }
}
