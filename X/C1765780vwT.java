package X;

import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765780vwT {
    public static final VEVideoEncodeSettings.ENCODE_PROFILE LIZ(AS_ENCODE_PROFILE as_encode_profile) {
        Intrinsics.checkNotNullParameter(as_encode_profile, "<this>");
        int i = C1765790vwU.LIZ[as_encode_profile.ordinal()];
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
}
