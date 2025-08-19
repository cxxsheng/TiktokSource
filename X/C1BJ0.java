package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalLayoutHelper;

/* renamed from: X.1BJ0, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1BJ0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.values().length];
        try {
            iArr[C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.TOP_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.h.C2PreviewVerticalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.BOTTOM_CARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2.h.C2PreviewVerticalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.TITLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2.h.C2PreviewVerticalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.CONFIG_BUTTON.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.c2.h.C2PreviewVerticalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.BUTTON.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.c2.h.C2PreviewVerticalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
