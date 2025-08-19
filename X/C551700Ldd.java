package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.IMBottomOperationType;

/* renamed from: X.0Ldd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C551700Ldd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMBottomOperationType.values().length];
        try {
            iArr[IMBottomOperationType.CHANGE_PICTURE_AGAIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.ope3.IMBottomOperationCreationWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMBottomOperationType.VIDEO_PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.bo.ope3.IMBottomOperationCreationWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
