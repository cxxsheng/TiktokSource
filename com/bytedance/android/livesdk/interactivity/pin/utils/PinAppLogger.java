package com.bytedance.android.livesdk.interactivity.pin.utils;

import X.C1577000r1z;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS19S2000000_5;
import kotlin.jvm.internal.ALambdaS3S1000100_5;
import kotlin.jvm.internal.ALambdaS4S1010000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PinAppLogger extends C1577000r1z {
    public static final PinAppLogger LIZ = new PinAppLogger();

    @JvmStatic
    public static final void LIZJ(String audienceId, boolean z) {
        Intrinsics.checkNotNullParameter(audienceId, "audienceId");
        PinAppLogger pinAppLogger = LIZ;
        ALambdaS4S1010000_5 aLambdaS4S1010000_5 = new ALambdaS4S1010000_5(z, audienceId, 4);
        pinAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_anchor_audience_link_popup_click", aLambdaS4S1010000_5);
    }

    @JvmStatic
    public static final void LIZLLL(String audienceId, boolean z) {
        Intrinsics.checkNotNullParameter(audienceId, "audienceId");
        PinAppLogger pinAppLogger = LIZ;
        ALambdaS4S1010000_5 aLambdaS4S1010000_5 = new ALambdaS4S1010000_5(z, audienceId, 5);
        pinAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_anchor_audience_link_popup_show", aLambdaS4S1010000_5);
    }

    @JvmStatic
    public static final void LJ(long j, String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PinAppLogger pinAppLogger = LIZ;
        ALambdaS3S1000100_5 aLambdaS3S1000100_5 = new ALambdaS3S1000100_5(actionType, j, 1);
        pinAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_anchor_comment_popup_click", aLambdaS3S1000100_5);
    }

    @JvmStatic
    public static final void LJFF(String videoId, String userType) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(userType, "userType");
        PinAppLogger pinAppLogger = LIZ;
        ALambdaS19S2000000_5 aLambdaS19S2000000_5 = new ALambdaS19S2000000_5(videoId, userType, 1);
        pinAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_video_comment_pin_click", aLambdaS19S2000000_5);
    }

    @JvmStatic
    public static final void LJI(String videoId, String userType) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(userType, "userType");
        PinAppLogger pinAppLogger = LIZ;
        ALambdaS19S2000000_5 aLambdaS19S2000000_5 = new ALambdaS19S2000000_5(videoId, userType, 2);
        pinAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_video_comment_pin_show", aLambdaS19S2000000_5);
    }
}
