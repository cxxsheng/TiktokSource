package X;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionMenuPresenter;
import java.lang.ref.WeakReference;

/* renamed from: X.1CKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232751CKg extends AbstractC2232801CKl implements C1CJP {
    public final Context c;
    public final C1CJJ d;
    public InterfaceC2232761CKh e;
    public WeakReference<View> f;
    public final /* synthetic */ C2232811CKm g;

    @Override // X.AbstractC2232801CKl
    public final C1CJJ LIZJ() {
        return this.d;
    }

    @Override // X.AbstractC2232801CKl
    public final MenuInflater LIZLLL() {
        return new C2232471CJe(this.c);
    }

    @Override // X.AbstractC2232801CKl
    public final boolean LJII() {
        return this.g.LJFF.s;
    }

    @Override // X.AbstractC2232801CKl
    public final View LIZIZ() {
        WeakReference<View> weakReference = this.f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.AbstractC2232801CKl
    public final CharSequence LJ() {
        return this.g.LJFF.getSubtitle();
    }

    @Override // X.AbstractC2232801CKl
    public final CharSequence LJFF() {
        return this.g.LJFF.getTitle();
    }

    @Override // X.AbstractC2232801CKl
    public final void LJI() {
        if (this.g.LJIIIIZZ != this) {
            return;
        }
        this.d.stopDispatchingItemsChanged();
        try {
            this.e.LIZJ(this, this.d);
        } finally {
            this.d.startDispatchingItemsChanged();
        }
    }

    @Override // X.AbstractC2232801CKl
    public final void LIZ() {
        C2232811CKm c2232811CKm = this.g;
        if (c2232811CKm.LJIIIIZZ != this) {
            return;
        }
        boolean z = c2232811CKm.LJIILLIIL;
        boolean z2 = c2232811CKm.LJIIZILJ;
        if (!z && !z2) {
            this.e.LIZIZ(this);
        } else {
            c2232811CKm.LJIIIZ = this;
            c2232811CKm.LJIIJ = this.e;
        }
        this.e = null;
        this.g.LJIIZILJ(false);
        ActionBarContextView actionBarContextView = this.g.LJFF;
        if (actionBarContextView.k == null) {
            actionBarContextView.LJII();
        }
        this.g.LJ.LLJLLL().sendAccessibilityEvent(32);
        C2232811CKm c2232811CKm2 = this.g;
        c2232811CKm2.LIZJ.setHideOnContentScrollEnabled(c2232811CKm2.LJIL);
        this.g.LJIIIIZZ = null;
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIJ(CharSequence charSequence) {
        this.g.LJFF.setSubtitle(charSequence);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIL(CharSequence charSequence) {
        this.g.LJFF.setTitle(charSequence);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIIIZZ(View view) {
        this.g.LJFF.setCustomView(view);
        this.f = new WeakReference<>(view);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIIZ(int i) {
        LJIIJ(this.g.LIZ.getResources().getString(i));
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIJJI(int i) {
        LJIIL(this.g.LIZ.getResources().getString(i));
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIILIIL(boolean z) {
        this.b = z;
        this.g.LJFF.setTitleOptional(z);
    }

    @Override // X.C1CJP
    public final void onMenuModeChange(C1CJJ c1cjj) {
        if (this.e == null) {
            return;
        }
        LJI();
        ActionMenuPresenter actionMenuPresenter = this.g.LJFF.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.LIZLLL();
        }
    }

    @Override // X.C1CJP
    public final boolean onMenuItemSelected(C1CJJ c1cjj, MenuItem menuItem) {
        InterfaceC2232761CKh interfaceC2232761CKh = this.e;
        if (interfaceC2232761CKh != null) {
            return interfaceC2232761CKh.LIZ(this, menuItem);
        }
        return false;
    }

    public C2232751CKg(C2232811CKm c2232811CKm, Context context, C1CL1 c1cl1) {
        this.g = c2232811CKm;
        this.c = context;
        this.e = c1cl1;
        C1CJJ c1cjj = new C1CJJ(context);
        c1cjj.setDefaultShowAsAction(1);
        this.d = c1cjj;
        c1cjj.setCallback(this);
    }
}
