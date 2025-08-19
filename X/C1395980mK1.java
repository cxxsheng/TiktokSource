package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.videoprocess.watercompose.WaterMarkPositionConfig;
import com.ss.android.ugc.aweme.shortvideo.water.WaterMaskLayerKt;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395980mK1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJ(int i, int i2) {
        if (Math.abs((i / (i2 * 1.0d)) - 1.7777777777777777d) < 0.001d) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final VEVideoEncodeSettings LIZ(int i, int i2) {
        VEVideoEncodeSettings.ENCODE_PRESET encode_preset;
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(3);
        builder.setGopSize(SettingsManager.getInstance().getIntValue("synthetic_video_gop", 35));
        builder.setVideoRes(i, i2);
        boolean zLIZJ = C704590Rde.LIZJ();
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEWatermarkParamBuilder VEVideoEncodeSettings hardEncode:");
        sb.append(zLIZJ);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        if (zLIZJ) {
            builder.setSupportHwEnc(true);
            builder.setVideoBitrate(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR, (int) (C0T4P.LIZ() * 4.0f * 1000.0f * 1000.0f));
        } else {
            builder.setSupportHwEnc(false);
            builder.setVideoBitrate(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF, C3068010t.LIZ());
        }
        int intValue = SettingsManager.getInstance().getIntValue("synthetic_video_preset", 0);
        VEVideoEncodeSettings.ENCODE_PRESET[] encode_presetArrValues = VEVideoEncodeSettings.ENCODE_PRESET.values();
        if (intValue >= 0 && intValue < encode_presetArrValues.length && (encode_preset = encode_presetArrValues[intValue]) != null) {
            builder.setEncodePreset(encode_preset);
        }
        builder.setSwMaxrate(SettingsManager.getInstance().getLongValue("synthetic_video_maxrate", 15000000L));
        builder.setEnableRemuxVideo(false);
        builder.setResizeMode(1);
        builder.setEnableAvInterLeave(false);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        return vEVideoEncodeSettingsBuild;
    }

    @JvmStatic
    public static final InterfaceC1395990mK2 LIZLLL(int i, String videoPath, int[] videoSize) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        if (4 == i) {
            return new C1395910mJu(videoPath, videoSize[0], videoSize[1]);
        }
        return new C1395920mJv(videoPath, videoSize[0], videoSize[1], i);
    }

    @JvmStatic
    public static final VEWatermarkParam LIZJ(InterfaceC1395990mK2 provider, C0TIK c0tik, int[] videoSize, boolean z, String extFile, boolean z2) {
        float f;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(extFile, "extFile");
        VEWatermarkParam vEWatermarkParam = null;
        if (provider instanceof C1395910mJu) {
            String[] strArrLIZ = provider.LIZ(true, c0tik);
            WaterMarkPositionConfig waterMarkPositionConfigLIZIZ = provider.LIZIZ();
            if (strArrLIZ != null && strArrLIZ.length != 0 && waterMarkPositionConfigLIZIZ != null) {
                vEWatermarkParam = new VEWatermarkParam();
                vEWatermarkParam.images = strArrLIZ;
                vEWatermarkParam.interval = 2;
                vEWatermarkParam.xOffset = waterMarkPositionConfigLIZIZ.xOffset;
                vEWatermarkParam.yOffset = waterMarkPositionConfigLIZIZ.yOffset;
                int[] iArrLIZ = C524550Kaw.LIZ(strArrLIZ[0]);
                vEWatermarkParam.width = iArrLIZ[0];
                vEWatermarkParam.height = iArrLIZ[1];
                vEWatermarkParam.position = waterMarkPositionConfigLIZIZ.position;
                if (z && extFile.length() > 0) {
                    vEWatermarkParam.needExtFile = true;
                    vEWatermarkParam.extFile = extFile;
                }
            }
        } else if (provider instanceof C1395920mJv) {
            String[] strArrLIZ2 = provider.LIZ(true, c0tik);
            String[] strArrLIZ3 = provider.LIZ(false, c0tik);
            WaterMarkPositionConfig waterMarkPositionConfigLIZIZ2 = provider.LIZIZ();
            if (strArrLIZ2 != null && strArrLIZ2.length != 0 && waterMarkPositionConfigLIZIZ2 != null) {
                vEWatermarkParam = new VEWatermarkParam();
                vEWatermarkParam.images = strArrLIZ2;
                vEWatermarkParam.secondHalfImages = strArrLIZ3;
                vEWatermarkParam.interval = 2;
                int[] iArrLIZ2 = C524550Kaw.LIZ(strArrLIZ2[0]);
                int i = iArrLIZ2[0];
                int i2 = iArrLIZ2[1];
                int i3 = videoSize[0];
                int i4 = videoSize[1];
                if (i3 < i4) {
                    f = 0.08695652f;
                } else {
                    f = 0.13122173f;
                }
                float fMax = Math.max(i4 * f, 58.0f);
                vEWatermarkParam.width = (int) ((i * fMax) / i2);
                vEWatermarkParam.height = (int) fMax;
                vEWatermarkParam.xOffset = waterMarkPositionConfigLIZIZ2.xOffset;
                vEWatermarkParam.yOffset = waterMarkPositionConfigLIZIZ2.yOffset;
                vEWatermarkParam.position = waterMarkPositionConfigLIZIZ2.position;
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WaterMarkPositionConfig2 config.xOffset:");
                sb.append(waterMarkPositionConfigLIZIZ2.xOffset);
                sb.append(" config.yOffset:");
                sb.append(waterMarkPositionConfigLIZIZ2.yOffset);
                sb.append("xOffset:");
                sb.append(vEWatermarkParam.xOffset);
                sb.append(" yOffset:");
                sb.append(vEWatermarkParam.yOffset);
                sb.append(" position:");
                sb.append(vEWatermarkParam.position);
                C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                if (z && extFile.length() > 0) {
                    vEWatermarkParam.needExtFile = true;
                    vEWatermarkParam.extFile = extFile;
                }
                if (!z2) {
                    VEWatermarkParam.VEWatermarkMask vEWatermarkMask = new VEWatermarkParam.VEWatermarkMask();
                    vEWatermarkMask.maskImage = WaterMaskLayerKt.LIZ(!LJ(videoSize[1], videoSize[0]));
                    vEWatermarkMask.xOffset = 0;
                    vEWatermarkMask.yOffset = 0;
                    int i5 = videoSize[0];
                    vEWatermarkMask.width = i5;
                    int i6 = videoSize[1];
                    vEWatermarkMask.height = i6;
                    if (LJ(i6, i5)) {
                        vEWatermarkMask.yOffset += (((int) (videoSize[0] * 1.7777777777777777d)) - videoSize[1]) / 2;
                    }
                    vEWatermarkParam.mask = vEWatermarkMask;
                    return vEWatermarkParam;
                }
            }
        }
        return vEWatermarkParam;
    }

    @JvmStatic
    public static final VEWatermarkParam LIZIZ(int i, String videoPath, C0TIK c0tik, int[] videoSize, boolean z, String extFile, boolean z2) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(extFile, "extFile");
        return LIZJ(LIZLLL(i, videoPath, videoSize), c0tik, videoSize, z, extFile, z2);
    }
}
