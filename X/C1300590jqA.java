package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.msgcenter.interfaces.ReleaseScene;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1300590jqA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReleaseScene.values().length];
        try {
            iArr[ReleaseScene.EXIT_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.msg18.MsgCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReleaseScene.DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.l.msg18.MsgCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
