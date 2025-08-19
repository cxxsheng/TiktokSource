package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.CallbackType;

/* renamed from: X.0UJV, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CallbackType.values().length];
        try {
            iArr[CallbackType.UI_THREAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.api.PlayerCallbackKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CallbackType.SELF_THREAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.sd.api.PlayerCallbackKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CallbackType.SUB_THREAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pl.sd.api.PlayerCallbackKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
