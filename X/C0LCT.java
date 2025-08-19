package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.PrivateStatus;

/* renamed from: X.0LCT, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LCT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivateStatus.values().length];
        try {
            iArr[PrivateStatus.Public.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.InfiniShareHelperKt$setPublishPermission$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateStatus.Private.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.sha.ha.InfiniShareHelperKt$setPublishPermission$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateStatus.Friends.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.sha.ha.InfiniShareHelperKt$setPublishPermission$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
