package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushlib.manager.PushCustomActionManager;

/* renamed from: X.11Jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19524011Jz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PushCustomActionManager.CustomActionPushType.values().length];
        try {
            iArr[PushCustomActionManager.CustomActionPushType.CUSTOM_ACTION_PUSH_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.PushCustomActionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushCustomActionManager.CustomActionPushType.CUSTOM_ACTION_PUSH_OUTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.man.PushCustomActionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushCustomActionManager.CustomActionPushType.CUSTOM_ACTION_PUSH_INNER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.awe.man.PushCustomActionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
