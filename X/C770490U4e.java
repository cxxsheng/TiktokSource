package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.PublishThumbImagesGuidePopupWindow;

/* renamed from: X.0U4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C770490U4e {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishThumbImagesGuidePopupWindow.TrianglePosition.values().length];
        try {
            iArr[PublishThumbImagesGuidePopupWindow.TrianglePosition.LEFT_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ima23.thu1.PublishThumbImagesGuidePopupWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishThumbImagesGuidePopupWindow.TrianglePosition.CENTER_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.ima23.thu1.PublishThumbImagesGuidePopupWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishThumbImagesGuidePopupWindow.TrianglePosition.CENTER_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.ima23.thu1.PublishThumbImagesGuidePopupWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
