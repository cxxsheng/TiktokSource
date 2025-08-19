package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Pu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C663800Pu3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MicSeatScene.values().length];
        try {
            iArr[MicSeatScene.VIDEO_LINK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.emp.MultiLinkEmptyMicSeatBasicLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MicSeatScene.VIDEO_LINK_EQUAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.pla4.com29.lay1.emp.MultiLinkEmptyMicSeatBasicLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
