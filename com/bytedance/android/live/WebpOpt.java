package com.bytedance.android.live;

import X.InterfaceC1877650yqu;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imageformat.ImageFormat;

/* loaded from: classes32.dex */
public class WebpOpt {
    public static void enableDropFrameScheduler(AnimatedDrawable2 animatedDrawable2) {
        animatedDrawable2.setPrivateFrameSchedulerFactory(new InterfaceC1877650yqu() { // from class: X.0yqv
            @Override // X.InterfaceC1877650yqu
            public final InterfaceC1890990zCQ LIZ(AnimationBackend animationBackend, Object obj, int i, ImageFormat imageFormat) {
                return new C1890170zB6(animationBackend);
            }
        });
    }
}
