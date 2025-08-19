package X;

import X.InterfaceC673990QPa;
import android.view.ViewGroup;
import com.bytedance.ies.sve_core.PureViewImplDelegate;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.WidgetEffect;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.11rP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19673611rP<P extends InterfaceC673990QPa> {
    void Db(InterfaceC19675511ri interfaceC19675511ri);

    PureWidget<P> LLZLI();

    PureViewImplDelegate a1(WidgetEffect widgetEffect, Function1 function1);

    <S extends InterfaceC19626311jm> InterfaceC19673611rP<P> connectStore(C19674411rX<S> c19674411rX, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1, Function2<? super S, ? super P, ? extends P> function2);

    <P, T> void k2(P p, Function1<? super P, ? extends T> function1, Function2<? super T, ? super T, Boolean> function2, Function1<? super T, Unit> function12);

    void k4(InterfaceC19675511ri interfaceC19675511ri);

    InterfaceC19673611rP<P> load(PureWidget<?> pureWidget, Integer num, ViewGroup viewGroup);

    void nf();

    void sendIntent(InterfaceC19675511ri interfaceC19675511ri);

    void update(P p);

    <S extends InterfaceC19626311jm> Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> useState(C19674411rX<S> c19674411rX, S s);
}
