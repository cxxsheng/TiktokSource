package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushapi.PermissionScene;

/* renamed from: X.15EQ, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C15EQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PermissionScene.values().length];
        LIZ = iArr;
        try {
            iArr[PermissionScene.SCENE_ENTER_SETTINGS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.NoticeSettingManagerFragmentV4$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PermissionScene.SCENE_PUSH_SETTINGS_BANNER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ser6.ui.NoticeSettingManagerFragmentV4$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PermissionScene.SCENE_PUSH_SETTINGS_POPUP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.ser6.ui.NoticeSettingManagerFragmentV4$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
