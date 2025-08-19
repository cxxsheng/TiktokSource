package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0uWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1711250uWW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SpeakPermissionMode.values().length];
        try {
            iArr[SpeakPermissionMode.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupSpeakPermissionBlock$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SpeakPermissionMode.OWNER_AND_MANAGER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupSpeakPermissionBlock$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SpeakPermissionMode.OWNER_AND_OTHERS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupSpeakPermissionBlock$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
