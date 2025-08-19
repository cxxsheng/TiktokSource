package androidx.compose.foundation;

import X.C0EYY;
import X.C0FK7;
import X.C370680EYl;
import X.InterfaceC370670EYk;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class FocusableInteractionNode extends C0FK7 {
    public InterfaceC370670EYk n;
    public C370680EYl o;

    public FocusableInteractionNode(InterfaceC370670EYk interfaceC370670EYk) {
        this.n = interfaceC370670EYk;
    }

    public final void LLFF(InterfaceC370670EYk interfaceC370670EYk, C0EYY c0eyy) {
        if (!this.f1548m) {
            interfaceC370670EYk.LIZ(c0eyy);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, null, new FocusableInteractionNode$emitWithFallback$1(interfaceC370670EYk, c0eyy, null), 3, null);
        }
    }
}
