package Y;

import X.C19458210xl;
import com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment;
import com.ss.android.ugc.aweme.favorites.api.MediumApi;
import com.ss.android.ugc.aweme.favorites.model.MediumCollectModelV2;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes33.dex */
public class ACallableS19S0100100_38 implements Callable {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static final Object call$0(ACallableS19S0100100_38 aCallableS19S0100100_38) {
        ((BaseQuickFragment) aCallableS19S0100100_38.l0).uV(aCallableS19S0100100_38.j1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS19S0100100_38 aCallableS19S0100100_38) {
        MediumApi.MediumDataApi mediumDataApi = MediumApi.LIZ;
        String str = ((MediumCollectModelV2) aCallableS19S0100100_38.l0).getmUid();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = ((MediumCollectModelV2) aCallableS19S0100100_38.l0).getmSecUid();
        if (str3 != null) {
            str2 = str3;
        }
        return C19458210xl.LIZ(10, aCallableS19S0100100_38.j1, str, str2);
    }

    public ACallableS19S0100100_38(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
