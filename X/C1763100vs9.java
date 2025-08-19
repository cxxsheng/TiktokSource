package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vs9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763100vs9 {
    public static final VEPreviewSettings LIZ(InterfaceC1764460vuL recorderContext) {
        boolean z;
        VEDisplaySettings vEDisplaySettingsLJ;
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        VEPreviewSettings.Builder builder = new VEPreviewSettings.Builder();
        builder.enableAudioRecord(recorderContext.getEnableAudioRecord());
        if (recorderContext.LJIILIIL() && recorderContext.LJIL() != 0) {
            builder.enablePreloadEffectRes(true);
            builder.disableEffectInternalSetting(false);
            builder.setEffectAlgorithmRequirement(recorderContext.LJIL());
        } else {
            builder.disableEffectInternalSetting(true);
        }
        builder.blockRenderExit(true);
        builder.setAsyncDetection(recorderContext.LJIIIIZZ());
        int[] cameraRenderSize = recorderContext.getCameraContext().getCameraRenderSize();
        if (cameraRenderSize.length == 2) {
            builder.setRenderSize(new VESize(cameraRenderSize[0], cameraRenderSize[1]));
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResolutionUni End Set cameraRenderSize(camera frame size before effect) ");
            sb.append(cameraRenderSize[0]);
            sb.append(':');
            sb.append(cameraRenderSize[1]);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            C705720RfT.LJ(cameraRenderSize[0], cameraRenderSize[1]);
        }
        if (recorderContext.LIZ() && (vEDisplaySettingsLJ = recorderContext.getCameraContext().LJ()) != null) {
            builder.setDisplaySettings(vEDisplaySettingsLJ);
        }
        if (recorderContext.getCameraContext().LJIIZILJ().length == 2) {
            VEDisplaySettings.Builder builder2 = new VEDisplaySettings.Builder();
            builder2.setTranslateX(recorderContext.getCameraContext().LJIIZILJ()[0]);
            builder2.setTranslateY(recorderContext.getCameraContext().LJIIZILJ()[1]);
            builder.setDisplaySettings(builder2.build());
        }
        builder.enable3buffer(recorderContext.LJII());
        if (!recorderContext.LJJIII() && !recorderContext.LJJI().LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        builder.optFirstFrame(z);
        if (recorderContext.LJJIJ()) {
            builder.setEffectInitMode(2);
        }
        builder.enableCheckStatusWhenStopPreview(true);
        if (recorderContext.LJIIL().invoke().booleanValue()) {
            builder.enableDestroyEffectInStopPreview(true);
            builder.enableEffectAmazingEngine(false);
            builder.enable2DEngineEffect(false);
        }
        if (recorderContext.LIZLLL()) {
            builder.setGraphMode(VEPreviewSettings.VERecordGraphType.QR_CODE_GRAPH);
        }
        if (!recorderContext.LIZLLL() && recorderContext.LJIJJLI()) {
            builder.setGraphMode(VEPreviewSettings.VERecordGraphType.QR_CODE_GRAPH);
            builder.enableNeedEffect(false);
        }
        builder.firstNFrameIntervalsAverageCnt(recorderContext.LJIIZILJ());
        builder.setDisEnableEffectWhenNoUsed(recorderContext.LJJII().invoke().booleanValue());
        VEPreviewSettings vEPreviewSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEPreviewSettingsBuild, "build(...)");
        return vEPreviewSettingsBuild;
    }

    public static final VEVideoEncodeSettings LIZIZ(InterfaceC1764460vuL recorderContext, VERecorder vERecorder) {
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1);
        builder.setHwEnc(recorderContext.LJIIJJI().LJ());
        builder.setRotate(recorderContext.getRotation());
        Pair<Integer, Integer> outputSize = recorderContext.getOutputSize();
        float f = 1024;
        builder.setBps((int) (recorderContext.LJIIJJI().LIZ() * f * f));
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downgrade_sticker_preview_resolution_tag -> setBps: bitrate = ");
        sb.append(recorderContext.LJIIJJI().LIZ());
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        builder.setEncodeProfile(C1765780vwT.LIZ(recorderContext.LJIIJJI().LIZJ()));
        builder.setQP(recorderContext.LJIIJJI().LIZLLL());
        int iIntValue = outputSize.getFirst().intValue();
        int iIntValue2 = outputSize.getSecond().intValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setVideoRes:  width = ");
        sb2.append(iIntValue);
        sb2.append("  height = ");
        sb2.append(iIntValue2);
        sb2.append(' ');
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
        builder.setVideoRes(iIntValue, iIntValue2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(iIntValue);
        sb3.append('x');
        sb3.append(iIntValue2);
        C705720RfT.LIZIZ("record_output_size", StringBuilderCache.release(sb3));
        builder.opRemuxWithCopying(recorderContext.LJIIJJI().LIZIZ());
        builder.setMetaDescription(recorderContext.LJIIJJI().LJFF());
        builder.enableRecordingMp4(recorderContext.LJFF());
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNull(vEVideoEncodeSettingsBuild);
        LIZJ(vEVideoEncodeSettingsBuild, recorderContext, vERecorder);
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "apply(...)");
        return vEVideoEncodeSettingsBuild;
    }

    public static final void LIZJ(VEVideoEncodeSettings settings, InterfaceC1764460vuL recorderContext, VERecorder vERecorder) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        if (vERecorder == null) {
            return;
        }
        int i = settings.getVideoRes().width;
        int i2 = settings.getVideoRes().height;
        boolean zLJII = recorderContext.LJIIJJI().LJII();
        if (zLJII) {
            int i3 = (Math.abs(settings.getVideoRes().width - 720.0f) > 1.0E-6d ? 1 : (Math.abs(settings.getVideoRes().width - 720.0f) == 1.0E-6d ? 0 : -1));
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolutionUni End Set recordOutputSize(record write file size) before:");
        sb.append(i);
        sb.append(':');
        sb.append(i2);
        sb.append(" after:");
        sb.append(settings.getVideoRes().width);
        sb.append(':');
        sb.append(settings.getVideoRes().height);
        sb.append(" downgradeResolutionNeedSuper:");
        sb.append(zLJII);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }
}
