package X;

import com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;

/* renamed from: X.03sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1024903sq {
    public static boolean LIZ(CoinPendantConf coinPendantConf) {
        boolean z;
        boolean z2;
        Integer nextCycleCnt;
        if (coinPendantConf == null) {
            return false;
        }
        CoinPendantConfBottomArea bottomArea = coinPendantConf.getBottomArea();
        String nextToken = null;
        if (bottomArea != null && bottomArea.getBubbleTitle() != null) {
            z = true;
        } else {
            z = false;
        }
        CoinCountVideoTask countVideoTask = coinPendantConf.getCountVideoTask();
        if (countVideoTask != null && (nextCycleCnt = countVideoTask.getNextCycleCnt()) != null && nextCycleCnt.intValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        CoinCountVideoTask countVideoTask2 = coinPendantConf.getCountVideoTask();
        if (countVideoTask2 != null) {
            nextToken = countVideoTask2.getNextToken();
        }
        boolean z3 = !C1020003s3.LIZIZ(nextToken);
        if (!z || !z2 || !z3) {
            return false;
        }
        return true;
    }
}
