package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.basic.UpdateType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ye2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1869670ye2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UpdateType.values().length];
        try {
            iArr[UpdateType.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.h.UpdateAction2VMFunctions$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateType.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.h.UpdateAction2VMFunctions$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateType.UPDATE_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.tempo2.h.UpdateAction2VMFunctions$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateType.UPDATE_PROPS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.tempo2.h.UpdateAction2VMFunctions$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateType.UPDATE_DATA_AND_PROPS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lo.tempo2.h.UpdateAction2VMFunctions$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
