package X;

import com.bytedance.android.xr.business.newlivecore.rtc.legacy.RTCChannelState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P07, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P07 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RTCChannelState.ChannelState.values().length];
        LIZ = iArr;
        try {
            iArr[RTCChannelState.ChannelState.CHANNEL_STATE_JOIN_CHANNEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.rt.leg.RTCChannelState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RTCChannelState.ChannelState.CHANNEL_STATE_JOIN_CHANNEL_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.new6.rt.leg.RTCChannelState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RTCChannelState.ChannelState.CHANNEL_STATE_LEAVE_CHANNEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.new6.rt.leg.RTCChannelState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RTCChannelState.ChannelState.CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.x.bu.new6.rt.leg.RTCChannelState$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
