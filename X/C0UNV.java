package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCLifecycle;

/* renamed from: X.0UNV, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StreamVCLifecycle.StreamVCStatus.values().length];
        try {
            iArr[StreamVCLifecycle.StreamVCStatus.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser3.voiceconversion.StreamVCManager$vcLifecycle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StreamVCLifecycle.StreamVCStatus.DESTROY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser3.voiceconversion.StreamVCManager$vcLifecycle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
