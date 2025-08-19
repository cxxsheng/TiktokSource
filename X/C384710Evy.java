package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.service.PlatformEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Evy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C384710Evy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlatformEnum.values().length];
        try {
            iArr[PlatformEnum.OpenHarmony.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.uti.LiveKMPWrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlatformEnum.Android.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.l.uti.LiveKMPWrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
