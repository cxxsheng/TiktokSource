package androidx.compose.ui.node;

import X.C0FLH;
import X.InterfaceC392770FLk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class ObserverNodeOwnerScope implements InterfaceC392770FLk {
    public static final Function1<ObserverNodeOwnerScope, Unit> b = AFLambdaS360S0000000_8.get$arr$(75);
    public final C0FLH a;

    @Override // X.InterfaceC392770FLk
    public final boolean LJJ() {
        return this.a.getNode().f1548m;
    }

    public ObserverNodeOwnerScope(C0FLH c0flh) {
        this.a = c0flh;
    }
}
