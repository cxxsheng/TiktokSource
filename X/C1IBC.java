package X;

import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEVideoCompileEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoHWEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoSWEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEWaterMarkPosition;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_BITRATE_MODE;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_PRESET;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_PROFILE;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWaterMarkPosition;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoEncodePreset;
import com.ss.android.vesdk.settings.VEVideoEncodeProfile;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBC, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBC {
    public static final NLE_ENCODE_BITRATE_MODE LIZ(VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode) {
        Intrinsics.checkNotNullParameter(encode_bitrate_mode, "<this>");
        int i = C1IB9.LJ[encode_bitrate_mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
                    }
                    return NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR;
                }
                return NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP;
            }
            return NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF;
        }
        return NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
    }

    public static final NLE_GET_FRAME_FLAGS LIZIZ(VEEditor.GET_FRAMES_FLAGS get_frames_flags) throws Exception {
        Intrinsics.checkNotNullParameter(get_frames_flags, "<this>");
        int i = C1IB9.LJIIIZ[get_frames_flags.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return NLE_GET_FRAME_FLAGS.NLE_GET_FRAMES_MODE_NOEFFECT;
            }
            throw new Exception("NLE not support this flag");
        }
        return NLE_GET_FRAME_FLAGS.NLE_GET_FRAMES_MODE_NORMAL;
    }

    public static final float LIZJ(ROTATE_DEGREE rotate_degree) {
        Intrinsics.checkNotNullParameter(rotate_degree, "<this>");
        int i = C1IB9.LJIIJ[rotate_degree.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0.0f;
                }
                return 90.0f;
            }
            return 180.0f;
        }
        return 270.0f;
    }

    public static final NLE_ENCODE_PROFILE LJ(VEVideoEncodeProfile vEVideoEncodeProfile) {
        Intrinsics.checkNotNullParameter(vEVideoEncodeProfile, "<this>");
        int i = C1IB9.LIZJ[vEVideoEncodeProfile.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
                    }
                    return NLE_ENCODE_PROFILE.ENCODE_PROFILE_MAIN;
                }
                return NLE_ENCODE_PROFILE.ENCODE_PROFILE_HIGH;
            }
            return NLE_ENCODE_PROFILE.ENCODE_PROFILE_BASELINE;
        }
        return NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
    }

    public static final NLEWaterMarkPosition LJI(VEWaterMarkPosition vEWaterMarkPosition) {
        Intrinsics.checkNotNullParameter(vEWaterMarkPosition, "<this>");
        int i = C1IB9.LJII[vEWaterMarkPosition.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return NLEWaterMarkPosition.TL_BR;
                        }
                        return NLEWaterMarkPosition.TR;
                    }
                    return NLEWaterMarkPosition.TL_BR;
                }
                return NLEWaterMarkPosition.TL;
            }
            return NLEWaterMarkPosition.BR;
        }
        return NLEWaterMarkPosition.BL;
    }

    public static final VEEditor.VEState LJII(NLEPlayerState nLEPlayerState) {
        switch (C1IB9.LIZ[nLEPlayerState.ordinal()]) {
            case 1:
                return VEEditor.VEState.PREPARED;
            case 2:
                return VEEditor.VEState.STARTED;
            case 3:
                return VEEditor.VEState.PAUSED;
            case 4:
                return VEEditor.VEState.SEEKING;
            case 5:
                return VEEditor.VEState.STOPPED;
            case 6:
                return VEEditor.VEState.IDLE;
            default:
                return VEEditor.VEState.ANY;
        }
    }

    public static final NLEVideoCompileEncodeSettings LIZLLL(VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings) {
        NLE_ENCODE_PRESET nle_encode_preset;
        Intrinsics.checkNotNullParameter(vEVideoCompileEncodeSettings, "<this>");
        NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings = new NLEVideoCompileEncodeSettings();
        nLEVideoCompileEncodeSettings.LJIIIIZZ(vEVideoCompileEncodeSettings.useHWEncoder);
        nLEVideoCompileEncodeSettings.LJ(vEVideoCompileEncodeSettings.enableHwBufferEncode);
        nLEVideoCompileEncodeSettings.LJFF(vEVideoCompileEncodeSettings.isSupportHWEncoder);
        VEVideoHWEncodeSettings mHWEncodeSetting = vEVideoCompileEncodeSettings.mHWEncodeSetting;
        Intrinsics.checkNotNullExpressionValue(mHWEncodeSetting, "mHWEncodeSetting");
        NLEVideoHWEncodeSettings nLEVideoHWEncodeSettings = new NLEVideoHWEncodeSettings();
        nLEVideoHWEncodeSettings.LJIIJ(mHWEncodeSetting.mBitrate);
        nLEVideoHWEncodeSettings.LJIILLIIL(LJ(VEVideoEncodeProfile.values()[mHWEncodeSetting.mProfile]));
        nLEVideoHWEncodeSettings.LJIILL((float) mHWEncodeSetting.mHp_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIIL((float) mHWEncodeSetting.mFullHd_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIIZILJ((float) mHWEncodeSetting.mSd_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIILJJIL((float) mHWEncodeSetting.mH_fps_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIJ((float) mHWEncodeSetting.transition_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIIIIZZ((float) mHWEncodeSetting.m2K_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIIIZ((float) mHWEncodeSetting.m4K_bitrate_ratio);
        nLEVideoHWEncodeSettings.LJIILIIL(mHWEncodeSetting.mGop);
        nLEVideoHWEncodeSettings.LJIIJJI(mHWEncodeSetting.mCodecType);
        nLEVideoCompileEncodeSettings.LJI(nLEVideoHWEncodeSettings);
        VEVideoSWEncodeSettings mSWEncodeSetting = vEVideoCompileEncodeSettings.mSWEncodeSetting;
        Intrinsics.checkNotNullExpressionValue(mSWEncodeSetting, "mSWEncodeSetting");
        NLEVideoSWEncodeSettings nLEVideoSWEncodeSettings = new NLEVideoSWEncodeSettings();
        nLEVideoSWEncodeSettings.LJII(mSWEncodeSetting.mCrf);
        nLEVideoSWEncodeSettings.LJIIJJI(mSWEncodeSetting.mQPOffset);
        nLEVideoSWEncodeSettings.LJI(mSWEncodeSetting.mBps);
        nLEVideoSWEncodeSettings.LJFF(LIZ(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.values()[mSWEncodeSetting.mBitrateMode]));
        VEVideoEncodePreset vEVideoEncodePreset = VEVideoEncodePreset.values()[mSWEncodeSetting.mPreset];
        Intrinsics.checkNotNullParameter(vEVideoEncodePreset, "<this>");
        switch (C1IB9.LJFF[vEVideoEncodePreset.ordinal()]) {
            case 1:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_FAST;
                break;
            case 2:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_FASTER;
                break;
            case 3:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_MEDIUM;
                break;
            case 4:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_PLACEBO;
                break;
            case 5:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_SLOW;
                break;
            case 6:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_SLOWER;
                break;
            case 7:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_SUPERFAST;
                break;
            case 8:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST;
                break;
            case 9:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_VERYFAST;
                break;
            case 10:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_VERYSLOW;
                break;
            default:
                nle_encode_preset = NLE_ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST;
                break;
        }
        nLEVideoSWEncodeSettings.LJIIIZ(nle_encode_preset);
        nLEVideoSWEncodeSettings.LJIIJ(LJ(VEVideoEncodeProfile.values()[mSWEncodeSetting.mProfile]));
        nLEVideoCompileEncodeSettings.LJII(nLEVideoSWEncodeSettings);
        return nLEVideoCompileEncodeSettings;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings LJFF(com.ss.android.vesdk.VEVideoEncodeSettings r13) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IBC.LJFF(com.ss.android.vesdk.VEVideoEncodeSettings):com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings");
    }
}
