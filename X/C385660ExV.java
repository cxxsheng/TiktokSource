package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ExV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C385660ExV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxListFooterStatusEnum.values().length];
        try {
            iArr[DuxListFooterStatusEnum.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.com175.f.DuxListFooterLayoutKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxListFooterStatusEnum.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.l.com175.f.DuxListFooterLayoutKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxListFooterStatusEnum.COMPLETE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.km.l.com175.f.DuxListFooterLayoutKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxListFooterStatusEnum.HAS_MORE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.km.l.com175.f.DuxListFooterLayoutKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
