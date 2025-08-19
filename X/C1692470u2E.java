package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoPlusAdsBtnStyleExp;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentItemRightStatus;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0u2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692470u2E {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(Aweme aweme) {
        if (!C1693080u3D.LIZJ(aweme) && !C1693090u3E.LJIILIIL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        new CallScope();
        if (LongVideoPlusAdsBtnStyleExp.LIZ() < 1 || aweme == null || (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || lVideoAdChargeInfo.unlockType != 2) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme) {
        LVideoAdChargeInfo lVideoAdChargeInfo;
        new CallScope();
        if (LongVideoPlusAdsBtnStyleExp.LIZ() < 1 || aweme == null || (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || lVideoAdChargeInfo.unlockType != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme) {
        ItemEntRightInfo itemEntRightInfo;
        if (!C1693090u3E.LJIILJJIL(aweme) || aweme == null || (itemEntRightInfo = aweme.entRightInfo) == null || itemEntRightInfo.rightStatus != EntertainmentItemRightStatus.UNPAID.getValue()) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Aweme aweme) {
        if ((C1693080u3D.LIZJ(aweme) || C1693090u3E.LJIILIIL(aweme)) && !C1693090u3E.LJFF(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Aweme aweme) {
        if ((C1693080u3D.LIZJ(aweme) || C1693090u3E.LJIILIIL(aweme)) && !C1693090u3E.LJ(aweme) && !C1693090u3E.LJFF(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LJII(Aweme aweme) {
        new CallScope();
        if (LongVideoPlusAdsBtnStyleExp.LIZ() < 1 || aweme == null || !C1693080u3D.LJIIJ(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Aweme aweme, Integer num) {
        PreviewConfig previewConfigLIZ;
        if (aweme != null && num != null) {
            num.intValue();
            if (LJ(aweme) && C1693090u3E.LJ(aweme) && (previewConfigLIZ = C1693090u3E.LIZ(aweme)) != null) {
                long j = previewConfigLIZ.startTime;
                long j2 = previewConfigLIZ.endTime;
                if (num.intValue() >= 0 && j >= 0 && j2 >= 0) {
                    if (!RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) new LongRange(j, j2), num.intValue())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
