package X;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionMenuPresenter;
import java.lang.ref.WeakReference;

/* renamed from: X.1CKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232741CKf extends AbstractC2232801CKl implements C1CJP {
    public final Context c;
    public final ActionBarContextView d;
    public final InterfaceC2232761CKh e;
    public WeakReference<View> f;
    public boolean g;
    public final C1CJJ h;

    @Override // X.AbstractC2232801CKl
    public final C1CJJ LIZJ() {
        return this.h;
    }

    @Override // X.AbstractC2232801CKl
    public final CharSequence LJ() {
        return this.d.getSubtitle();
    }

    @Override // X.AbstractC2232801CKl
    public final CharSequence LJFF() {
        return this.d.getTitle();
    }

    @Override // X.AbstractC2232801CKl
    public final void LJI() {
        this.e.LIZJ(this, this.h);
    }

    @Override // X.AbstractC2232801CKl
    public final boolean LJII() {
        return this.d.s;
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
    public final MenuInflater LIZLLL() {
        return new C2232471CJe(this.d.getContext());
    }

    @Override // X.AbstractC2232801CKl
    public final void LIZ() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.d.sendAccessibilityEvent(32);
        this.e.LIZIZ(this);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIJ(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIL(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIILIIL(boolean z) {
        this.b = z;
        this.d.setTitleOptional(z);
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIIZ(int i) {
        LJIIJ(this.c.getString(i));
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIJJI(int i) {
        LJIIL(this.c.getString(i));
    }

    @Override // X.C1CJP
    public final void onMenuModeChange(C1CJJ c1cjj) {
        LJI();
        ActionMenuPresenter actionMenuPresenter = this.d.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.LIZLLL();
        }
    }

    @Override // X.AbstractC2232801CKl
    public final void LJIIIIZZ(View view) {
        WeakReference<View> weakReference;
        this.d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference<>(view);
        } else {
            weakReference = null;
        }
        this.f = weakReference;
    }

    @Override // X.C1CJP
    public final boolean onMenuItemSelected(C1CJJ c1cjj, MenuItem menuItem) {
        return this.e.LIZ(this, menuItem);
    }

    public C2232741CKf(Context context, ActionBarContextView actionBarContextView, InterfaceC2232761CKh interfaceC2232761CKh) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = interfaceC2232761CKh;
        C1CJJ c1cjj = new C1CJJ(actionBarContextView.getContext());
        c1cjj.setDefaultShowAsAction(1);
        this.h = c1cjj;
        c1cjj.setCallback(this);
    }
}
