package X;

import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.linkbase.api.MediaOperation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CFW, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CFW {
    public static final /* synthetic */ int[] LIZ;

    static {
        MediaOperation.Type.values();
        try {
            MediaOperation.Type.CAMERA.ordinal();
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            MediaOperation.Type.MIC.ordinal();
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        MediaOperation.Action.values();
        try {
            MediaOperation.Action.OPEN.ordinal();
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            MediaOperation.Action.CLOSE.ordinal();
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr = new int[VideoShowMode.values().length];
        try {
            iArr[VideoShowMode.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoShowMode.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoShowMode.DIGIT_AVATAR.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.l.liv1.vid5.MultiLinkVideoTalkRoomGuestWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
