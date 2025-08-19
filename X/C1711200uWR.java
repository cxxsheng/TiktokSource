package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0uWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1711200uWR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SpeakPermissionMode.values().length];
        try {
            iArr[SpeakPermissionMode.OWNER_AND_MANAGER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.dra6.entrances.sil.SilentServiceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SpeakPermissionMode.OWNER_AND_OTHERS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.inp.dra6.entrances.sil.SilentServiceManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
