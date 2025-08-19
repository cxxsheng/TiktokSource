package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.luna.DirectlyGuideState;

/* renamed from: X.0lRP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1362120lRP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DirectlyGuideState.values().length];
        try {
            iArr[DirectlyGuideState.DISABLE_AND_CHECKED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.BaseGuideUseLunaNewStyleDialog$initRadioButton$setCheckMarkIconFunction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectlyGuideState.ENABLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.BaseGuideUseLunaNewStyleDialog$initRadioButton$setCheckMarkIconFunction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectlyGuideState.UNUSED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.lun.BaseGuideUseLunaNewStyleDialog$initRadioButton$setCheckMarkIconFunction$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
