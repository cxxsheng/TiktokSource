package X;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* renamed from: X.1CKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232791CKk extends ActionMode {
    public final Context LIZ;
    public final AbstractC2232801CKl LIZIZ;

    @Override // android.view.ActionMode
    public final void finish() {
        this.LIZIZ.LIZ();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.LIZIZ.LJ();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.LIZIZ.a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.LIZIZ.LJFF();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.LIZIZ.b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.LIZIZ.LJI();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.LIZIZ.LJII();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new C1CJZ(this.LIZ, this.LIZIZ.LIZJ());
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.LIZIZ.LJIIIIZZ(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.LIZIZ.LJIIIZ(i);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.LIZIZ.a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.LIZIZ.LJIIJJI(i);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.LIZIZ.LJIILIIL(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.LIZIZ.LJIIJ(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.LIZIZ.LJIIL(charSequence);
    }

    public C2232791CKk(Context context, AbstractC2232801CKl abstractC2232801CKl) {
        this.LIZ = context;
        this.LIZIZ = abstractC2232801CKl;
    }
}
