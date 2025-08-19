package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType;

/* renamed from: X.0RiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C707410RiC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DefaultSelectType.values().length];
        try {
            iArr[DefaultSelectType.DEFAULT_SELECT_TYPE_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.re.pro13.DefaultSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DefaultSelectType.DEFAULT_SELECT_TYPE_BY_INSERT_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.sli9.re.pro13.DefaultSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DefaultSelectType.DEFAULT_SELECT_TYPE_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.sli9.re.pro13.DefaultSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DefaultSelectType.DEFAULT_SELECT_TYPE_BY_AIGC_UGC_FUSION_INSERT_CONFIG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.ef.sli9.re.pro13.DefaultSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
