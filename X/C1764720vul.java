package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764720vul {
    public final LifecycleOwner LIZ;
    public final InterfaceC1764730vum LIZIZ;
    public final C1764760vup LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final VERecorder LIZ() {
        return (VERecorder) this.LIZLLL.getValue();
    }

    public final LiteCamVECameraController LIZIZ() {
        return (LiteCamVECameraController) this.LJ.getValue();
    }

    public final void LIZJ() {
        VEDisplaySettings vEDisplaySettingsLJ;
        if (this.LIZIZ.LJIIL().invoke().booleanValue()) {
            VESDK.enableRefactorRecorder(true);
            this.LIZIZ.LJIILLIIL();
            VESDK.enableAudioCapture(true);
        }
        VERecorder vERecorderLIZ = LIZ();
        this.LIZIZ.LJ();
        vERecorderLIZ.LIZIZ.enableEffectAmazing(false);
        VERecorder vERecorderLIZ2 = LIZ();
        this.LIZIZ.LJIILLIIL();
        vERecorderLIZ2.LIZIZ.enableNewAudioCapture(false);
        ((InterfaceC1768580w0z) this.LJIIIZ.getValue()).LIZIZ();
        VERecorder vERecorderLIZ3 = LIZ();
        InterfaceC1764730vum recorderContext = this.LIZIZ;
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1);
        builder.setSupportHwEnc(recorderContext.LJIIJJI().LJ());
        float f = 1024;
        int iLIZ = (int) (recorderContext.LJIIJJI().LIZ() * f * f * 4);
        builder.setBps(iLIZ);
        builder.setVideoBitrateMode(C1765770vwS.LIZ(recorderContext.LJIIJJI().LJII()));
        builder.setEncodeProfile(C1765770vwS.LIZIZ(recorderContext.LJIIJJI().LIZJ()));
        builder.setEncodeStandard(C1765770vwS.LIZJ(recorderContext.LJIIJJI().LJI()));
        recorderContext.LJIIJJI().LIZLLL();
        builder.setQP(15);
        Pair<Integer, Integer> outputSize = recorderContext.getOutputSize();
        int iIntValue = outputSize.getFirst().intValue();
        int iIntValue2 = outputSize.getSecond().intValue();
        builder.setVideoRes(iIntValue, iIntValue2);
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoRes = ");
        sb.append(iIntValue);
        sb.append("  height = ");
        sb.append(iIntValue2);
        sb.append(' ');
        c1761800vq3.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setBps: ");
        sb2.append(iLIZ);
        sb2.append(' ');
        c1761800vq3.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setVideoBitrateMode: ");
        sb3.append(C1765770vwS.LIZ(recorderContext.LJIIJJI().LJII()));
        c1761800vq3.LIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("setEncodeProfile: ");
        sb4.append(C1765770vwS.LIZIZ(recorderContext.LJIIJJI().LIZJ()));
        c1761800vq3.LIZ(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("setEncodeStandard: ");
        sb5.append(C1765770vwS.LIZJ(recorderContext.LJIIJJI().LJI()));
        c1761800vq3.LIZ(StringBuilderCache.release(sb5));
        recorderContext.LJIIJJI().LIZIZ();
        builder.opRemuxWithCopying(false);
        recorderContext.LJIIJJI().LJFF();
        builder.setMetaDescription("");
        builder.enableRecordingMp4(recorderContext.LJFF());
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        VEAudioEncodeSettings vEAudioEncodeSettingsBuild = new VEAudioEncodeSettings.Builder().Build();
        Intrinsics.checkNotNullExpressionValue(vEAudioEncodeSettingsBuild, "Build(...)");
        InterfaceC1764730vum recorderContext2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(recorderContext2, "recorderContext");
        VEPreviewSettings.Builder builder2 = new VEPreviewSettings.Builder();
        recorderContext2.getEnableAudioRecord();
        builder2.enableAudioRecord(false);
        builder2.optFirstFrame(true);
        recorderContext2.LJIILIIL();
        builder2.disableEffectInternalSetting(true);
        builder2.blockRenderExit(true);
        recorderContext2.LJIIIIZZ();
        builder2.setAsyncDetection(false);
        int[] cameraRenderSize = recorderContext2.getCameraContext().getCameraRenderSize();
        if (cameraRenderSize.length == 2) {
            builder2.setRenderSize(new VESize(cameraRenderSize[0], cameraRenderSize[1]));
        }
        if (recorderContext2.LIZ() && (vEDisplaySettingsLJ = recorderContext2.getCameraContext().LJ()) != null) {
            builder2.setDisplaySettings(vEDisplaySettingsLJ);
        }
        recorderContext2.LJII();
        builder2.enable3buffer(false);
        builder2.enableCheckStatusWhenStopPreview(true);
        if (recorderContext2.LJIIL().invoke().booleanValue()) {
            builder2.enableDestroyEffectInStopPreview(true);
            builder2.enableEffectAmazingEngine(false);
            builder2.enable2DEngineEffect(false);
        }
        recorderContext2.LIZLLL();
        VEPreviewSettings vEPreviewSettingsBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(vEPreviewSettingsBuild, "build(...)");
        vERecorderLIZ3.init(null, vEVideoEncodeSettingsBuild, vEAudioEncodeSettingsBuild, vEPreviewSettingsBuild);
    }

    public C1764720vul(LifecycleOwner lifecycleOwner, AbstractC1765110vvO recorderContext, Function1 function1) {
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = recorderContext;
        C1764760vup c1764760vup = new C1764760vup(AFLambdaS393S0000000_35.get$arr$(26), new ALambdaS919S0100000_35(this, 108), AFLambdaS333S0000000_35.get$arr$(52));
        this.LIZJ = c1764760vup;
        function1.invoke(c1764760vup);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 171));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 165));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 168));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 166));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 167));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 53));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 170));
    }
}
