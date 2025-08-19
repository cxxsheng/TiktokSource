package androidx.compose.ui.focus;

import X.C0FLD;
import X.InterfaceC371500Eaf;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class FocusPropertiesImpl implements InterfaceC371500Eaf {
    public boolean LIZ = true;
    public final FocusRequester LIZIZ;
    public final FocusRequester LIZJ;
    public final FocusRequester LIZLLL;
    public final FocusRequester LJ;
    public final FocusRequester LJFF;
    public final FocusRequester LJI;
    public final FocusRequester LJII;
    public final FocusRequester LJIIIIZZ;
    public final Function1<? super C0FLD, FocusRequester> LJIIIZ;
    public final Function1<? super C0FLD, FocusRequester> LJIIJ;

    @Override // X.InterfaceC371500Eaf
    public final boolean LIZ() {
        return this.LIZ;
    }

    public FocusPropertiesImpl() {
        FocusRequester focusRequester = FocusRequester.LIZIZ;
        this.LIZIZ = focusRequester;
        this.LIZJ = focusRequester;
        this.LIZLLL = focusRequester;
        this.LJ = focusRequester;
        this.LJFF = focusRequester;
        this.LJI = focusRequester;
        this.LJII = focusRequester;
        this.LJIIIIZZ = focusRequester;
        this.LJIIIZ = AFLambdaS360S0000000_8.get$arr$(59);
        this.LJIIJ = AFLambdaS360S0000000_8.get$arr$(60);
    }

    @Override // X.InterfaceC371500Eaf
    public final void LIZIZ(boolean z) {
        this.LIZ = z;
    }
}
