package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.ui.DualCameraMediaType;

/* renamed from: X.0UfL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C782080UfL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DualCameraMediaType.values().length];
        try {
            iArr[DualCameraMediaType.Photo.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.dou6.re.mod.ut.DualCameraFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
