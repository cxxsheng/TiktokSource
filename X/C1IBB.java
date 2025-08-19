package X;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLEVideoCompileEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoHWEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEVideoSWEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLEWaterMarkPosition;
import com.bytedance.ies.nle.editor_jni.NLEWatermarkEntity;
import com.bytedance.ies.nle.editor_jni.NLEWatermarkMask;
import com.bytedance.ies.nle.editor_jni.NLEWatermarkParam;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_BITRATE_MODE;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_PRESET;
import com.bytedance.ies.nle.editor_jni.NLE_ENCODE_PROFILE;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWaterMarkPosition;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoEncodePreset;
import com.ss.android.vesdk.settings.VEVideoEncodeProfile;
import com.ss.android.vesdk.settings.VEVideoHWEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBB, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBB {
    public static final ROTATE_DEGREE LJII(float f) {
        if (f == 90.0f) {
            return ROTATE_DEGREE.ROTATE_270;
        }
        if (f == 180.0f) {
            return ROTATE_DEGREE.ROTATE_180;
        }
        if (f == 270.0f) {
            return ROTATE_DEGREE.ROTATE_90;
        }
        return ROTATE_DEGREE.ROTATE_NONE;
    }

    public static final NLE_ENCODE_BITRATE_MODE LIZ(VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode) {
        Intrinsics.checkNotNullParameter(encode_bitrate_mode, "<this>");
        int i = C1IBA.LJII[encode_bitrate_mode.ordinal()];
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

    public static final float LIZIZ(ROTATE_DEGREE rotate_degree) {
        Intrinsics.checkNotNullParameter(rotate_degree, "<this>");
        int i = C1IBA.LJIIZILJ[rotate_degree.ordinal()];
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

    public static final NLE_ENCODE_PROFILE LIZLLL(VEVideoEncodeProfile vEVideoEncodeProfile) {
        Intrinsics.checkNotNullParameter(vEVideoEncodeProfile, "<this>");
        int i = C1IBA.LJ[vEVideoEncodeProfile.ordinal()];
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

    public static final NLEWaterMarkPosition LJFF(VEWaterMarkPosition vEWaterMarkPosition) {
        Intrinsics.checkNotNullParameter(vEWaterMarkPosition, "<this>");
        int i = C1IBA.LJIILIIL[vEWaterMarkPosition.ordinal()];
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

    public static final VEEditor.SEEK_MODE LJIIIIZZ(NLESeekFlag nLESeekFlag) {
        if (nLESeekFlag == null) {
            return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
        }
        int i = C1IBA.LIZIZ[nLESeekFlag.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
                        }
                        return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LAST_UpdateOut;
                    }
                    return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LAST_UpdateIn;
                }
                return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LAST_UpdateInOut;
            }
            return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing;
        }
        return VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
    }

    public static final VEWaterMarkPosition LJIIJ(NLEWaterMarkPosition nLEWaterMarkPosition) {
        Intrinsics.checkNotNullParameter(nLEWaterMarkPosition, "<this>");
        int i = C1IBA.LJIIL[nLEWaterMarkPosition.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return VEWaterMarkPosition.TL_BR;
                        }
                        return VEWaterMarkPosition.TR;
                    }
                    return VEWaterMarkPosition.TL_BR;
                }
                return VEWaterMarkPosition.TL;
            }
            return VEWaterMarkPosition.BR;
        }
        return VEWaterMarkPosition.BL;
    }

    public static final NLEVideoCompileEncodeSettings LIZJ(VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings) {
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
        nLEVideoHWEncodeSettings.LJIILLIIL(LIZLLL(VEVideoEncodeProfile.values()[mHWEncodeSetting.mProfile]));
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
        switch (C1IBA.LJIIIZ[vEVideoEncodePreset.ordinal()]) {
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
        nLEVideoSWEncodeSettings.LJIIJ(LIZLLL(VEVideoEncodeProfile.values()[mSWEncodeSetting.mProfile]));
        nLEVideoCompileEncodeSettings.LJII(nLEVideoSWEncodeSettings);
        return nLEVideoCompileEncodeSettings;
    }

    public static final NLEWatermarkParam LJI(VEWatermarkParam vEWatermarkParam) {
        Intrinsics.checkNotNullParameter(vEWatermarkParam, "<this>");
        NLEWatermarkParam nLEWatermarkParam = new NLEWatermarkParam();
        nLEWatermarkParam.LJIL(vEWatermarkParam.needExtFile);
        String str = vEWatermarkParam.extFile;
        if (str != null) {
            nLEWatermarkParam.LJIIZILJ(str);
        }
        VEWatermarkParam.VEWatermarkEntity[] entities = vEWatermarkParam.getEntities();
        Intrinsics.checkNotNullExpressionValue(entities, "entities");
        ArrayList arrayList = new ArrayList(entities.length);
        int length = entities.length;
        int i = 0;
        while (i < length) {
            VEWatermarkParam.VEWatermarkEntity ve = entities[i];
            i++;
            Intrinsics.checkNotNullExpressionValue(ve, "ve");
            NLEWatermarkEntity nLEWatermarkEntity = new NLEWatermarkEntity();
            if (ve.images != null) {
                String[] images = ve.images;
                Intrinsics.checkNotNullExpressionValue(images, "images");
                nLEWatermarkEntity.LJIIJJI(new ArrayList<>(ArraysKt___ArraysKt.toList(images)));
            }
            nLEWatermarkEntity.LJIIL(ve.interval);
            nLEWatermarkEntity.LJIJ(ve.xOffset);
            nLEWatermarkEntity.LJIJI(ve.yOffset);
            nLEWatermarkEntity.LJIIZILJ(ve.width);
            nLEWatermarkEntity.LJIIJ(ve.height);
            nLEWatermarkEntity.LJIILL(ve.sequenceIn);
            nLEWatermarkEntity.LJIILLIIL(ve.sequenceOut);
            VEWaterMarkPosition position = ve.position;
            Intrinsics.checkNotNullExpressionValue(position, "position");
            nLEWatermarkEntity.LJIILIIL(LJFF(position));
            nLEWatermarkEntity.LJIILJJIL(ve.rotation);
            arrayList.add(nLEWatermarkEntity);
        }
        nLEWatermarkParam.LJIILLIIL(new ArrayList<>(arrayList));
        if (vEWatermarkParam.images != null) {
            String[] images2 = vEWatermarkParam.images;
            Intrinsics.checkNotNullExpressionValue(images2, "images");
            nLEWatermarkParam.LJIJI(new ArrayList<>(ArraysKt___ArraysKt.toList(images2)));
        }
        if (vEWatermarkParam.secondHalfImages != null) {
            String[] secondHalfImages = vEWatermarkParam.secondHalfImages;
            Intrinsics.checkNotNullExpressionValue(secondHalfImages, "secondHalfImages");
            nLEWatermarkParam.LJJIFFI(new ArrayList<>(ArraysKt___ArraysKt.toList(secondHalfImages)));
        }
        nLEWatermarkParam.LJIJJ(vEWatermarkParam.interval);
        nLEWatermarkParam.LJJIII(vEWatermarkParam.xOffset);
        nLEWatermarkParam.LJJIIJ(vEWatermarkParam.yOffset);
        nLEWatermarkParam.LJJII(vEWatermarkParam.width);
        nLEWatermarkParam.LJIJ(vEWatermarkParam.height);
        nLEWatermarkParam.LJIILL(vEWatermarkParam.duration);
        VEWaterMarkPosition position2 = vEWatermarkParam.position;
        Intrinsics.checkNotNullExpressionValue(position2, "position");
        nLEWatermarkParam.LJJ(LJFF(position2));
        nLEWatermarkParam.LJJI(vEWatermarkParam.rotation);
        VEWatermarkParam.VEWatermarkMask vEWatermarkMask = vEWatermarkParam.mask;
        if (vEWatermarkMask != null) {
            NLEWatermarkMask nLEWatermarkMask = new NLEWatermarkMask();
            nLEWatermarkMask.LJII(vEWatermarkMask.maskImage);
            nLEWatermarkMask.LJIIIIZZ(vEWatermarkMask.width);
            nLEWatermarkMask.LJI(vEWatermarkMask.height);
            nLEWatermarkMask.LJIIIZ(vEWatermarkMask.xOffset);
            nLEWatermarkMask.LJIIJ(vEWatermarkMask.yOffset);
            nLEWatermarkParam.LJIJJLI(nLEWatermarkMask);
        }
        return nLEWatermarkParam;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings LJ(com.ss.android.vesdk.VEVideoEncodeSettings r7) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IBB.LJ(com.ss.android.vesdk.VEVideoEncodeSettings):com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.vesdk.VEVideoEncodeSettings LJIIIZ(com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings r13, com.bytedance.ies.nlemediajava.Scene r14) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IBB.LJIIIZ(com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings, com.bytedance.ies.nlemediajava.Scene):com.ss.android.vesdk.VEVideoEncodeSettings");
    }
}
