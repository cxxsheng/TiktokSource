package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService;

/* renamed from: X.0w8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1773080w8F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMomentPrivacyPermissionService.MomentPermissionScene.values().length];
        try {
            iArr[IMomentPrivacyPermissionService.MomentPermissionScene.SET_MOMENT_SAVE_LOCAL_BY_AUTO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.imp3.MomentPrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMomentPrivacyPermissionService.MomentPermissionScene.API_34_STORAGE_IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.imp3.MomentPrivacyPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
