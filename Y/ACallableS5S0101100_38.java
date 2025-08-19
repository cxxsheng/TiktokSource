package Y;

import X.C10T1;
import X.C10W6;
import X.C192374107t;
import X.C19458010xj;
import X.C19458210xl;
import com.ss.android.ugc.aweme.favorites.api.MediumApi;
import com.ss.android.ugc.aweme.metrics.TabStayTimeEvent;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACallableS5S0101100_38 implements Callable {
    public final int $t;
    public int i1;
    public long j2;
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

    public static final Object call$0(ACallableS5S0101100_38 aCallableS5S0101100_38) {
        MediumApi.MediumDataApi mediumDataApi = MediumApi.LIZ;
        String str = ((C19458010xj) aCallableS5S0101100_38.l0).getmUid();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = ((C19458010xj) aCallableS5S0101100_38.l0).getmSecUid();
        if (str3 != null) {
            str2 = str3;
        }
        return C19458210xl.LIZ(aCallableS5S0101100_38.i1, aCallableS5S0101100_38.j2, str, str2);
    }

    public static final Object call$1(ACallableS5S0101100_38 aCallableS5S0101100_38) {
        TabStayTimeEvent tabStayTimeEvent = new TabStayTimeEvent();
        tabStayTimeEvent.LIZJ = "personal_homepage";
        tabStayTimeEvent.LJJJJZ = String.valueOf(aCallableS5S0101100_38.j2);
        tabStayTimeEvent.LJIJJLI = ((PandaProfileMyPager) aCallableS5S0101100_38.l0).LJLJL(aCallableS5S0101100_38.i1);
        tabStayTimeEvent.LJJJLIIL = C10W6.LJIL(((PandaProfileMyPager) aCallableS5S0101100_38.l0).LJLIL());
        tabStayTimeEvent.LJJJLL = C192374107t.LIZJ(((PandaProfileMyPager) aCallableS5S0101100_38.l0).LJLIL());
        tabStayTimeEvent.LJJJLZIJ = C10T1.LIZJ(((PandaProfileMyPager) aCallableS5S0101100_38.l0).LJLIL());
        tabStayTimeEvent.LJJJZ = C10T1.LIZ(((PandaProfileMyPager) aCallableS5S0101100_38.l0).LJLIL());
        if (Intrinsics.areEqual("trends", ((PandaProfileMyPager) aCallableS5S0101100_38.l0).LJLJL(aCallableS5S0101100_38.i1))) {
            tabStayTimeEvent.LJJJJZI = "list";
        }
        tabStayTimeEvent.post();
        return null;
    }

    public ACallableS5S0101100_38(C19458010xj c19458010xj, long j, int i) {
        this.$t = i;
        this.l0 = c19458010xj;
        this.j2 = j;
        this.i1 = 10;
    }

    public ACallableS5S0101100_38(long j, PandaProfileMyPager pandaProfileMyPager, int i, int i2) {
        this.$t = i2;
        this.j2 = j;
        this.l0 = pandaProfileMyPager;
        this.i1 = i;
    }
}
