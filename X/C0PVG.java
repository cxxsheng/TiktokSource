package X;

import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PVG, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PVG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMusicControlNode.OperationType.values().length];
        try {
            iArr[IMusicControlNode.OperationType.PAUSE_MUSIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.vie1.KtvRoomSingerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
