package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopParamsType;

/* renamed from: X.0UL5, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UL5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PinTopParamsType.values().length];
        try {
            iArr[PinTopParamsType.COMMON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.pin14.con1.v2.TabConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PinTopParamsType.CUSTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.edi.pin14.con1.v2.TabConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
