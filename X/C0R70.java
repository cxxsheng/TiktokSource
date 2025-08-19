package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VETouchPointer;

/* renamed from: X.0R70, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0R70 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VETouchPointer.TouchEvent.values().length];
        try {
            iArr[VETouchPointer.TouchEvent.BEGAN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.rec1.bizapi.BizApiEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VETouchPointer.TouchEvent.MOVED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.cam5.cam1.rec1.bizapi.BizApiEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VETouchPointer.TouchEvent.STATIONARY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.cam5.cam1.rec1.bizapi.BizApiEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VETouchPointer.TouchEvent.ENDED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cre.cam5.cam1.rec1.bizapi.BizApiEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VETouchPointer.TouchEvent.CANCELED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.cre.cam5.cam1.rec1.bizapi.BizApiEffectController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
