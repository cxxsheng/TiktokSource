package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.DyLiteThemeGuideDialogStyle;

/* renamed from: X.0X4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C847090X4u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DyLiteThemeGuideDialogStyle.BtnAction.values().length];
        try {
            iArr[DyLiteThemeGuideDialogStyle.BtnAction.DO_NOTHING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.gu.LightThemeGuideDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DyLiteThemeGuideDialogStyle.BtnAction.GO_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.the.gu.LightThemeGuideDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DyLiteThemeGuideDialogStyle.BtnAction.GO_LIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.the.gu.LightThemeGuideDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DyLiteThemeGuideDialogStyle.BtnAction.JUMP_SETTING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set.the.gu.LightThemeGuideDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
