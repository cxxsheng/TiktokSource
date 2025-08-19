package X;

import com.bytedance.android.livehostapi.business.depend.elder.LiveElderModeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.15ES, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C15ES {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveElderModeConfig.FontScale.values().length];
        try {
            iArr[LiveElderModeConfig.FontScale.FONT_SCALE_NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fon.LargeFontHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveElderModeConfig.FontScale.FONT_SCALE_LARGE_115.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.fon.LargeFontHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveElderModeConfig.FontScale.FONT_SCALE_LARGE_125.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.fon.LargeFontHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
