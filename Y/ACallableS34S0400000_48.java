package Y;

import X.C2246521Cpb;
import X.C2246531Cpc;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.ButtonType;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes44.dex */
public class ACallableS34S0400000_48 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final Object call$0(ACallableS34S0400000_48 aCallableS34S0400000_48) {
        int iLIZJ = ((C2246521Cpb) aCallableS34S0400000_48.l0).LIZJ((ButtonType) aCallableS34S0400000_48.l1);
        IAntiAddictionService iAntiAddictionService = (IAntiAddictionService) aCallableS34S0400000_48.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C2246521Cpb) aCallableS34S0400000_48.l0).LIZIZ(iLIZJ));
        sb.append("将提醒你休息");
        iAntiAddictionService.LJIILLIIL(iLIZJ, (Context) aCallableS34S0400000_48.l3, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS34S0400000_48 aCallableS34S0400000_48) {
        int iLIZJ = ((C2246531Cpc) aCallableS34S0400000_48.l0).LIZJ((ButtonType) aCallableS34S0400000_48.l1);
        IAntiAddictionService iAntiAddictionService = (IAntiAddictionService) aCallableS34S0400000_48.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C2246531Cpc) aCallableS34S0400000_48.l0).LIZIZ(iLIZJ));
        sb.append("将提醒你睡觉");
        iAntiAddictionService.LJ(iLIZJ, (Context) aCallableS34S0400000_48.l3, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public ACallableS34S0400000_48(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
