package X;

import com.bytedance.creativex.litecam.constant.LiteCamEncodeBitrateMode;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeProfile;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeStandard;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765770vwS {
    public static final VEVideoEncodeSettings.ENCODE_BITRATE_MODE LIZ(LiteCamEncodeBitrateMode liteCamEncodeBitrateMode) {
        Intrinsics.checkNotNullParameter(liteCamEncodeBitrateMode, "<this>");
        int i = C1768460w0n.LIZJ[liteCamEncodeBitrateMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP;
            }
            return VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF;
        }
        return VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
    }

    public static final VEVideoEncodeSettings.ENCODE_PROFILE LIZIZ(LiteCamEncodeProfile liteCamEncodeProfile) {
        Intrinsics.checkNotNullParameter(liteCamEncodeProfile, "<this>");
        int i = C1768460w0n.LIZ[liteCamEncodeProfile.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_MAIN;
            }
            return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE;
        }
        return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
    }

    public static final VEVideoEncodeSettings.ENCODE_STANDARD LIZJ(LiteCamEncodeStandard liteCamEncodeStandard) {
        Intrinsics.checkNotNullParameter(liteCamEncodeStandard, "<this>");
        int i = C1768460w0n.LIZIZ[liteCamEncodeStandard.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_MPEG4;
                }
                throw new NoWhenBranchMatchedException();
            }
            return VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1;
        }
        return VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264;
    }
}
