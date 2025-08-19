package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.preview.RenderInfoStrategyConfigV2;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;

/* renamed from: X.0Twu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C767490Twu {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[InfiniWindowsPreviewApi.LoopMode.values().length];
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.SINGLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.VIEWPAGER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.BEATS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniWindowsPreviewApi.LoopMode.LOOP_NONE_AND_PLAY_ONCE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[NLEPlayerState.values().length];
        try {
            iArr2[NLEPlayerState.STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NLEPlayerState.PAUSED.ordinal()] = 2;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NLEPlayerState.SEEKING.ordinal()] = 3;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[InfiniWindowsPreviewApi.SwitchToModel.values().length];
        try {
            iArr3[InfiniWindowsPreviewApi.SwitchToModel.ASYNC.ordinal()] = 1;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[InfiniWindowsPreviewApi.SwitchToModel.SYNC.ordinal()] = 2;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[RenderInfoStrategyConfigV2.values().length];
        try {
            iArr4[RenderInfoStrategyConfigV2.IMAGE_PIXEL_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[RenderInfoStrategyConfigV2.COVER_EDIT_UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[RenderInfoStrategyConfigV2.NOTE_STRUCT_UPDATE.ordinal()] = 3;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[RenderInfoStrategyConfigV2.NOTE_3_4_4_3.ordinal()] = 4;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[RenderInfoStrategyConfigV2.PREVIEW_SIZE.ordinal()] = 5;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[RenderInfoStrategyConfigV2.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.t.inf.co.wi.InfiniWindowsPreviewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
    }
}
