package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0r7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1580700r7x {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChannelLinkStateEvent.values().length];
        try {
            iArr[ChannelLinkStateEvent.AudioSwitchOff.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.lin.ChatChannelLinkServiceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChannelLinkStateEvent.RoomEnd.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.cha71.lin.ChatChannelLinkServiceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
