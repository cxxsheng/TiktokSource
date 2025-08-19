package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.task.activation.LuckyActivationState;

/* renamed from: X.12YM, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C12YM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LuckyActivationState.values().length];
        try {
            iArr[LuckyActivationState.NOT_BEGIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaBottomBannerUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LuckyActivationState.BEGIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.LunaBottomBannerUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
