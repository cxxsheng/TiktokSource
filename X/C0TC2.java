package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;

/* renamed from: X.0TC2, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0TC2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QuickStoryPublishScene.values().length];
        try {
            iArr[QuickStoryPublishScene.PUBLISH_BOTTOM_BAR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.pu.BottomBarPublishStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QuickStoryPublishScene.PREVIEW_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.cam1.pu.BottomBarPublishStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
