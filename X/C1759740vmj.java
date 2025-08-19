package X;

import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.TERecorderContext;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.algorithm.VEAudioAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.model.VEPrePlayParams;
import com.ss.android.vesdk.utils.TEArrayUtils;
import java.util.List;

/* renamed from: X.0vmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759740vmj {
    public static final String LIZ = C1759740vmj.class.getSimpleName();

    public static TEBundle LIZJ(VEAudioEncodeSettings vEAudioEncodeSettings) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("ChannelCount", vEAudioEncodeSettings.getChannelCount());
        tEBundleObtain.setInt("SampleRate", vEAudioEncodeSettings.getSampleRate());
        tEBundleObtain.setInt("Bps", vEAudioEncodeSettings.getBps());
        tEBundleObtain.setInt("EncodeCodec", vEAudioEncodeSettings.getCodec().ordinal());
        tEBundleObtain.setBool("IsHW", vEAudioEncodeSettings.isHwEnc());
        return tEBundleObtain;
    }

    public static TEBundle LJII(VEPrePlayParams vEPrePlayParams) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("Duration", vEPrePlayParams.duration);
        tEBundleObtain.setBool("IsLoop", vEPrePlayParams.isLoop);
        tEBundleObtain.setInt("StopStrategy", vEPrePlayParams.stopStrategy);
        tEBundleObtain.setInt("TimeUnit", vEPrePlayParams.timeUnit);
        return tEBundleObtain;
    }

    public static TEBundle LIZ(VETrackParams vETrackParams) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        VETrackParams.TrackPriority trackPriority = vETrackParams.h;
        boolean z = false;
        if (trackPriority != VETrackParams.TrackPriority.DEFAULT) {
            if (trackPriority == VETrackParams.TrackPriority.HOST) {
                z = true;
            }
            tEBundleObtain.setBool("IsHostTrack", z);
        }
        int i = vETrackParams.g;
        if (i > -1) {
            tEBundleObtain.setInt("Layer", i);
        }
        List<String> list = vETrackParams.a;
        if (list != null) {
            tEBundleObtain.setStringArray("Paths", TEArrayUtils.toStringArray(list));
        }
        List<Integer> list2 = vETrackParams.b;
        if (list2 != null) {
            tEBundleObtain.setIntArray("TrimIns", TEArrayUtils.toIntArray(list2));
        }
        List<Integer> list3 = vETrackParams.c;
        if (list3 != null) {
            tEBundleObtain.setIntArray("TrimOuts", TEArrayUtils.toIntArray(list3));
        }
        List<Integer> list4 = vETrackParams.d;
        if (list4 != null) {
            tEBundleObtain.setIntArray("SequenceIns", TEArrayUtils.toIntArray(list4));
        }
        List<Integer> list5 = vETrackParams.e;
        if (list5 != null) {
            tEBundleObtain.setIntArray("SequenceOuts", TEArrayUtils.toIntArray(list5));
        }
        List<Double> list6 = vETrackParams.f;
        if (list6 != null) {
            tEBundleObtain.setDoubleArray("Speeds", TEArrayUtils.toDoubleArray(list6));
        }
        int i2 = vETrackParams.i;
        if (i2 != 0) {
            tEBundleObtain.setInt("ExtFlag", i2);
        }
        vETrackParams.getClass();
        return tEBundleObtain;
    }

    public static TEBundle LIZLLL(VEGetFrameSettings vEGetFrameSettings) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("GetFrameMode", vEGetFrameSettings.LIZ.ordinal());
        tEBundleObtain.setInt("TargetWidth", vEGetFrameSettings.LIZIZ.width);
        tEBundleObtain.setInt("TargetHeight", vEGetFrameSettings.LIZIZ.height);
        tEBundleObtain.setInt("OriginTargetWidth", vEGetFrameSettings.LIZJ.width);
        tEBundleObtain.setInt("OriginTargetHeight", vEGetFrameSettings.LIZJ.height);
        tEBundleObtain.setBool("TwoFrameOpt", vEGetFrameSettings.LIZLLL);
        tEBundleObtain.setInt("FitMode", vEGetFrameSettings.LJI.ordinal());
        tEBundleObtain.setInt("EffectType", vEGetFrameSettings.LJ.ordinal());
        tEBundleObtain.setBool("DrawToScreen", vEGetFrameSettings.LJFF);
        tEBundleObtain.setInt("MirrorMode", vEGetFrameSettings.LJIIJJI.ordinal());
        tEBundleObtain.setBool("NeedProcessAsCameraFrame", vEGetFrameSettings.LJIIL);
        tEBundleObtain.setInt("EffectRotation", vEGetFrameSettings.LJIILIIL);
        tEBundleObtain.setInt("Rotate", vEGetFrameSettings.LJIILJJIL);
        tEBundleObtain.setBool("NeedDelay", vEGetFrameSettings.LJIILL);
        tEBundleObtain.setInt("FrameInterval", vEGetFrameSettings.LJIJJLI);
        tEBundleObtain.setString("FileCacheDir", vEGetFrameSettings.LJIJJ);
        tEBundleObtain.setString("FileName", vEGetFrameSettings.LJIILLIIL);
        tEBundleObtain.setInt("ResultType", vEGetFrameSettings.LJIIZILJ.ordinal());
        tEBundleObtain.setInt("CameraFacing", vEGetFrameSettings.LJJI);
        tEBundleObtain.setBool("WithOrigin", vEGetFrameSettings.LJJIFFI);
        tEBundleObtain.setString("PathForGetFrameWithTexture", vEGetFrameSettings.LJIJI);
        tEBundleObtain.setLong("RecordTimestamp", 0L);
        tEBundleObtain.setString("Key", vEGetFrameSettings.LJJII);
        tEBundleObtain.setInt("QualityScoreType", vEGetFrameSettings.LJJIII.ordinal());
        tEBundleObtain.setString("QualityScoreSequenceId", vEGetFrameSettings.LJJIIJ);
        tEBundleObtain.setString("QualityScoreModelPath", vEGetFrameSettings.LJJIIJZLJL);
        tEBundleObtain.setBool("ForceDriveRenderFrame", vEGetFrameSettings.LJJIIZ);
        return tEBundleObtain;
    }

    public static TEBundle LJFF(VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        int algorithmType = vEBaseAlgorithmParam.getAlgorithmType();
        if (algorithmType != 0) {
            if (algorithmType != 100) {
                if (algorithmType != 7) {
                    if (algorithmType != 8) {
                        return null;
                    }
                    TEBundle tEBundleObtain = TEBundle.obtain();
                    tEBundleObtain.setString("graphName", null);
                    tEBundleObtain.setString("algorithmConfig", ((VEBachAlgorithmParam) vEBaseAlgorithmParam).algorithmConfig);
                    return tEBundleObtain;
                }
                C1759780vmn c1759780vmn = (C1759780vmn) vEBaseAlgorithmParam;
                TEBundle tEBundleObtain2 = TEBundle.obtain();
                tEBundleObtain2.setFloat("detectRectLeft", c1759780vmn.LIZ);
                tEBundleObtain2.setFloat("detectRectTop", c1759780vmn.LIZIZ);
                tEBundleObtain2.setFloat("detectRectWidth", c1759780vmn.LIZJ);
                tEBundleObtain2.setFloat("detectRectHeight", c1759780vmn.LIZLLL);
                tEBundleObtain2.setBool("enableDetectRect", c1759780vmn.LJ);
                tEBundleObtain2.setInt("scanMode", 0);
                tEBundleObtain2.setLong("detectRequirement", c1759780vmn.LJFF);
                tEBundleObtain2.setInt("codeType", 0);
                tEBundleObtain2.setBool("decodeMultiple", false);
                tEBundleObtain2.setBool("enhanceCamera", false);
                return tEBundleObtain2;
            }
            TEBundle tEBundleObtain3 = TEBundle.obtain();
            tEBundleObtain3.setString("Model", ((VEAudioAlgorithmParam) vEBaseAlgorithmParam).getModelPath());
            return tEBundleObtain3;
        }
        C1759760vml c1759760vml = (C1759760vml) vEBaseAlgorithmParam;
        TEBundle tEBundleObtain4 = TEBundle.obtain();
        tEBundleObtain4.setInt("interval", c1759760vml.LIZ);
        tEBundleObtain4.setBool("is image mode", false);
        tEBundleObtain4.setBool("is fast mode", false);
        tEBundleObtain4.setBool("for init", c1759760vml.getForInit());
        return tEBundleObtain4;
    }

    public static TEBundle LIZIZ(TERecorderContext tERecorderContext) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setString("RecordDir", tERecorderContext.LIZ);
        tEBundleObtain.setFloat("RecordSpeed", 1.0f);
        tEBundleObtain.setInt("RenderWidth", tERecorderContext.LJJIIZ.width);
        tEBundleObtain.setInt("RenderHeight", tERecorderContext.LJJIIZ.height);
        tEBundleObtain.setInt("RecordMicConfig", tERecorderContext.LJJIIJZLJL.ordinal());
        tEBundleObtain.setBool("EnableRecordBGM", tERecorderContext.LJJIII);
        tEBundleObtain.setInt("RecordContentType", tERecorderContext.LJI);
        tEBundleObtain.setBool("enableHDR10BitRecordType", tERecorderContext.LJIIIIZZ);
        tEBundleObtain.setLong("hdr10BitDynamicRangeProfile", tERecorderContext.LJIIIZ);
        tEBundleObtain.setBool("enableDynamicRecordContentType", tERecorderContext.LJII);
        tEBundleObtain.setBool("NeedPostProcess", tERecorderContext.LJIIJJI);
        tEBundleObtain.setString("VideoPath", tERecorderContext.LIZIZ);
        tEBundleObtain.setString("AudioPath", tERecorderContext.LIZJ);
        tEBundleObtain.setBool("enableRecordEffectContentHighSpeed", tERecorderContext.LJIIJ);
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_small_window_double_thread_decode", tERecorderContext.LJIIL).booleanValue();
        tERecorderContext.LJIIL = zBooleanValue;
        tEBundleObtain.setBool("enableSmallWindowDoubleThreadOpt", zBooleanValue);
        boolean zBooleanValue2 = true;
        tEBundleObtain.setBool("enableEncodeBinGLContextReuse", VEConfigCenter.getInstance().getValue("ve_enable_recorder_encode_glcontext_reuse", true).booleanValue());
        tEBundleObtain.setBool("enableEffectAmazingEngine", tERecorderContext.LJIILIIL);
        tEBundleObtain.setBool("enable2DEngineEffect", tERecorderContext.LJIILJJIL);
        tEBundleObtain.setBool("enableFollowShotIndependentThread", tERecorderContext.LJIILLIIL);
        tEBundleObtain.setBool("AudioGraphRefactor", tERecorderContext.LJIIZILJ);
        tEBundleObtain.setBool("useAudioGraphOutput", tERecorderContext.LJIJ);
        tEBundleObtain.setBool("EnableReleaseGPUResource", tERecorderContext.LJIJI);
        tEBundleObtain.setBool("EnableAudioDecodeTimeOpt", tERecorderContext.LJIJJ);
        tEBundleObtain.setBool("EnableModelHotUpdate", tERecorderContext.LJIL);
        tEBundleObtain.setBool("EnableRenderLayer", tERecorderContext.LJIJJLI);
        tEBundleObtain.setBool("EnablePassEffectWhenNoEffect", tERecorderContext.LJJ);
        tEBundleObtain.setBool("VideoDecodeUseSetMultiTrackStatus", tERecorderContext.LJJI);
        if (!tERecorderContext.LJIJJLI || !tERecorderContext.LJIL) {
            zBooleanValue2 = VEConfigCenter.getInstance().getValue("ve_enable_titan_video_decode_opt", false).booleanValue();
        }
        tEBundleObtain.setBool("EnableVideoDecodeOpt", zBooleanValue2);
        tEBundleObtain.setInt("HwDecodeConfig", tERecorderContext.LJJIFFI);
        tEBundleObtain.setBool("AudioOpt", tERecorderContext.LJJII);
        tEBundleObtain.setBool("EnablePlayAVSyncOpt", tERecorderContext.LJJIIJ);
        return tEBundleObtain;
    }

    public static TEBundle LJ(VEVideoEncodeSettings vEVideoEncodeSettings) {
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("OutputWidth", vEVideoEncodeSettings.getVideoRes().width);
        tEBundleObtain.setInt("OutputHeight", vEVideoEncodeSettings.getVideoRes().height);
        tEBundleObtain.setInt("BitrateMode", vEVideoEncodeSettings.getBitrateMode().ordinal());
        tEBundleObtain.setInt("Bps", vEVideoEncodeSettings.getBps());
        tEBundleObtain.setInt("SwCRF", vEVideoEncodeSettings.getSwCRF());
        tEBundleObtain.setInt("SwQP", vEVideoEncodeSettings.getSwQP());
        tEBundleObtain.setInt("SwPreset", vEVideoEncodeSettings.getSwPreset());
        tEBundleObtain.setInt("Fps", vEVideoEncodeSettings.getFps());
        tEBundleObtain.setInt("FitMode", vEVideoEncodeSettings.getFitMode().ordinal());
        tEBundleObtain.setInt("MirrorMode", vEVideoEncodeSettings.getMirrorMode().ordinal());
        int encodeStandard = vEVideoEncodeSettings.getEncodeStandard();
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("enable_record_mpeg4", false).booleanValue();
        String str = LIZ;
        if (zBooleanValue) {
            encodeStandard = VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_MPEG4.ordinal();
            C1765120vvP.LJI(str, "setCodecType MPEG4");
        } else if (VEConfigCenter.getInstance().getValue("ve_enable_record_hevc", false).booleanValue()) {
            encodeStandard = VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1.ordinal();
            C1765120vvP.LJI(str, "setCodecType ByteVC1");
        }
        tEBundleObtain.setInt("EncodeStandard", encodeStandard);
        tEBundleObtain.setBool("BanExtraDataLoop", vEVideoEncodeSettings.isBanExtraDataLoop());
        tEBundleObtain.setInt("EncodeProfile", vEVideoEncodeSettings.getEncodeProfile());
        tEBundleObtain.setBool("IsHw", vEVideoEncodeSettings.isSupportHwEnc());
        tEBundleObtain.setInt("Rotate", vEVideoEncodeSettings.getRotate());
        tEBundleObtain.setFloat("Speed", vEVideoEncodeSettings.getSpeed());
        tEBundleObtain.setInt("Gop", vEVideoEncodeSettings.getGopSize());
        tEBundleObtain.setBool("RecordingMp4", vEVideoEncodeSettings.isRecordingMp4());
        tEBundleObtain.setInt("ResolutionAlign", vEVideoEncodeSettings.getResolutionAlignment());
        tEBundleObtain.setInt("KeyFrameDuration", vEVideoEncodeSettings.getKeyFrameDuration());
        tEBundleObtain.setInt("MaxCacheDuration", vEVideoEncodeSettings.getMaxCacheDuration());
        tEBundleObtain.setInt("EncodeRotate", vEVideoEncodeSettings.getEncodeRotate());
        return tEBundleObtain;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ttve.nativePort.TEBundle LJI(com.ss.android.vesdk.filterparam.VEBaseFilterParam r9) {
        /*
            Method dump skipped, instructions count: 1380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1759740vmj.LJI(com.ss.android.vesdk.filterparam.VEBaseFilterParam):com.ss.android.ttve.nativePort.TEBundle");
    }
}
