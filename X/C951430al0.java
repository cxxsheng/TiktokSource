package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;

/* renamed from: X.0al0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C951430al0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FontMode.values().length];
        try {
            iArr[FontMode.LargeFont130.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.ex.HpEditPanelBigFontOpt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FontMode.LargeFont115.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.edi.edi9.ex.HpEditPanelBigFontOpt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
