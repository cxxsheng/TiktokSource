package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.commonui.feed.DuxStatusEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ExW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C385670ExW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxStatusEnum.values().length];
        try {
            iArr[DuxStatusEnum.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.com175.f.FlexStatusViewKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxStatusEnum.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.l.com175.f.FlexStatusViewKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxStatusEnum.EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.km.l.com175.f.FlexStatusViewKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
