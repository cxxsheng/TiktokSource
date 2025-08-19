package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.preview.RenderInfoStrategyConfigV2;

/* renamed from: X.0Twt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C767480Twt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RenderInfoStrategyConfigV2.values().length];
        try {
            iArr[RenderInfoStrategyConfigV2.IMAGE_PIXEL_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.pre2.RenderInfoStrategiesKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderInfoStrategyConfigV2.COVER_EDIT_UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.co.pre2.RenderInfoStrategiesKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderInfoStrategyConfigV2.NOTE_STRUCT_UPDATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.co.pre2.RenderInfoStrategiesKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderInfoStrategyConfigV2.NOTE_3_4_4_3.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.co.pre2.RenderInfoStrategiesKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderInfoStrategyConfigV2.PREVIEW_SIZE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.co.pre2.RenderInfoStrategiesKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RenderInfoStrategyConfigV2.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.co.pre2.RenderInfoStrategiesKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
