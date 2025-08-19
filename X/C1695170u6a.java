package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;

/* renamed from: X.0u6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695170u6a {
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (!C1693080u3D.LJIIZILJ(aweme) && !C1693080u3D.LJIILLIIL(aweme)) {
            if (!C1693080u3D.LJIIJJI(aweme)) {
                return false;
            }
            return C1693080u3D.LJIIJ(aweme);
        }
        return C1693080u3D.LIZJ(aweme);
    }

    public static final boolean LIZ(Aweme aweme) {
        MixChargeStruct mixChargeStruct;
        if (aweme != null) {
            if (C1693080u3D.LJIIZILJ(aweme)) {
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && C1694940u6D.LJIIIIZZ(seriesStructV2)) {
                    return true;
                }
                return false;
            }
            if (C1693080u3D.LJIILLIIL(aweme)) {
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo != null && (mixChargeStruct = mixInfo.chargeInfo) != null && mixChargeStruct.chargeType != 0) {
                    return true;
                }
                return false;
            }
            if (C1693080u3D.LJIIJJI(aweme)) {
                return C1693080u3D.LIZLLL(aweme);
            }
            if (C1693080u3D.LIZLLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
