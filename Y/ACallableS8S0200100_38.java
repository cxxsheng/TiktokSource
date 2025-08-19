package Y;

import X.C19258510Fw;
import X.C19258610Fx;
import X.C1AI0;
import X.C20191713sm;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.learning.fragment.LearningFragmentDouyinV2;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACallableS8S0200100_38 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static final Object call$1(ACallableS8S0200100_38 aCallableS8S0200100_38) {
        MobClickHelper.onEvent(((C19258510Fw) aCallableS8S0200100_38.l0).getContext(), "stay_time", ((C19258510Fw) aCallableS8S0200100_38.l0).d, aCallableS8S0200100_38.j2, 0L);
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LJJJJZ = String.valueOf(aCallableS8S0200100_38.j2);
        C19258510Fw c19258510Fw = (C19258510Fw) aCallableS8S0200100_38.l0;
        stayTimeEvent.LIZJ = c19258510Fw.d;
        stayTimeEvent.LJJLI = c19258510Fw.f;
        stayTimeEvent.LJJLIIIJ = c19258510Fw.h;
        stayTimeEvent.LJJLIIIIJ = c19258510Fw.g;
        String str = ((C19258610Fx) aCallableS8S0200100_38.l1).d;
        if (str != null) {
            stayTimeEvent.LJJLIIIJJIZ = str;
        }
        stayTimeEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS8S0200100_38 aCallableS8S0200100_38) {
        Context context = ((LearningFragmentDouyinV2) aCallableS8S0200100_38.l0).getContext();
        long j = aCallableS8S0200100_38.j2;
        C19258610Fx routeParams = (C19258610Fx) aCallableS8S0200100_38.l1;
        LearningFragmentDouyinV2 learningFragmentDouyinV2 = (LearningFragmentDouyinV2) aCallableS8S0200100_38.l0;
        String str = learningFragmentDouyinV2.d;
        String str2 = learningFragmentDouyinV2.f;
        String str3 = learningFragmentDouyinV2.h;
        String str4 = learningFragmentDouyinV2.g;
        Intrinsics.checkNotNullParameter(routeParams, "routeParams");
        MobClickHelper.onEvent(context, "stay_time", str, j, 0L);
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LJJJJZ = String.valueOf(j);
        stayTimeEvent.LIZJ = str;
        stayTimeEvent.LJJLI = str2;
        stayTimeEvent.LJJLIIIJ = str3;
        stayTimeEvent.LJJLIIIIJ = str4;
        stayTimeEvent.LIZLLL("learn_page", "homepage_learn");
        stayTimeEvent.LIZLLL("is_inner_play", "0");
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        String str5 = c1ai0.getRouteParams().c;
        if (str5 == null) {
            str5 = c1ai0.getRouteParams().f;
        }
        stayTimeEvent.LJFF("previous_enter_method", str5);
        String str6 = c1ai0.getRouteParams().b;
        if (str6 == null) {
            str6 = c1ai0.getRouteParams().e;
        }
        stayTimeEvent.LJFF("previous_enter_from", str6);
        stayTimeEvent.LJFF("from_group_id", c1ai0.getRouteParams().d);
        if (C20191713sm.LIZJ()) {
            stayTimeEvent.LJJLIIIJILLIZJL = C20191713sm.LIZ;
            stayTimeEvent.LJJLIIIJJI = MobEventParamsKey.EnterMethod.getValue();
            stayTimeEvent.LJJLIIIJJIZ = C20191713sm.LIZJ;
        } else {
            String str7 = routeParams.b;
            if (str7 != null) {
                stayTimeEvent.LJJLIIIJILLIZJL = str7;
            }
            String str8 = routeParams.c;
            if (str8 != null) {
                stayTimeEvent.LJJLIIIJJI = str8;
            }
            String str9 = routeParams.d;
            if (str9 != null) {
                stayTimeEvent.LJJLIIIJJIZ = str9;
            }
        }
        stayTimeEvent.post();
        return Unit.INSTANCE;
    }

    public ACallableS8S0200100_38(Object obj, long j, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j2 = j;
        this.l1 = obj2;
    }
}
