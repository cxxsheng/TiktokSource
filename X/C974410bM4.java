package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C974410bM4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreloadTriggerType.values().length];
        try {
            iArr[PreloadTriggerType.APP_COLD_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.pre1.pre1.PreloadStrategyFactory$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadTriggerType.ENTER_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bas2.pre1.pre1.PreloadStrategyFactory$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadTriggerType.BUTTON_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.bas2.pre1.pre1.PreloadStrategyFactory$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
