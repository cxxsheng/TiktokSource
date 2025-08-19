package Y;

import X.C1125560fHr;
import X.C1125720fI7;
import X.C1725910uuA;
import X.C1740710vI2;
import X.C503370Jhs;
import X.C503690JiO;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.IMStoryVideoUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;

/* loaded from: classes5.dex */
public class ACallableS24S0110000_12 implements Callable {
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
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS24S0110000_12 aCallableS24S0110000_12) {
        List<C503690JiO> list = ((C503370Jhs) aCallableS24S0110000_12.l0).LIZ;
        boolean z = aCallableS24S0110000_12.z1;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((C1725910uuA) it.next()).LJFF = z;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS24S0110000_12 aCallableS24S0110000_12) {
        C1125560fHr c1125560fHr = (C1125560fHr) aCallableS24S0110000_12.l0;
        if (!aCallableS24S0110000_12.z1) {
            c1125560fHr.LIZJ();
        } else {
            c1125560fHr.getClass();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS24S0110000_12 aCallableS24S0110000_12) {
        C1125560fHr c1125560fHr = (C1125560fHr) aCallableS24S0110000_12.l0;
        if (aCallableS24S0110000_12.z1) {
            c1125560fHr.LIZJ();
        } else {
            c1125560fHr.getClass();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS24S0110000_12 aCallableS24S0110000_12) {
        boolean z;
        BigAwardTaskManger bigAwardTaskManger = BigAwardTaskManger.LIZ;
        C1125720fI7 c1125720fI7 = (C1125720fI7) aCallableS24S0110000_12.l0;
        boolean z2 = aCallableS24S0110000_12.z1;
        bigAwardTaskManger.getClass();
        BigAwardTaskManger.LJII(c1125720fI7, z2);
        Lazy lazy = BigAwardTaskRepo.LIZ;
        C1125720fI7 c1125720fI72 = (C1125720fI7) aCallableS24S0110000_12.l0;
        Keva kevaLIZ = BigAwardTaskRepo.LIZ();
        boolean z3 = true;
        if (c1125720fI72 != null && c1125720fI72.LJI()) {
            z = true;
        } else {
            z = false;
        }
        kevaLIZ.storeBoolean("key_increase_tfe_speed", z);
        if (c1125720fI72 == null || !c1125720fI72.LJI()) {
            z3 = false;
        }
        if (z3) {
            BigAwardTaskRepo.LIZ().storeString("key_increase_tfe_speed_conf", GsonUtil.toJson(c1125720fI72));
        } else {
            BigAwardTaskRepo.LIZ().erase("key_increase_tfe_speed_conf");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS24S0110000_12 aCallableS24S0110000_12) {
        String second;
        String first;
        String second2 = null;
        if (aCallableS24S0110000_12.z1) {
            Pair<String, String> pair = ((IMStoryVideoUtil) aCallableS24S0110000_12.l0).LIZJ;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            if (!TextUtils.isEmpty(first)) {
                Context contextLIZJ = C1740710vI2.LIZJ();
                Pair<String, String> pair2 = ((IMStoryVideoUtil) aCallableS24S0110000_12.l0).LIZJ;
                if (pair2 != null) {
                    second2 = pair2.getFirst();
                }
                DuxToast.showText(contextLIZJ, second2);
            } else if (CommonExtKt.LJJIIZI(((IMStoryVideoUtil) aCallableS24S0110000_12.l0).LIZIZ)) {
                UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1152ce);
            } else {
                UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f11b763);
            }
        } else {
            Pair<String, String> pair3 = ((IMStoryVideoUtil) aCallableS24S0110000_12.l0).LIZJ;
            if (pair3 != null) {
                second = pair3.getSecond();
            } else {
                second = null;
            }
            if (!TextUtils.isEmpty(second)) {
                Context contextLIZJ2 = C1740710vI2.LIZJ();
                Pair<String, String> pair4 = ((IMStoryVideoUtil) aCallableS24S0110000_12.l0).LIZJ;
                if (pair4 != null) {
                    second2 = pair4.getSecond();
                }
                DuxToast.showText(contextLIZJ2, second2);
            } else {
                UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f1148ba);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS24S0110000_12(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
