package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758940Tj7 implements InterfaceC759510Tk2 {
    public final Activity LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public final Set<InterfaceC758950Tj8> LIZLLL;

    public final boolean LIZIZ() {
        return ((C759350Tjm) this.LIZIZ.getValue()).LIZLLL;
    }

    public final void LIZ(InterfaceC758950Tj8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.add(listener);
    }

    public final void LIZJ(InterfaceC758950Tj8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.remove(listener);
    }

    public C758940Tj7(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS849S0100000_18(this, 287));
        this.LIZLLL = AnonymousClass1851.LIZJ();
    }

    @Override // X.InterfaceC759510Tk2
    public final void keyBoardHide(int i) {
        Set<InterfaceC758950Tj8> keyboardListeners = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(keyboardListeners, "keyboardListeners");
        Iterator<T> it = keyboardListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC758950Tj8) it.next()).LJII(i);
        }
    }

    @Override // X.InterfaceC759510Tk2
    public final void keyBoardShow(int i) {
        this.LIZJ = i;
        Set<InterfaceC758950Tj8> keyboardListeners = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(keyboardListeners, "keyboardListeners");
        Iterator<T> it = keyboardListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC758950Tj8) it.next()).onKeyboardShow(i);
        }
    }

    @Override // X.InterfaceC759510Tk2
    public final void keyBoardModify(int i) {
        this.LIZJ += i;
        Set<InterfaceC758950Tj8> keyboardListeners = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(keyboardListeners, "keyboardListeners");
        for (InterfaceC758950Tj8 interfaceC758950Tj8 : keyboardListeners) {
            if (interfaceC758950Tj8 instanceof InterfaceC758930Tj6) {
                ((InterfaceC758930Tj6) interfaceC758950Tj8).LJIIJJI(i);
            }
        }
    }
}
