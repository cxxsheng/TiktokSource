package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopParamsType;

/* renamed from: X.0UL4, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UL4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PinTopParamsType.values().length];
        try {
            iArr[PinTopParamsType.CUSTOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.pin14.MFPinTopComponent$tryShowPinTopComponentInternal$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PinTopParamsType.COMMON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.edi.pin14.MFPinTopComponent$tryShowPinTopComponentInternal$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
