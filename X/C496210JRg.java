package X;

import com.bytedance.bdp.appbase.service.protocol.external.entity.LaunchAppError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C496210JRg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LaunchAppError.values().length];
        try {
            iArr[LaunchAppError.USER_CANCEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.ext15.LaunchAppHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LaunchAppError.NEED_UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.cp.im.ha.ext15.LaunchAppHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
