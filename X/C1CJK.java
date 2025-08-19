package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;

/* renamed from: X.1CJK, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CJK implements C1CJY {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public CharSequence LJ;
    public CharSequence LJFF;
    public Intent LJI;
    public char LJII;
    public char LJIIIZ;
    public Drawable LJIIJJI;
    public int LJIIL;
    public final C1CJJ LJIILIIL;
    public C1CJL LJIILJJIL;
    public MenuItem.OnMenuItemClickListener LJIILL;
    public CharSequence LJIILLIIL;
    public CharSequence LJIIZILJ;
    public ColorStateList LJIJ;
    public PorterDuff.Mode LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public int LJJI;
    public View LJJIFFI;
    public C1CJO LJJII;
    public MenuItem.OnActionExpandListener LJJIII;
    public boolean LJJIIJ;
    public ContextMenu.ContextMenuInfo LJJIIJZLJL;
    public int LJIIIIZZ = 4096;
    public int LJIIJ = 4096;
    public int LJJ = 16;

    @Override // X.C1CJY
    public final C1CJO LIZ() {
        return this.LJJII;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.LJIIJ;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.LJIIIZ;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.LJIILLIIL;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.LIZIZ;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.LJIJ;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.LJIJI;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.LJI;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.LIZ;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.LJIIIIZZ;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.LJII;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.LIZJ;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.LJIILJJIL;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.LJ;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.LJIIZILJ;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.LJJIIJ;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.LJFF;
        if (charSequence == null) {
            return this.LJ;
        }
        return charSequence;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        if (this.LJIILJJIL != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.LJJ & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.LJJ & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.LJJ & 16) != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        CharSequence charSequence = this.LJ;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public final boolean LJ() {
        C1CJO c1cjo;
        if ((this.LJJI & 8) == 0) {
            return false;
        }
        if (this.LJJIFFI == null && (c1cjo = this.LJJII) != null) {
            this.LJJIFFI = c1cjo.LIZLLL(this);
        }
        if (this.LJJIFFI == null) {
            return false;
        }
        return true;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.LJJI & 8) == 0) {
            return false;
        }
        if (this.LJJIFFI == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.LJJIII;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.LJIILIIL.collapseItemActionView(this);
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final boolean expandActionView() {
        if (!LJ()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.LJJIII;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
            return false;
        }
        return this.LJIILIIL.expandItemActionView(this);
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final View getActionView() {
        View view = this.LJJIFFI;
        if (view != null) {
            return view;
        }
        C1CJO c1cjo = this.LJJII;
        if (c1cjo != null) {
            View viewLIZLLL = c1cjo.LIZLLL(this);
            this.LJJIFFI = viewLIZLLL;
            return viewLIZLLL;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.LJIIJJI;
        if (drawable != null) {
            return LIZLLL(drawable);
        }
        if (this.LJIIL != 0) {
            Drawable drawable2 = AppCompatResources.getDrawable(this.LJIILIIL.getContext(), this.LJIIL);
            this.LJIIL = 0;
            this.LJIIJJI = drawable2;
            return LIZLLL(drawable2);
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        C1CJO c1cjo = this.LJJII;
        if (c1cjo != null && c1cjo.LJI()) {
            if ((this.LJJ & 8) == 0 && this.LJJII.LIZIZ()) {
                return true;
            }
            return false;
        }
        if ((this.LJJ & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.LJI = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.LJJIII = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.LJIILL = onMenuItemClickListener;
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public final void LJFF(boolean z) {
        int i;
        int i2 = this.LJJ & (-5);
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        this.LJJ = i | i2;
    }

    public final void LJI(boolean z) {
        if (z) {
            this.LJJ |= 32;
        } else {
            this.LJJ &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.LJJ;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.LJJ = i2;
        if (i != i2) {
            this.LJIILIIL.onItemsChanged(false);
        }
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final C1CJY setContentDescription(CharSequence charSequence) {
        this.LJIILLIIL = charSequence;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.LJIIL = 0;
        this.LJIIJJI = drawable;
        this.LJIL = true;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.LJIJ = colorStateList;
        this.LJIJJ = true;
        this.LJIL = true;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.LJIJI = mode;
        this.LJIJJLI = true;
        this.LJIL = true;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.LJII == c) {
            return this;
        }
        this.LJII = c;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.LJ = charSequence;
        this.LJIILIIL.onItemsChanged(false);
        C1CJL c1cjl = this.LJIILJJIL;
        if (c1cjl != null) {
            c1cjl.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.LJFF = charSequence;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final C1CJY setTooltipText(CharSequence charSequence) {
        this.LJIIZILJ = charSequence;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY
    public final C1CJY LIZIZ(C1CJO c1cjo) {
        this.LJJIFFI = null;
        this.LJJII = c1cjo;
        this.LJIILIIL.onItemsChanged(true);
        C1CJO c1cjo2 = this.LJJII;
        if (c1cjo2 != null) {
            c1cjo2.LJII(new C1CJQ(this));
        }
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.LJJIFFI = view;
        this.LJJII = null;
        if (view != null && view.getId() == -1 && (i = this.LIZ) > 0) {
            view.setId(i);
        }
        this.LJIILIIL.onItemActionRequestChanged(this);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i;
        int i2 = this.LJJ;
        if ((i2 & 4) != 0) {
            this.LJIILIIL.setExclusiveItemChecked(this);
        } else {
            int i3 = i2 & (-3);
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            int i4 = i | i3;
            this.LJJ = i4;
            if (i2 != i4) {
                this.LJIILIIL.onItemsChanged(false);
                return this;
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        if (z) {
            this.LJJ |= 16;
        } else {
            this.LJJ &= -17;
        }
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.LJIIJJI = null;
        this.LJIIL = i;
        this.LJIL = true;
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.LJJI = i;
        this.LJIILIIL.onItemActionRequestChanged(this);
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.LJIILIIL.getContext().getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i;
        int i2 = this.LJJ;
        int i3 = i2 & (-9);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        int i4 = i | i3;
        this.LJJ = i4;
        if (i2 != i4) {
            this.LJIILIIL.onItemVisibleChanged(this);
        }
        return this;
    }

    public final Drawable LIZLLL(Drawable drawable) {
        if (drawable != null && this.LJIL && (this.LJIJJ || this.LJIJJLI)) {
            DrawableCompat.wrap(drawable);
            drawable = drawable.mutate();
            if (this.LJIJJ) {
                DrawableCompat.setTintList(drawable, this.LJIJ);
            }
            if (this.LJIJJLI) {
                DrawableCompat.setTintMode(drawable, this.LJIJI);
            }
            this.LJIL = false;
        }
        return drawable;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setActionView(int i) throws Throwable {
        int i2;
        Context context = this.LJIILIIL.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new LinearLayout(context), false);
        this.LJJIFFI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJJII = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getId() == -1 && (i2 = this.LIZ) > 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(i2);
        }
        this.LJIILIIL.onItemActionRequestChanged(this);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.LJIIIZ == c) {
            return this;
        }
        this.LJIIIZ = Character.toLowerCase(c);
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.LJII = c;
        this.LJIIIZ = Character.toLowerCase(c2);
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.LJIIIZ == c && this.LJIIJ == i) {
            return this;
        }
        this.LJIIIZ = Character.toLowerCase(c);
        this.LJIIJ = KeyEvent.normalizeMetaState(i);
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.LJII == c && this.LJIIIIZZ == i) {
            return this;
        }
        this.LJII = c;
        this.LJIIIIZZ = KeyEvent.normalizeMetaState(i);
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    public static void LIZJ(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // X.C1CJY, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.LJII = c;
        this.LJIIIIZZ = KeyEvent.normalizeMetaState(i);
        this.LJIIIZ = Character.toLowerCase(c2);
        this.LJIIJ = KeyEvent.normalizeMetaState(i2);
        this.LJIILIIL.onItemsChanged(false);
        return this;
    }

    public C1CJK(C1CJJ c1cjj, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.LJIILIIL = c1cjj;
        this.LIZ = i2;
        this.LIZIZ = i;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = charSequence;
        this.LJJI = i5;
    }
}
