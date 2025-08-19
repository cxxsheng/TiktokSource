package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;

/* renamed from: X.0GFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C416710GFm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCResourceMapKey.values().length];
        try {
            iArr[AIGCResourceMapKey.LIVE_PHOTOS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCResourceMapKey.COVER_IMAGES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCResourceMapKey.WATERMARK_IMAGES.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCResourceMapKey.VIDEOS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCResourceMapKey.IMAGES.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueServiceImpl$getUpdateTaskListForLivePhoto$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
