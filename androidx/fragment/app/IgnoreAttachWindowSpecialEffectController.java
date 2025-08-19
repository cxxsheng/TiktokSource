package androidx.fragment.app;

import X.C1E9Q;
import X.InterfaceC19525711Kq;
import android.view.ViewGroup;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class IgnoreAttachWindowSpecialEffectController extends C1E9Q {
    @Override // androidx.fragment.app.SpecialEffectsController
    public final void LIZJ() {
        if (this.LJ) {
            return;
        }
        synchronized (this.LIZIZ) {
            if (!this.LIZIZ.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.LIZJ);
                this.LIZJ.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
                    FragmentManager.isLoggingEnabled(2);
                    operation.LIZ();
                    if (!operation.LJI) {
                        this.LIZJ.add(operation);
                    }
                }
                Iterator<SpecialEffectsController.Operation> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    SpecialEffectsController.Operation next = it2.next();
                    if (next.LIZIZ == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
                        next.LIZJ(SpecialEffectsController.Operation.State.from(next.LIZJ.requireView().getVisibility()), SpecialEffectsController.Operation.LifecycleImpact.NONE);
                    }
                }
                ArrayList arrayList2 = new ArrayList(this.LIZIZ);
                this.LIZIZ.clear();
                this.LIZJ.addAll(arrayList2);
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ((SpecialEffectsController.Operation) it3.next()).LIZLLL();
                }
                LIZIZ(arrayList2, this.LIZLLL);
                this.LIZLLL = false;
            }
        }
    }

    public IgnoreAttachWindowSpecialEffectController(ViewGroup viewGroup) {
        super(viewGroup);
    }

    public static void setController(FragmentManager fragmentManager) {
        fragmentManager.setSpecialEffectsControllerFactory(new InterfaceC19525711Kq() { // from class: X.1E9u
            @Override // X.InterfaceC19525711Kq
            public final SpecialEffectsController LIZ(ViewGroup viewGroup) {
                return new IgnoreAttachWindowSpecialEffectController(viewGroup);
            }
        });
    }
}
