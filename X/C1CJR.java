package X;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* renamed from: X.1CJR, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJR extends C1CJS implements ActionProvider.VisibilityListener {
    public C1CJV LIZJ;

    @Override // X.C1CJO
    public final boolean LIZIZ() {
        return this.LIZ.isVisible();
    }

    @Override // X.C1CJO
    public final boolean LJI() {
        return this.LIZ.overridesItemVisibility();
    }

    @Override // X.C1CJO
    public final View LIZLLL(MenuItem menuItem) {
        return this.LIZ.onCreateActionView(menuItem);
    }

    @Override // X.C1CJO
    public final void LJII(C1CJQ c1cjq) {
        this.LIZJ = c1cjq;
        this.LIZ.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        C1CJV c1cjv = this.LIZJ;
        if (c1cjv != null) {
            C1CJK c1cjk = ((C1CJQ) c1cjv).LIZ;
            c1cjk.LJIILIIL.onItemVisibleChanged(c1cjk);
        }
    }

    public C1CJR(C1CJX c1cjx, ActionProvider actionProvider) {
        super(c1cjx, actionProvider);
    }
}
