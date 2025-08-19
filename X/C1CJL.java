package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1CJL, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJL extends C1CJJ implements SubMenu {
    public C1CJK mItem;
    public C1CJJ mParentMenu;

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.mItem;
    }

    public Menu getParentMenu() {
        return this.mParentMenu;
    }

    @Override // X.C1CJJ
    public C1CJJ getRootMenu() {
        return this.mParentMenu.getRootMenu();
    }

    @Override // X.C1CJJ
    public boolean isGroupDividerEnabled() {
        return this.mParentMenu.isGroupDividerEnabled();
    }

    @Override // X.C1CJJ
    public boolean isQwertyMode() {
        return this.mParentMenu.isQwertyMode();
    }

    @Override // X.C1CJJ
    public boolean isShortcutsVisible() {
        return this.mParentMenu.isShortcutsVisible();
    }

    @Override // X.C1CJJ
    public String getActionViewStatesKey() {
        int i;
        C1CJK c1cjk = this.mItem;
        if (c1cjk != null && (i = c1cjk.LIZ) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.getActionViewStatesKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @Override // X.C1CJJ
    public boolean collapseItemActionView(C1CJK c1cjk) {
        return this.mParentMenu.collapseItemActionView(c1cjk);
    }

    @Override // X.C1CJJ
    public boolean expandItemActionView(C1CJK c1cjk) {
        return this.mParentMenu.expandItemActionView(c1cjk);
    }

    @Override // X.C1CJJ
    public void setCallback(C1CJP c1cjp) {
        this.mParentMenu.setCallback(c1cjp);
    }

    @Override // X.C1CJJ, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.mParentMenu.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        super.setHeaderIconInt(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        super.setHeaderTitleInt(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        super.setHeaderViewInt(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.mItem.setIcon(i);
        return this;
    }

    @Override // X.C1CJJ, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.mParentMenu.setQwertyMode(z);
    }

    @Override // X.C1CJJ
    public void setShortcutsVisible(boolean z) {
        this.mParentMenu.setShortcutsVisible(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        super.setHeaderIconInt(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        super.setHeaderTitleInt(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.mItem.setIcon(drawable);
        return this;
    }

    @Override // X.C1CJJ
    public boolean dispatchMenuItemSelected(C1CJJ c1cjj, MenuItem menuItem) {
        if (!super.dispatchMenuItemSelected(c1cjj, menuItem) && !this.mParentMenu.dispatchMenuItemSelected(c1cjj, menuItem)) {
            return false;
        }
        return true;
    }

    public C1CJL(Context context, C1CJJ c1cjj, C1CJK c1cjk) {
        super(context);
        this.mParentMenu = c1cjj;
        this.mItem = c1cjk;
    }
}
