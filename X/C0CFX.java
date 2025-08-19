package X;

import com.bytedance.android.live.liveinteract.linkbase.api.MediaOperation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CFX, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CFX {
    public static final /* synthetic */ int LIZ = 0;

    static {
        MediaOperation.Action.values();
        try {
            MediaOperation.Action.CLOSE.ordinal();
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.mul3.voi1.im.w.MultiLinkVoiceChatRoomAnchorWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            MediaOperation.Action.OPEN.ordinal();
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.mul3.voi1.im.w.MultiLinkVoiceChatRoomAnchorWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
