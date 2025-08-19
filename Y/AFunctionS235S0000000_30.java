package Y;

import X.C1430760nE7;
import X.C1434670nKQ;
import X.C1445440nbn;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.wallet.model.MinorExtraJson;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes25.dex */
public class AFunctionS235S0000000_30 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS235S0000000_30(int i) {
        this.$t = i;
    }

    public static final Object apply$1(AFunctionS235S0000000_30 aFunctionS235S0000000_30, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    public static final Object apply$2(AFunctionS235S0000000_30 aFunctionS235S0000000_30, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object apply$0(AFunctionS235S0000000_30 aFunctionS235S0000000_30, Object obj) {
        return ((C1445440nbn) ((C1430760nE7) obj).data).LIZ();
    }

    public static final Object apply$3(AFunctionS235S0000000_30 aFunctionS235S0000000_30, Object obj) {
        List list = (List) obj;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C1434670nKQ.LIZIZ((Effect) it.next()));
            }
            return arrayList;
        }
        return null;
    }

    public static final Object apply$4(AFunctionS235S0000000_30 aFunctionS235S0000000_30, Object obj) throws ApiServerException {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        R r = c1430760nE7.extra;
        if (r != 0 && !TextUtils.isEmpty(((MinorExtraJson) r).getTwoFactorAuthInfo())) {
            ApiServerException apiServerException = new ApiServerException(-666666);
            apiServerException.setExtra(((MinorExtraJson) c1430760nE7.extra).getTwoFactorAuthInfo());
            throw apiServerException;
        }
        return c1430760nE7.data;
    }
}
