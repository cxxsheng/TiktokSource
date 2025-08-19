package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat;

/* renamed from: X.0UOD, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UOD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BulletContainerWithDataCompat.UpdateDataType.values().length];
        try {
            iArr[BulletContainerWithDataCompat.UpdateDataType.FOLLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.abi.com.preserve_data.BulletContainerWithDataCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletContainerWithDataCompat.UpdateDataType.RENDER_FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.dy.abi.com.preserve_data.BulletContainerWithDataCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletContainerWithDataCompat.UpdateDataType.AI_STREAM_FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.dy.abi.com.preserve_data.BulletContainerWithDataCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletContainerWithDataCompat.UpdateDataType.DIGG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.dy.abi.com.preserve_data.BulletContainerWithDataCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletContainerWithDataCompat.UpdateDataType.COMMENT_DIGG.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.dy.abi.com.preserve_data.BulletContainerWithDataCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
