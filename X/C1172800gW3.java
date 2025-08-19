package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172800gW3 implements InterfaceC1172770gW0 {
    public final AbstractC1172890gWC LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1172770gW0
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1172770gW0
    public final void hide(boolean z) {
    }

    @Override // X.InterfaceC1172770gW0
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.InterfaceC1172770gW0
    public final View R() {
        return (View) this.LIZIZ.getValue();
    }

    public C1172800gW3(C1172790gW2 uiModule) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        this.LIZ = uiModule;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1076));
        uiModule.LIZ.LIZLLL().xl1().observeForever(new C870903Ls(new ALambdaS910S0100000_26(this, 649)));
    }
}
