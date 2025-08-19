package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper;

/* renamed from: X.1BIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2206931BIy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.values().length];
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.RIGHT_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.LEFT_CARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.RIGHT_TITLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.LEFT_TITLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.BUTTON.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.LEFT_CONFIG_BUTTON.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.RIGHT_CONFIG_BUTTON.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.c2.h.C2PreviewHorizontalLayoutHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
