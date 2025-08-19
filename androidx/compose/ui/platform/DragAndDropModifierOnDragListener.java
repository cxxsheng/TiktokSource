package androidx.compose.ui.platform;

import X.AbstractC389240F7v;
import X.C0FBR;
import X.C0FK7;
import X.C0FLU;
import X.C0FLY;
import X.C387000Ezf;
import X.InterfaceC388360F4l;
import X.InterfaceC392670FLa;
import android.view.DragEvent;
import android.view.View;
import androidx.collection.RenamedArraySet;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class DragAndDropModifierOnDragListener implements View.OnDragListener, C0FLU {
    public final Function3<C0FBR, C387000Ezf, Function1<? super InterfaceC388360F4l, Unit>, Boolean> LIZ;
    public final DragAndDropNode LIZIZ = new DragAndDropNode(AFLambdaS360S0000000_8.get$arr$(91));
    public final RenamedArraySet<InterfaceC392670FLa> LIZJ = new RenamedArraySet<>(0);
    public final DragAndDropModifierOnDragListener$modifier$1 LIZLLL = new AbstractC389240F7v<DragAndDropNode>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // X.AbstractC389240F7v
        public final C0FK7 LJIILJJIL() {
            return this.LIZIZ.LIZIZ;
        }

        public final int hashCode() {
            return this.LIZIZ.LIZIZ.hashCode();
        }

        @Override // X.AbstractC389240F7v
        public final /* bridge */ /* synthetic */ void LJIJJLI(C0FK7 c0fk7) {
        }
    };

    @Override // X.C0FLU
    public final void LIZ(InterfaceC392670FLa interfaceC392670FLa) {
        this.LIZJ.add(interfaceC392670FLa);
    }

    @Override // X.C0FLU
    public final boolean LIZIZ(InterfaceC392670FLa interfaceC392670FLa) {
        return this.LIZJ.contains(interfaceC392670FLa);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1] */
    public DragAndDropModifierOnDragListener(Function3<? super C0FBR, ? super C387000Ezf, ? super Function1<? super InterfaceC388360F4l, Unit>, Boolean> function3) {
        this.LIZ = function3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C0FLY c0fly = new C0FLY(dragEvent);
        boolean zLLFF = false;
        switch (dragEvent.getAction()) {
            case 1:
                zLLFF = this.LIZIZ.LLFF(c0fly);
                Iterator<InterfaceC392670FLa> it = this.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LJJJJL(c0fly);
                }
                return zLLFF;
            case 2:
                this.LIZIZ.LJJIIJ(c0fly);
                return false;
            case 3:
                return this.LIZIZ.LJJJJZI(c0fly);
            case 4:
                this.LIZIZ.LJIILL(c0fly);
                return false;
            case 5:
                this.LIZIZ.LJJIJIIJI(c0fly);
                return false;
            case 6:
                this.LIZIZ.LJJJJLL(c0fly);
                return false;
            default:
                return zLLFF;
        }
    }
}
