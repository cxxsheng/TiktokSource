package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.RenamedSimpleArrayMap;

/* renamed from: X.1CJZ, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CJZ extends AbstractC2232431CJa implements Menu {
    public final C1CJW LIZLLL;

    @Override // android.view.Menu
    public final void close() {
        this.LIZLLL.close();
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.LIZLLL.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final int size() {
        return this.LIZLLL.size();
    }

    @Override // android.view.Menu
    public final void clear() {
        RenamedSimpleArrayMap<C1CJY, MenuItem> renamedSimpleArrayMap = this.LIZIZ;
        if (renamedSimpleArrayMap != null) {
            renamedSimpleArrayMap.clear();
        }
        RenamedSimpleArrayMap<InterfaceSubMenuC2232451CJc, SubMenu> renamedSimpleArrayMap2 = this.LIZJ;
        if (renamedSimpleArrayMap2 != null) {
            renamedSimpleArrayMap2.clear();
        }
        this.LIZLLL.clear();
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.LIZLLL.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return LIZJ(this.LIZLLL.add(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return LIZLLL(this.LIZLLL.addSubMenu(i));
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return LIZJ(this.LIZLLL.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return LIZJ(this.LIZLLL.getItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return LIZJ(this.LIZLLL.add(charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return LIZLLL(this.LIZLLL.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (this.LIZIZ != null) {
            int i2 = 0;
            while (i2 < this.LIZIZ.size()) {
                if (this.LIZIZ.keyAt(i2).getGroupId() == i) {
                    this.LIZIZ.removeAt(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.LIZLLL.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (this.LIZIZ != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.LIZIZ.size()) {
                    break;
                }
                if (this.LIZIZ.keyAt(i2).getItemId() == i) {
                    this.LIZIZ.removeAt(i2);
                    break;
                }
                i2++;
            }
        }
        this.LIZLLL.removeItem(i);
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.LIZLLL.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return this.LIZLLL.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        this.LIZLLL.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        this.LIZLLL.setGroupVisible(i, z);
    }

    public C1CJZ(Context context, C1CJW c1cjw) {
        super(context);
        if (c1cjw != null) {
            this.LIZLLL = c1cjw;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.LIZLLL.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        this.LIZLLL.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return LIZJ(this.LIZLLL.add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return LIZLLL(this.LIZLLL.addSubMenu(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return LIZJ(this.LIZLLL.add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return LIZLLL(this.LIZLLL.addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2;
        if (menuItemArr != null) {
            menuItemArr2 = new MenuItem[menuItemArr.length];
        } else {
            menuItemArr2 = null;
        }
        int iAddIntentOptions = this.LIZLLL.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = LIZJ(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }
}
