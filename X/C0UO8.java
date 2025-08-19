package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData;

/* renamed from: X.0UO8, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UO8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BulletContainerWithData.UpdateDataType.values().length];
        try {
            iArr[BulletContainerWithData.UpdateDataType.FOLLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.dat.BulletContainerWithData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletContainerWithData.UpdateDataType.DIGG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.dat.BulletContainerWithData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletContainerWithData.UpdateDataType.COMMENT_DIGG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.dat.BulletContainerWithData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
