package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1637050saq;
import X.C1651970syu;
import X.C17YF;
import X.C17Z5;
import X.C17ZI;
import X.C21085317Wm;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class TipMVIViewModel extends AbstractC21113517d4<C17ZI, C17Z5, AbstractC21084817Wh> implements C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17Z5();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZI, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(24);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        C17Z5 state = (C17Z5) mVIState;
        AbstractC21084817Wh action = (AbstractC21084817Wh) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C17YF) {
            ReadOnlyProperty readOnlyProperty = state.LIZ;
            KProperty<?>[] kPropertyArr = C17Z5.LIZJ;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(state, kPropertyArr[0]);
            C17YF c17yf = (C17YF) action;
            Boolean boolValueOf = Boolean.valueOf(c17yf.LIZ);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517ds, boolValueOf);
            C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZIZ.getValue(state, kPropertyArr[1]), c17yf.LIZIZ);
            return;
        }
        if (!(action instanceof C21085317Wm)) {
            return;
        }
        ReadOnlyProperty readOnlyProperty2 = state.LIZ;
        KProperty<?>[] kPropertyArr2 = C17Z5.LIZJ;
        InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) readOnlyProperty2.getValue(state, kPropertyArr2[0]);
        Boolean bool = Boolean.FALSE;
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds2, bool);
        C1651970syu.LJIIIZ((InterfaceC21118517ds) state.LIZIZ.getValue(state, kPropertyArr2[1]), new C1637050saq("", ""));
    }
}
