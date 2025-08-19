package X;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0EbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC371980EbR extends C0FK7 implements InterfaceC372140Ebh, InterfaceC392390FJy, InterfaceC372170Ebk {
    public final C371990EbS n = new InterfaceC371970EbQ() { // from class: X.0EbS
        @Override // X.InterfaceC371970EbQ
        public final Object LJJLIIIIJ(InterfaceC372210Ebo interfaceC372210Ebo, Function0<C370530EXw> function0, Continuation<? super Unit> continuation) {
            C370530EXw c370530EXwLIZLLL;
            View view = (View) C390100FBd.LIZ(this, AndroidCompositionLocals_androidKt.LJFF);
            long jLJIJI = interfaceC372210Ebo.LJIJI(C0EYM.LIZIZ);
            C370530EXw c370530EXwInvoke = function0.invoke();
            if (c370530EXwInvoke != null && (c370530EXwLIZLLL = c370530EXwInvoke.LIZLLL(jLJIJI)) != null) {
                view.requestRectangleOnScreen(new Rect((int) c370530EXwLIZLLL.LIZ, (int) c370530EXwLIZLLL.LIZIZ, (int) c370530EXwLIZLLL.LIZJ, (int) c370530EXwLIZLLL.LIZLLL), false);
            }
            return Unit.INSTANCE;
        }
    };
    public InterfaceC372210Ebo o;

    @Override // X.InterfaceC392390FJy
    public final /* synthetic */ void LIZLLL(long j) {
    }

    @Override // X.InterfaceC372140Ebh
    public final /* synthetic */ Object LJLJJLL(C372070Eba c372070Eba) {
        return C390070FBa.LIZ(this, c372070Eba);
    }

    @Override // X.InterfaceC372140Ebh
    public AbstractC372100Ebd LJIJJLI() {
        return C372060EbZ.LIZ;
    }

    public final InterfaceC372210Ebo LLFF() {
        InterfaceC372210Ebo interfaceC372210Ebo = this.o;
        if (interfaceC372210Ebo == null || !interfaceC372210Ebo.isAttached()) {
            return null;
        }
        return interfaceC372210Ebo;
    }

    @Override // X.InterfaceC392390FJy
    public final void LJJJLL(NodeCoordinator nodeCoordinator) {
        this.o = nodeCoordinator;
    }
}
