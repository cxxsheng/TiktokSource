package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowDirection;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogType;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.adapter.PadDialogTopTitleLocation;

/* renamed from: X.0UHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773890UHg {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[PadBubbleDialogArrowDirection.values().length];
        try {
            iArr[PadBubbleDialogArrowDirection.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadBubbleDialogArrowDirection.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadBubbleDialogArrowDirection.TOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadBubbleDialogArrowDirection.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        PadDialogTopTitleLocation.values();
        try {
            PadDialogTopTitleLocation.CENTER.ordinal();
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            PadDialogTopTitleLocation.START.ordinal();
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            PadDialogTopTitleLocation.END.ordinal();
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[PadBubbleDialogType.values().length];
        try {
            iArr2[PadBubbleDialogType.SIMPLE.ordinal()] = 1;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PadBubbleDialogType.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.pad.com.cus5.di.uti.PadDialogAdaptController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
