package Y;

import X.C1132340fSn;
import X.C1138310fcQ;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter;
import com.ss.android.ugc.aweme.goldbooster.coin_award_exit.CoinAwardExitService;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes19.dex */
public class ACallableS27S0110000_25 implements Callable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS27S0110000_25 aCallableS27S0110000_25) {
        ((FeedBottomCreatorCoinPresenter) aCallableS27S0110000_25.l0).LJJLIIIJLJLI(aCallableS27S0110000_25.z1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS27S0110000_25 aCallableS27S0110000_25) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        JsonElement jsonElementLIZLLL;
        int iIntValue3;
        String strLJI;
        Boolean boolLIZ;
        C1132340fSn c1132340fSnLIZJ;
        C1132340fSn c1132340fSnLIZJ2;
        Integer numLJ;
        Integer numLJI;
        Integer numLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDiskCacheConfig, force=");
        sb.append(aCallableS27S0110000_25.z1);
        sb.append(", coinTaskExitDataEmpty=");
        boolean zBooleanValue = false;
        if (((C1138310fcQ) aCallableS27S0110000_25.l0) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("coin_award_exit", StringBuilderCache.release(sb));
        if (aCallableS27S0110000_25.z1 || ((C1138310fcQ) aCallableS27S0110000_25.l0) != null) {
            CoinAwardExitService coinAwardExitService = CoinAwardExitService.LIZ;
            Keva kevaLJI = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ = (C1138310fcQ) aCallableS27S0110000_25.l0;
            int iLIZJ = -1;
            if (c1138310fcQ != null && (numLJFF = c1138310fcQ.LJFF()) != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = -1;
            }
            kevaLJI.storeInt("coin_fold_status", iIntValue);
            Keva kevaLJI2 = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ2 = (C1138310fcQ) aCallableS27S0110000_25.l0;
            if (c1138310fcQ2 != null && (numLJI = c1138310fcQ2.LJI()) != null) {
                iIntValue2 = numLJI.intValue();
            } else {
                iIntValue2 = -1;
            }
            kevaLJI2.storeInt("coin_count_stop_status", iIntValue2);
            Keva kevaLJI3 = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ3 = (C1138310fcQ) aCallableS27S0110000_25.l0;
            JsonObject jsonObject = null;
            if (c1138310fcQ3 != null) {
                jsonElementLIZLLL = c1138310fcQ3.LIZLLL();
            } else {
                jsonElementLIZLLL = null;
            }
            if (jsonElementLIZLLL instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElementLIZLLL;
            }
            kevaLJI3.storeString("coin_jump_schema_extra", CoinAwardExitService.LJII(jsonObject));
            Keva kevaLJI4 = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ4 = (C1138310fcQ) aCallableS27S0110000_25.l0;
            if (c1138310fcQ4 != null && (numLJ = c1138310fcQ4.LJ()) != null) {
                iIntValue3 = numLJ.intValue();
            } else {
                iIntValue3 = -1;
            }
            kevaLJI4.storeInt("lucky_bag_status", iIntValue3);
            Keva kevaLJI5 = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ5 = (C1138310fcQ) aCallableS27S0110000_25.l0;
            if (c1138310fcQ5 == null || (c1132340fSnLIZJ2 = c1138310fcQ5.LIZJ()) == null || (strLJI = c1132340fSnLIZJ2.LJI()) == null) {
                strLJI = "";
            }
            kevaLJI5.storeString("bubble_text", strLJI);
            Keva kevaLJI6 = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ6 = (C1138310fcQ) aCallableS27S0110000_25.l0;
            if (c1138310fcQ6 != null && (c1132340fSnLIZJ = c1138310fcQ6.LIZJ()) != null) {
                iLIZJ = c1132340fSnLIZJ.LIZJ();
            }
            kevaLJI6.storeInt("bubble_duration", iLIZJ);
            Keva kevaLJI7 = CoinAwardExitService.LJI();
            C1138310fcQ c1138310fcQ7 = (C1138310fcQ) aCallableS27S0110000_25.l0;
            if (c1138310fcQ7 != null && (boolLIZ = c1138310fcQ7.LIZ()) != null) {
                zBooleanValue = boolLIZ.booleanValue();
            }
            kevaLJI7.storeBoolean("block_top_view_pendant", zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public ACallableS27S0110000_25(C1138310fcQ c1138310fcQ, int i) {
        this.$t = i;
        this.z1 = false;
        this.l0 = c1138310fcQ;
    }

    public ACallableS27S0110000_25(FeedBottomCreatorCoinPresenter feedBottomCreatorCoinPresenter, boolean z, int i) {
        this.$t = i;
        this.l0 = feedBottomCreatorCoinPresenter;
        this.z1 = z;
    }
}
