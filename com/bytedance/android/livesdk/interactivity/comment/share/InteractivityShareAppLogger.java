package com.bytedance.android.livesdk.interactivity.comment.share;

import X.C1428380nAH;
import X.C1577000r1z;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InteractivityShareAppLogger extends C1577000r1z {
    public static final InteractivityShareAppLogger LIZ = new InteractivityShareAppLogger();

    @JvmStatic
    public static final void LIZJ(C1428380nAH shareContent) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        InteractivityShareAppLogger interactivityShareAppLogger = LIZ;
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(shareContent, 1121);
        interactivityShareAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_audience_live_message", aLambdaS914S0100000_30);
    }
}
