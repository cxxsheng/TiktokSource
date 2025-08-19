package Y;

import X.C0RA8;
import X.C0T5T;
import X.C168800e3;
import X.C683330QkS;
import X.InterfaceC1764460vuL;
import X.InterfaceC683340QkT;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import com.ss.ugc.aweme.creative.SourceStageRecordPreviewParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0120100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS740S0100000_16 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS740S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS740S0100000_16 aObjectS740S0100000_16, Object obj, Object obj2) {
        final ObjectContainer objectContainer = (ObjectContainer) aObjectS740S0100000_16.l0;
        final C0RA8 c0ra8 = (C0RA8) obj;
        final InterfaceC1764460vuL interfaceC1764460vuL = (InterfaceC1764460vuL) obj2;
        if (c0ra8 instanceof AwemeCaptureSessionKey) {
            C0T5T.LJ(new Function0() { // from class: X.0RcT
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ObjectContainer objectContainer2 = objectContainer;
                    final InterfaceC1764460vuL interfaceC1764460vuL2 = interfaceC1764460vuL;
                    C0RA8 c0ra82 = c0ra8;
                    ExecutorService executorService = VideoQualityWatchDog.LIZ;
                    final ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer2.LJII(null, ShortVideoContext.class);
                    final String shootMode = ((AwemeCaptureSessionKey) c0ra82).getStrategyKey();
                    Intrinsics.checkNotNullParameter(shootMode, "shootMode");
                    if (interfaceC1764460vuL2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("watchSourceRecord shootMode=");
                        sb.append(shootMode);
                        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
                        VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0Tbn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z;
                                long j;
                                double d;
                                double d2;
                                double d3;
                                int i;
                                int i2;
                                VEVideoSWEncodeSettings vEVideoSWEncodeSettings;
                                VEVideoSWEncodeSettings vEVideoSWEncodeSettings2;
                                VEVideoHWEncodeSettings vEVideoHWEncodeSettings;
                                VEVideoHWEncodeSettings vEVideoHWEncodeSettings2;
                                VEVideoHWEncodeSettings vEVideoHWEncodeSettings3;
                                VEVideoHWEncodeSettings vEVideoHWEncodeSettings4;
                                VEVideoHWEncodeSettings vEVideoHWEncodeSettings5;
                                VEVideoHWEncodeSettings vEVideoHWEncodeSettings6;
                                ExecutorService executorService2 = VideoQualityWatchDog.LIZ;
                                VideoQualityParams videoQualityParamsLJIIJJI = VideoQualityWatchDog.LJIIJJI(shortVideoContext);
                                SourceStageRecordPreviewParams cameraPreviewParams = videoQualityParamsLJIIJJI.getCameraPreviewParams();
                                if (cameraPreviewParams == null) {
                                    cameraPreviewParams = new SourceStageRecordPreviewParams(null, null, null, null, 0, false, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null);
                                    videoQualityParamsLJIIJJI.setCameraPreviewParams(cameraPreviewParams);
                                }
                                String str = shootMode;
                                InterfaceC1764460vuL interfaceC1764460vuL3 = interfaceC1764460vuL2;
                                cameraPreviewParams.setShootMode(str);
                                cameraPreviewParams.setSetShotCameraResolution(ArraysKt___ArraysKt.joinToString$default(interfaceC1764460vuL3.getCameraContext().LIZJ(), (CharSequence) "*", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                                cameraPreviewParams.setSetShotPreviewResolution(ArraysKt___ArraysKt.joinToString$default(interfaceC1764460vuL3.getCameraContext().getCameraRenderSize(), (CharSequence) "*", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                                Pair<Integer, Integer> outputSize = interfaceC1764460vuL3.getOutputSize();
                                Intrinsics.checkNotNullParameter(outputSize, "<this>");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(outputSize.getFirst().intValue());
                                sb2.append("*");
                                sb2.append(outputSize.getSecond().intValue());
                                String strRelease = StringBuilderCache.release(sb2);
                                Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                                cameraPreviewParams.setSetShotOutputResolution(strRelease);
                                VEVideoEncodeSettings vEVideoEncodeSettingsLIZIZ = C1763100vs9.LIZIZ(interfaceC1764460vuL3, null);
                                cameraPreviewParams.setRuntimeFrameRate(vEVideoEncodeSettingsLIZIZ.getFrameRate());
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting != null) {
                                    z = videoCompileEncodeSetting.useHWEncoder;
                                } else {
                                    z = false;
                                }
                                cameraPreviewParams.setRuntimeIsHwEncode(z);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting2 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting2 != null && (vEVideoHWEncodeSettings6 = videoCompileEncodeSetting2.mHWEncodeSetting) != null) {
                                    j = vEVideoHWEncodeSettings6.mBitrate;
                                } else {
                                    j = -1;
                                }
                                cameraPreviewParams.setRuntimeHwBenchmarkBitrate(j);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting3 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                double d4 = -1.0d;
                                if (videoCompileEncodeSetting3 != null && (vEVideoHWEncodeSettings5 = videoCompileEncodeSetting3.mHWEncodeSetting) != null) {
                                    d = vEVideoHWEncodeSettings5.mFullHd_bitrate_ratio;
                                } else {
                                    d = -1.0d;
                                }
                                cameraPreviewParams.setRuntimeHwResHdRatio(d);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting4 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting4 != null && (vEVideoHWEncodeSettings4 = videoCompileEncodeSetting4.mHWEncodeSetting) != null) {
                                    d2 = vEVideoHWEncodeSettings4.mSd_bitrate_ratio;
                                } else {
                                    d2 = -1.0d;
                                }
                                cameraPreviewParams.setRuntimeHwResSdRatio(d2);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting5 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting5 != null && (vEVideoHWEncodeSettings3 = videoCompileEncodeSetting5.mHWEncodeSetting) != null) {
                                    d3 = vEVideoHWEncodeSettings3.mH_fps_bitrate_ratio;
                                } else {
                                    d3 = -1.0d;
                                }
                                cameraPreviewParams.setRuntimeHwFpsRatio(d3);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting6 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                int i3 = -1;
                                if (videoCompileEncodeSetting6 != null && (vEVideoHWEncodeSettings2 = videoCompileEncodeSetting6.mHWEncodeSetting) != null) {
                                    i = vEVideoHWEncodeSettings2.mProfile;
                                } else {
                                    i = -1;
                                }
                                cameraPreviewParams.setRuntimeHwProfile(i);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting7 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting7 != null && (vEVideoHWEncodeSettings = videoCompileEncodeSetting7.mHWEncodeSetting) != null) {
                                    d4 = vEVideoHWEncodeSettings.mHp_bitrate_ratio;
                                }
                                cameraPreviewParams.setRuntimeHwProfileRatio(d4);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting8 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting8 != null && (vEVideoSWEncodeSettings2 = videoCompileEncodeSetting8.mSWEncodeSetting) != null) {
                                    i2 = vEVideoSWEncodeSettings2.mBitrateMode;
                                } else {
                                    i2 = -1;
                                }
                                cameraPreviewParams.setRuntimeSwBitrateMode(i2);
                                VEVideoCompileEncodeSettings videoCompileEncodeSetting9 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
                                if (videoCompileEncodeSetting9 != null && (vEVideoSWEncodeSettings = videoCompileEncodeSetting9.mSWEncodeSetting) != null) {
                                    i3 = vEVideoSWEncodeSettings.mCrf;
                                }
                                cameraPreviewParams.setRuntimeSwCrf(i3);
                                cameraPreviewParams.setRuntimeSelectSynthesisSetting(vEVideoEncodeSettingsLIZIZ.getExternalSettingsJsonStr());
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS740S0100000_16 aObjectS740S0100000_16, Object obj, Object obj2) {
        boolean z;
        ((Boolean) obj).booleanValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (!((C683330QkS) aObjectS740S0100000_16.l0).LIZLLL.invoke().booleanValue()) {
            if (zBooleanValue) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C683330QkS c683330QkS = (C683330QkS) aObjectS740S0100000_16.l0;
                if (jCurrentTimeMillis - c683330QkS.LJFF > PageSessionHandleDelay.DEFAULT && jCurrentTimeMillis - c683330QkS.LJ > C168800e3.LIZ) {
                    c683330QkS.LJI = CreativeStyleToastFactory.LIZIZ(c683330QkS.LJII, c683330QkS.LIZ);
                    C683330QkS c683330QkS2 = (C683330QkS) aObjectS740S0100000_16.l0;
                    c683330QkS2.LJFF = jCurrentTimeMillis;
                    CreativeMonitorExperiment.LJII("record_exit_intercept", new ALambdaS0S0120100_16(c683330QkS2, zBooleanValue, false, -1L, 1));
                    z = true;
                } else {
                    InterfaceC683340QkT interfaceC683340QkT = c683330QkS.LJI;
                    if (interfaceC683340QkT != null) {
                        interfaceC683340QkT.hide();
                    }
                }
            } else {
                InterfaceC683340QkT interfaceC683340QkT2 = ((C683330QkS) aObjectS740S0100000_16.l0).LJI;
                if (interfaceC683340QkT2 != null) {
                    interfaceC683340QkT2.hide();
                }
            }
            z = false;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
