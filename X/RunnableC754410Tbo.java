package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import com.ss.ugc.aweme.creative.SourceStageRecordSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0Tbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC754410Tbo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1764460vuL a;
    public final /* synthetic */ ShortVideoContext b;

    public RunnableC754410Tbo(InterfaceC1764460vuL interfaceC1764460vuL, ShortVideoContext shortVideoContext) {
        this.a = interfaceC1764460vuL;
        this.b = shortVideoContext;
    }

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
        VEVideoEncodeSettings vEVideoEncodeSettingsLIZIZ = C1763100vs9.LIZIZ(this.a, null);
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityParams videoQualityParamsLJIIJJI = VideoQualityWatchDog.LJIIJJI(this.b);
        SourceStageRecordSceneParams sourceRecordParams = videoQualityParamsLJIIJJI.getSourceRecordParams();
        if (sourceRecordParams == null) {
            sourceRecordParams = new SourceStageRecordSceneParams(0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, null, null, null, null);
            videoQualityParamsLJIIJJI.setSourceRecordParams(sourceRecordParams);
        }
        sourceRecordParams.setRuntimeFrameRate(vEVideoEncodeSettingsLIZIZ.getFrameRate());
        VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting != null) {
            z = videoCompileEncodeSetting.useHWEncoder;
        } else {
            z = false;
        }
        sourceRecordParams.setRuntimeIsHwEncode(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(vEVideoEncodeSettingsLIZIZ.getVideoRes().width);
        sb.append('*');
        sb.append(vEVideoEncodeSettingsLIZIZ.getVideoRes().height);
        sourceRecordParams.setRuntimeResolution(StringBuilderCache.release(sb));
        VEVideoCompileEncodeSettings videoCompileEncodeSetting2 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting2 != null && (vEVideoHWEncodeSettings6 = videoCompileEncodeSetting2.mHWEncodeSetting) != null) {
            j = vEVideoHWEncodeSettings6.mBitrate;
        } else {
            j = -1;
        }
        sourceRecordParams.setRuntimeHwBenchmarkBitrate(j);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting3 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        double d4 = -1.0d;
        if (videoCompileEncodeSetting3 != null && (vEVideoHWEncodeSettings5 = videoCompileEncodeSetting3.mHWEncodeSetting) != null) {
            d = vEVideoHWEncodeSettings5.mFullHd_bitrate_ratio;
        } else {
            d = -1.0d;
        }
        sourceRecordParams.setRuntimeHwResHdRatio(d);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting4 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting4 != null && (vEVideoHWEncodeSettings4 = videoCompileEncodeSetting4.mHWEncodeSetting) != null) {
            d2 = vEVideoHWEncodeSettings4.mSd_bitrate_ratio;
        } else {
            d2 = -1.0d;
        }
        sourceRecordParams.setRuntimeHwResSdRatio(d2);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting5 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting5 != null && (vEVideoHWEncodeSettings3 = videoCompileEncodeSetting5.mHWEncodeSetting) != null) {
            d3 = vEVideoHWEncodeSettings3.mH_fps_bitrate_ratio;
        } else {
            d3 = -1.0d;
        }
        sourceRecordParams.setRuntimeHwFpsRatio(d3);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting6 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        int i3 = -1;
        if (videoCompileEncodeSetting6 != null && (vEVideoHWEncodeSettings2 = videoCompileEncodeSetting6.mHWEncodeSetting) != null) {
            i = vEVideoHWEncodeSettings2.mProfile;
        } else {
            i = -1;
        }
        sourceRecordParams.setRuntimeHwProfile(i);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting7 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting7 != null && (vEVideoHWEncodeSettings = videoCompileEncodeSetting7.mHWEncodeSetting) != null) {
            d4 = vEVideoHWEncodeSettings.mHp_bitrate_ratio;
        }
        sourceRecordParams.setRuntimeHwProfileRatio(d4);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting8 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting8 != null && (vEVideoSWEncodeSettings2 = videoCompileEncodeSetting8.mSWEncodeSetting) != null) {
            i2 = vEVideoSWEncodeSettings2.mBitrateMode;
        } else {
            i2 = -1;
        }
        sourceRecordParams.setRuntimeSwBitrateMode(i2);
        VEVideoCompileEncodeSettings videoCompileEncodeSetting9 = vEVideoEncodeSettingsLIZIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting9 != null && (vEVideoSWEncodeSettings = videoCompileEncodeSetting9.mSWEncodeSetting) != null) {
            i3 = vEVideoSWEncodeSettings.mCrf;
        }
        sourceRecordParams.setRuntimeSwCrf(i3);
        sourceRecordParams.setRuntimeSelectSynthesisSetting(vEVideoEncodeSettingsLIZIZ.getExternalSettingsJsonStr());
    }
}
