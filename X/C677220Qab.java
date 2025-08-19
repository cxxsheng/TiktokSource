package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEventTraceType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Qab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C677220Qab {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NLEEventTraceType.values().length];
        try {
            iArr[NLEEventTraceType.DURATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.tas.sin3.InfiniSingleVideoCompileTask$initInfoCallBackV2$mInfoCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEEventTraceType.TIMESTAMP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wa.inf.tas.sin3.InfiniSingleVideoCompileTask$initInfoCallBackV2$mInfoCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEEventTraceType.CUSTOM_INT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.wa.inf.tas.sin3.InfiniSingleVideoCompileTask$initInfoCallBackV2$mInfoCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEEventTraceType.CUSTOM_DOUBLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.wa.inf.tas.sin3.InfiniSingleVideoCompileTask$initInfoCallBackV2$mInfoCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLEEventTraceType.CUSTOM_STRING.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.wa.inf.tas.sin3.InfiniSingleVideoCompileTask$initInfoCallBackV2$mInfoCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
