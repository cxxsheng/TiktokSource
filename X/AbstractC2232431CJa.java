package X;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.RenamedSimpleArrayMap;

/* renamed from: X.1CJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2232431CJa {
    public final Context LIZ;
    public RenamedSimpleArrayMap<C1CJY, MenuItem> LIZIZ;
    public RenamedSimpleArrayMap<InterfaceSubMenuC2232451CJc, SubMenu> LIZJ;

    public AbstractC2232431CJa(Context context) {
        this.LIZ = context;
    }

    public final MenuItem LIZJ(MenuItem menuItem) {
        if (menuItem instanceof C1CJY) {
            C1CJY c1cjy = (C1CJY) menuItem;
            if (this.LIZIZ == null) {
                this.LIZIZ = new RenamedSimpleArrayMap<>();
            }
            MenuItem menuItem2 = this.LIZIZ.get(menuItem);
            if (menuItem2 == null) {
                C1CJX c1cjx = new C1CJX(this.LIZ, c1cjy);
                this.LIZIZ.put(c1cjy, c1cjx);
                return c1cjx;
            }
            return menuItem2;
        }
        return menuItem;
    }

    public final SubMenu LIZLLL(SubMenu subMenu) {
        if (subMenu instanceof InterfaceSubMenuC2232451CJc) {
            InterfaceSubMenuC2232451CJc interfaceSubMenuC2232451CJc = (InterfaceSubMenuC2232451CJc) subMenu;
            if (this.LIZJ == null) {
                this.LIZJ = new RenamedSimpleArrayMap<>();
            }
            SubMenu subMenu2 = this.LIZJ.get(interfaceSubMenuC2232451CJc);
            if (subMenu2 == null) {
                SubMenuC2232441CJb subMenuC2232441CJb = new SubMenuC2232441CJb(this.LIZ, interfaceSubMenuC2232451CJc);
                this.LIZJ.put(interfaceSubMenuC2232451CJc, subMenuC2232441CJb);
                return subMenuC2232441CJb;
            }
            return subMenu2;
        }
        return subMenu;
    }
}
