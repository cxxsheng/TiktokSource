package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.BidSource;
import com.bytedance.salamander.anniex.ClientComponent;
import com.bytedance.salamander.anniex.ContainerName;
import com.bytedance.salamander.anniex.ContainerType;
import com.bytedance.salamander.anniex.CoreViewType;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.bytedance.salamander.anniex.SLEndToEndErrorCode;
import com.bytedance.salamander.anniex.SLEndToEndStage;
import com.bytedance.salamander.anniex.SLEndToEndStatus;
import com.bytedance.salamander.anniex.SLEventType;
import com.bytedance.salamander.anniex.TemplateResType;
import com.bytedance.salamander.anniex.ViewType;
import com.bytedance.salamander.anniex.WebviewType;

/* renamed from: X.1HvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2377511HvO {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;
    public static final /* synthetic */ int[] LJ;
    public static final /* synthetic */ int[] LJFF;
    public static final /* synthetic */ int[] LJI;
    public static final /* synthetic */ int[] LJII;
    public static final /* synthetic */ int[] LJIIIIZZ;
    public static final /* synthetic */ int[] LJIIIZ;
    public static final /* synthetic */ int[] LJIIJ;
    public static final /* synthetic */ int[] LJIIJJI;
    public static final /* synthetic */ int[] LJIIL;

    static {
        int[] iArr = new int[WebviewType.values().length];
        try {
            iArr[WebviewType.TTWebView.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WebviewType.System.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WebviewType.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[ContainerType.values().length];
        try {
            iArr2[ContainerType.Lynx.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ContainerType.Web.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ContainerType.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[ContainerName.values().length];
        try {
            iArr3[ContainerName.AnnieX.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[TemplateResType.values().length];
        try {
            iArr4[TemplateResType.BuiltIn.ordinal()] = 1;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.CDN.ordinal()] = 2;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.CDNCache.ordinal()] = 3;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.Gecko.ordinal()] = 4;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.GeckoUpdate.ordinal()] = 5;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.Offline.ordinal()] = 6;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.TemplateBundle.ordinal()] = 7;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.BinaryData.ordinal()] = 8;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[TemplateResType.Unknown.ordinal()] = 9;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
        int[] iArr5 = new int[ViewType.values().length];
        try {
            iArr5[ViewType.Page.ordinal()] = 1;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr5[ViewType.Popup.ordinal()] = 2;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr5[ViewType.Card.ordinal()] = 3;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJ = iArr5;
        int[] iArr6 = new int[CoreViewType.values().length];
        try {
            iArr6[CoreViewType.AnnieXCard.ordinal()] = 1;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr6[CoreViewType.BulletCard.ordinal()] = 2;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr6[CoreViewType.BDXView.ordinal()] = 3;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJFF = iArr6;
        int[] iArr7 = new int[ClientComponent.values().length];
        try {
            iArr7[ClientComponent.View.ordinal()] = 1;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr7[ClientComponent.Activity.ordinal()] = 2;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr7[ClientComponent.DialogFragment.ordinal()] = 3;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr7[ClientComponent.Fragment.ordinal()] = 4;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJI = iArr7;
        int[] iArr8 = new int[BidSource.values().length];
        try {
            iArr8[BidSource.Default.ordinal()] = 1;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr8[BidSource.Schema.ordinal()] = 2;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJII = iArr8;
        int[] iArr9 = new int[SLEndToEndStage.values().length];
        try {
            iArr9[SLEndToEndStage.Begin.ordinal()] = 1;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadContainerFail.ordinal()] = 2;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadTemplateStart.ordinal()] = 3;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadTemplateFail.ordinal()] = 4;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadTemplateEnd.ordinal()] = 5;
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadEngineFail.ordinal()] = 6;
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadFail.ordinal()] = 7;
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.LoadSuccess.ordinal()] = 8;
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr9[SLEndToEndStage.DataUpdate.ordinal()] = 9;
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJIIIIZZ = iArr9;
        int[] iArr10 = new int[SLEndToEndStatus.values().length];
        try {
            iArr10[SLEndToEndStatus.Cancel.ordinal()] = 1;
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr10[SLEndToEndStatus.Success.ordinal()] = 2;
        } catch (NoSuchFieldError e39) {
            CatcherTrace.reportThrowable(e39, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr10[SLEndToEndStatus.Fail.ordinal()] = 3;
        } catch (NoSuchFieldError e40) {
            CatcherTrace.reportThrowable(e40, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJIIIZ = iArr10;
        int[] iArr11 = new int[SLEndToEndErrorCode.values().length];
        try {
            iArr11[SLEndToEndErrorCode.LoadContainerFail.ordinal()] = 1;
        } catch (NoSuchFieldError e41) {
            CatcherTrace.reportThrowable(e41, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr11[SLEndToEndErrorCode.LoadEngineFail.ordinal()] = 2;
        } catch (NoSuchFieldError e42) {
            CatcherTrace.reportThrowable(e42, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr11[SLEndToEndErrorCode.LoadTemplateFail.ordinal()] = 3;
        } catch (NoSuchFieldError e43) {
            CatcherTrace.reportThrowable(e43, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr11[SLEndToEndErrorCode.EngineRenderFail.ordinal()] = 4;
        } catch (NoSuchFieldError e44) {
            CatcherTrace.reportThrowable(e44, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJIIJ = iArr11;
        int[] iArr12 = new int[SLContainerTiming.values().length];
        try {
            iArr12[SLContainerTiming.OpenTime.ordinal()] = 1;
        } catch (NoSuchFieldError e45) {
            CatcherTrace.reportThrowable(e45, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.ContainerInitStart.ordinal()] = 2;
        } catch (NoSuchFieldError e46) {
            CatcherTrace.reportThrowable(e46, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.ContainerInitEnd.ordinal()] = 3;
        } catch (NoSuchFieldError e47) {
            CatcherTrace.reportThrowable(e47, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.PrepareTemplateStart.ordinal()] = 4;
        } catch (NoSuchFieldError e48) {
            CatcherTrace.reportThrowable(e48, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.PrepareTemplateEnd.ordinal()] = 5;
        } catch (NoSuchFieldError e49) {
            CatcherTrace.reportThrowable(e49, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.PrepareEngineStart.ordinal()] = 6;
        } catch (NoSuchFieldError e50) {
            CatcherTrace.reportThrowable(e50, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.PrepareEngineEnd.ordinal()] = 7;
        } catch (NoSuchFieldError e51) {
            CatcherTrace.reportThrowable(e51, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.PrepareGlobalPropsStart.ordinal()] = 8;
        } catch (NoSuchFieldError e52) {
            CatcherTrace.reportThrowable(e52, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.PrepareGlobalPropsEnd.ordinal()] = 9;
        } catch (NoSuchFieldError e53) {
            CatcherTrace.reportThrowable(e53, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.EngineViewLoadStart.ordinal()] = 10;
        } catch (NoSuchFieldError e54) {
            CatcherTrace.reportThrowable(e54, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.EngineViewLoadEnd.ordinal()] = 11;
        } catch (NoSuchFieldError e55) {
            CatcherTrace.reportThrowable(e55, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.RenderSSRStart.ordinal()] = 12;
        } catch (NoSuchFieldError e56) {
            CatcherTrace.reportThrowable(e56, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.RenderSSREnd.ordinal()] = 13;
        } catch (NoSuchFieldError e57) {
            CatcherTrace.reportThrowable(e57, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.RequestHydrateUrlStart.ordinal()] = 14;
        } catch (NoSuchFieldError e58) {
            CatcherTrace.reportThrowable(e58, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.RequestHydrateUrlEnd.ordinal()] = 15;
        } catch (NoSuchFieldError e59) {
            CatcherTrace.reportThrowable(e59, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.RequestSSRUrlStart.ordinal()] = 16;
        } catch (NoSuchFieldError e60) {
            CatcherTrace.reportThrowable(e60, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.RequestSSRUrlEnd.ordinal()] = 17;
        } catch (NoSuchFieldError e61) {
            CatcherTrace.reportThrowable(e61, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.SSRHydrateStart.ordinal()] = 18;
        } catch (NoSuchFieldError e62) {
            CatcherTrace.reportThrowable(e62, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr12[SLContainerTiming.SSRHydrateEnd.ordinal()] = 19;
        } catch (NoSuchFieldError e63) {
            CatcherTrace.reportThrowable(e63, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJIIJJI = iArr12;
        int[] iArr13 = new int[SLEventType.values().length];
        try {
            iArr13[SLEventType.JSB_PERF.ordinal()] = 1;
        } catch (NoSuchFieldError e64) {
            CatcherTrace.reportThrowable(e64, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr13[SLEventType.JSB_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e65) {
            CatcherTrace.reportThrowable(e65, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr13[SLEventType.JS_EXCEPTION.ordinal()] = 3;
        } catch (NoSuchFieldError e66) {
            CatcherTrace.reportThrowable(e66, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr13[SLEventType.FETCH_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e67) {
            CatcherTrace.reportThrowable(e67, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr13[SLEventType.PV.ordinal()] = 5;
        } catch (NoSuchFieldError e68) {
            CatcherTrace.reportThrowable(e68, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr13[SLEventType.END_TO_END.ordinal()] = 6;
        } catch (NoSuchFieldError e69) {
            CatcherTrace.reportThrowable(e69, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr13[SLEventType.PERFORMANCE.ordinal()] = 7;
        } catch (NoSuchFieldError e70) {
            CatcherTrace.reportThrowable(e70, "c.b.sal1.ann1.AnniexMonitorUtilsEventToMapKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LJIIL = iArr13;
    }
}
