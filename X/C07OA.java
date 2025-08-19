package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07OA, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07OA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PaidSceneEnum.values().length];
        try {
            iArr[PaidSceneEnum.PAID_PRIVILEGE_CAMERA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.log.PrivilegeTeaLogAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PaidSceneEnum.PAID_PRIVILEGE_CLARITY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.pai.abl.log.PrivilegeTeaLogAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
