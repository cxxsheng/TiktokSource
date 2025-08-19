package X;

import android.view.ActionProvider;
import android.view.View;

/* renamed from: X.1CJS, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJS extends C1CJO {
    public final ActionProvider LIZ;
    public final /* synthetic */ C1CJX LIZIZ;

    @Override // X.C1CJO
    public final boolean LIZ() {
        return this.LIZ.hasSubMenu();
    }

    @Override // X.C1CJO
    public final View LIZJ() {
        return this.LIZ.onCreateActionView();
    }

    @Override // X.C1CJO
    public final boolean LJ() {
        return this.LIZ.onPerformDefaultAction();
    }

    @Override // X.C1CJO
    public final void LJFF(C1CJL c1cjl) {
        this.LIZ.onPrepareSubMenu(this.LIZIZ.LIZLLL(c1cjl));
    }

    public C1CJS(C1CJX c1cjx, ActionProvider actionProvider) {
        this.LIZIZ = c1cjx;
        this.LIZ = actionProvider;
    }
}
