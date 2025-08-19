package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.PublishThumbImagesGuidePopupWindow;

/* renamed from: X.0U4X, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0U4X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishThumbImagesGuidePopupWindow.WindowPosition.values().length];
        try {
            iArr[PublishThumbImagesGuidePopupWindow.WindowPosition.CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ima23.thu1.PublishThumbImagesGuidePopupWindow$getPopupWindowAndShow$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishThumbImagesGuidePopupWindow.WindowPosition.CENTER_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.ima23.thu1.PublishThumbImagesGuidePopupWindow$getPopupWindowAndShow$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishThumbImagesGuidePopupWindow.WindowPosition.CENTER_DOWN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.ima23.thu1.PublishThumbImagesGuidePopupWindow$getPopupWindowAndShow$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
