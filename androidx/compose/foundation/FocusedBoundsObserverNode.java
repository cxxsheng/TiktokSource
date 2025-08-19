package androidx.compose.foundation;

import X.AbstractC372100Ebd;
import X.C0FK7;
import X.C372040EbX;
import X.C372050EbY;
import X.C372070Eba;
import X.C390070FBa;
import X.InterfaceC372140Ebh;
import X.InterfaceC372210Ebo;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class FocusedBoundsObserverNode extends C0FK7 implements InterfaceC372140Ebh {
    public final Function1<? super InterfaceC372210Ebo, Unit> n;
    public final Function1<InterfaceC372210Ebo, Unit> o;
    public final C372050EbY p;

    @Override // X.InterfaceC372140Ebh
    public final /* synthetic */ Object LJLJJLL(C372070Eba c372070Eba) {
        return C390070FBa.LIZ(this, c372070Eba);
    }

    @Override // X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        return this.p;
    }

    public FocusedBoundsObserverNode(Function1<? super InterfaceC372210Ebo, Unit> function1) {
        this.n = function1;
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 11);
        this.o = aLambdaS892S0100000_8;
        this.p = C372040EbX.LIZ(TuplesKt.to(FocusedBoundsKt.LIZ, aLambdaS892S0100000_8));
    }
}
