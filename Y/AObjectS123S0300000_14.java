package Y;

import X.C0NM9;
import X.C0NMH;
import X.C0NMI;
import X.C0NX9;
import X.C0NXQ;
import X.C598970NUm;
import X.C612650Ntk;
import android.view.ViewGroup;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AObjectS123S0300000_14 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS123S0300000_14 aObjectS123S0300000_14, Object obj) {
        io.reactivex.Observer observer = (io.reactivex.Observer) aObjectS123S0300000_14.l0;
        Object objInvoke = ((Function1) aObjectS123S0300000_14.l1).invoke(obj);
        Intrinsics.checkNotNull(objInvoke);
        observer.onNext(objInvoke);
        ((io.reactivex.Observer) aObjectS123S0300000_14.l0).onComplete();
        ((C612650Ntk) aObjectS123S0300000_14.l2).LIZLLL(aObjectS123S0300000_14);
    }

    public static final void onChanged$2(AObjectS123S0300000_14 aObjectS123S0300000_14, Object obj) {
        io.reactivex.Observer observer = (io.reactivex.Observer) aObjectS123S0300000_14.l0;
        Object objInvoke = ((Function1) aObjectS123S0300000_14.l1).invoke(obj);
        Intrinsics.checkNotNull(objInvoke);
        observer.onNext(objInvoke);
        ((io.reactivex.Observer) aObjectS123S0300000_14.l0).onComplete();
        ((C612650Ntk) aObjectS123S0300000_14.l2).LIZLLL(aObjectS123S0300000_14);
    }

    public static final void onChanged$3(AObjectS123S0300000_14 aObjectS123S0300000_14, Object obj) {
        io.reactivex.Observer observer = (io.reactivex.Observer) aObjectS123S0300000_14.l0;
        Object objInvoke = ((Function1) aObjectS123S0300000_14.l1).invoke(obj);
        Intrinsics.checkNotNull(objInvoke);
        observer.onNext(objInvoke);
        ((io.reactivex.Observer) aObjectS123S0300000_14.l0).onComplete();
        ((C612650Ntk) aObjectS123S0300000_14.l2).LIZLLL(aObjectS123S0300000_14);
    }

    public static final void onChanged$0(AObjectS123S0300000_14 aObjectS123S0300000_14, Object obj) {
        C0NX9 c0nx9;
        Integer num;
        LoadStatus loadStatus = (LoadStatus) obj;
        if (loadStatus != null) {
            int i = C0NM9.LIZ[loadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((LazyStatusView) aObjectS123S0300000_14.l0).LIZIZ(C0NMH.LIZ);
                        return;
                    }
                    return;
                }
                C0NXQ value = ((C598970NUm) aObjectS123S0300000_14.l1).d0().f7288m.getValue();
                if (value != null && (c0nx9 = value.LJI) != null && (num = c0nx9.LIZJ) != null && num.intValue() == 1) {
                    return;
                }
                ((ViewGroup) aObjectS123S0300000_14.l2).setVisibility(8);
                return;
            }
            ((LazyStatusView) aObjectS123S0300000_14.l0).LIZIZ(C0NMI.LIZ);
        }
    }

    public AObjectS123S0300000_14(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
