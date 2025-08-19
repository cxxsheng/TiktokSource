package X;

import androidx.fragment.app.SpecialEffectsController;

/* renamed from: X.1E9T, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E9T {
    public final SpecialEffectsController.Operation LIZ;
    public final C567980M9h LIZIZ;

    public final void LIZ() {
        SpecialEffectsController.Operation operation = this.LIZ;
        if (operation.LJ.remove(this.LIZIZ) && operation.LJ.isEmpty()) {
            operation.LIZIZ();
        }
    }

    public final boolean LIZIZ() {
        SpecialEffectsController.Operation.State stateFrom = SpecialEffectsController.Operation.State.from(this.LIZ.LIZJ.mView);
        SpecialEffectsController.Operation.State state = this.LIZ.LIZ;
        if (stateFrom != state) {
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateFrom != state2 && state != state2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public C1E9T(SpecialEffectsController.Operation operation, C567980M9h c567980M9h) {
        this.LIZ = operation;
        this.LIZIZ = c567980M9h;
    }
}
