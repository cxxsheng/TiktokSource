package Y;

import X.AnonymousClass1032;
import X.C2271431Dog;
import X.C2271561Dot;
import X.C2271581Dov;
import X.C2271591Dow;
import X.C2271621Doz;
import X.InterfaceC411170FxY;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.visionsearch.model.data.Status;
import java.util.List;

/* loaded from: classes46.dex */
public class AObjectS98S0200000_49 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS98S0200000_49 aObjectS98S0200000_49, Object obj) {
        Status status;
        AnonymousClass1032 anonymousClass1032;
        List<String> list;
        C2271621Doz<AnonymousClass1032> c2271621Doz = (C2271621Doz) obj;
        Observer<C2271621Doz<AnonymousClass1032>> observer = ((C2271561Dot) aObjectS98S0200000_49.l0).LIZIZ;
        if (observer != null) {
            observer.onChanged(c2271621Doz);
        }
        if (c2271621Doz != null && (status = c2271621Doz.LIZIZ) != null) {
            int i = C2271581Dov.LIZ[status.ordinal()];
            if (i != 1) {
                if (i == 2 && (anonymousClass1032 = c2271621Doz.LIZ) != null && (list = anonymousClass1032.LIZIZ) != null) {
                    InterfaceC411170FxY interfaceC411170FxY = (InterfaceC411170FxY) aObjectS98S0200000_49.l1;
                    C2271561Dot c2271561Dot = (C2271561Dot) aObjectS98S0200000_49.l0;
                    interfaceC411170FxY.LIZ(list, c2271561Dot.LJI);
                    c2271561Dot.LJIIIZ = C2271431Dog.LIZJ().size();
                    return;
                }
                return;
            }
            ((InterfaceC411170FxY) aObjectS98S0200000_49.l1).onFail();
        }
    }

    public static final void onChanged$1(AObjectS98S0200000_49 aObjectS98S0200000_49, Object obj) {
        Status status;
        AnonymousClass1032 anonymousClass1032;
        List<String> list;
        C2271621Doz<AnonymousClass1032> c2271621Doz = (C2271621Doz) obj;
        Observer<C2271621Doz<AnonymousClass1032>> observer = ((C2271561Dot) aObjectS98S0200000_49.l0).LIZIZ;
        if (observer != null) {
            observer.onChanged(c2271621Doz);
        }
        if (c2271621Doz != null && (status = c2271621Doz.LIZIZ) != null) {
            int i = C2271591Dow.LIZ[status.ordinal()];
            if (i != 1) {
                if (i == 2 && (anonymousClass1032 = c2271621Doz.LIZ) != null && (list = anonymousClass1032.LIZIZ) != null) {
                    InterfaceC411170FxY interfaceC411170FxY = (InterfaceC411170FxY) aObjectS98S0200000_49.l1;
                    C2271561Dot c2271561Dot = (C2271561Dot) aObjectS98S0200000_49.l0;
                    interfaceC411170FxY.LIZ(list, c2271561Dot.LJI);
                    c2271561Dot.LJIIIZ = C2271431Dog.LIZJ().size();
                    return;
                }
                return;
            }
            ((InterfaceC411170FxY) aObjectS98S0200000_49.l1).onFail();
        }
    }

    public AObjectS98S0200000_49(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
