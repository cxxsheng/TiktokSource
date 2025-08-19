package X;

import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;

/* renamed from: X.13Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20060713Uk implements C13OU {
    public volatile NetworkUtils.NetworkType LIZ = NetworkUtils.NetworkType.UNKNOWN;

    @Override // X.C13OU
    public final String key() {
        return "network_type";
    }

    @Override // X.C13OU
    public final String parseAndNormalize(String str) {
        Task.callInBackground(new ACallableS427S0100000_40(this, 39));
        switch (C2177081A2d.LIZ[this.LIZ.ordinal()]) {
            case 1:
                return "none";
            case 2:
            case 3:
                return "2g";
            case 4:
            case 5:
            case 6:
                return "3g";
            case 7:
                return "4g";
            case 8:
                return "5g";
            case 9:
            case 10:
            case 11:
                return "wifi";
            default:
                return "unknown";
        }
    }
}
