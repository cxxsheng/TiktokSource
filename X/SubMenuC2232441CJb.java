package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: X.1CJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class SubMenuC2232441CJb extends C1CJZ implements SubMenu {
    public final InterfaceSubMenuC2232451CJc LJ;

    @Override // android.view.SubMenu
    public final void clearHeader() {
        this.LJ.clearHeader();
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return LIZJ(this.LJ.getItem());
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        this.LJ.setHeaderIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        this.LJ.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        this.LJ.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.LJ.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        this.LJ.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        this.LJ.setHeaderTitle(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.LJ.setIcon(i);
        return this;
    }

    public SubMenuC2232441CJb(Context context, InterfaceSubMenuC2232451CJc interfaceSubMenuC2232451CJc) {
        super(context, interfaceSubMenuC2232451CJc);
        this.LJ = interfaceSubMenuC2232451CJc;
    }
}
