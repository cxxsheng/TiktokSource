package X;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: X.1CJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232461CJd {
    public final Menu LIZ;
    public int LIZIZ = 0;
    public int LIZJ = 0;
    public int LIZLLL = 0;
    public int LJ = 0;
    public boolean LJFF = true;
    public boolean LJI = true;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public CharSequence LJIIJ;
    public CharSequence LJIIJJI;
    public int LJIIL;
    public char LJIILIIL;
    public int LJIILJJIL;
    public char LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public String LJJ;
    public String LJJI;
    public C1CJO LJJIFFI;
    public CharSequence LJJII;
    public CharSequence LJJIII;
    public ColorStateList LJJIIJ;
    public PorterDuff.Mode LJJIIJZLJL;
    public final /* synthetic */ C2232471CJe LJJIIZ;

    public final void LIZ(MenuItem menuItem) {
        boolean z;
        Object objNewInstance;
        MenuItem enabled = menuItem.setChecked(this.LJIJ).setVisible(this.LJIJI).setEnabled(this.LJIJJ);
        boolean z2 = false;
        if (this.LJIIZILJ >= 1) {
            z = true;
        } else {
            z = false;
        }
        enabled.setCheckable(z).setTitleCondensed(this.LJIIJJI).setIcon(this.LJIIL);
        int i = this.LJIJJLI;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.LJJI != null) {
            if (!this.LJJIIZ.LIZJ.isRestricted()) {
                C2232471CJe c2232471CJe = this.LJJIIZ;
                if (c2232471CJe.LIZLLL == null) {
                    c2232471CJe.LIZLLL = C2232471CJe.LIZ(c2232471CJe.LIZJ);
                }
                final Object obj = c2232471CJe.LIZLLL;
                final String str = this.LJJI;
                menuItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(obj, str) { // from class: X.1CHk
                    public static final Class<?>[] LIZJ = {MenuItem.class};
                    public final Object LIZ;
                    public final Method LIZIZ;

                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem2) {
                        try {
                            if (this.LIZIZ.getReturnType() == Boolean.TYPE) {
                                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZIZ, this.LIZ, new Object[]{menuItem2})).booleanValue();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZIZ, this.LIZ, new Object[]{menuItem2});
                            return true;
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }

                    {
                        this.LIZ = obj;
                        Class<?> cls = obj.getClass();
                        try {
                            this.LIZIZ = cls.getMethod(str, LIZJ);
                        } catch (Exception e) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Couldn't resolve menu item onClick handler ");
                            sb.append(str);
                            sb.append(" in class ");
                            sb.append(cls.getName());
                            InflateException inflateException = new InflateException(StringBuilderCache.release(sb));
                            inflateException.initCause(e);
                            throw inflateException;
                        }
                    }
                });
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        if (this.LJIIZILJ >= 2) {
            if (menuItem instanceof C1CJK) {
                ((C1CJK) menuItem).LJFF(true);
            } else if (menuItem instanceof C1CJX) {
                C1CJX c1cjx = (C1CJX) menuItem;
                try {
                    if (c1cjx.LJ == null) {
                        c1cjx.LJ = c1cjx.LIZLLL.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c1cjx.LJ, c1cjx.LIZLLL, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }
        String str2 = this.LJJ;
        if (str2 != null) {
            Class<?>[] clsArr = C2232471CJe.LJ;
            C2232471CJe c2232471CJe2 = this.LJJIIZ;
            Object[] objArr = c2232471CJe2.LIZ;
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2, false, c2232471CJe2.LIZJ.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                objNewInstance = constructor.newInstance(objArr);
            } catch (Exception unused2) {
                objNewInstance = null;
            }
            menuItem.setActionView((View) objNewInstance);
            z2 = true;
        }
        int i2 = this.LJIL;
        if (i2 > 0 && !z2) {
            menuItem.setActionView(i2);
        }
        C1CJO c1cjo = this.LJJIFFI;
        if (c1cjo != null && (menuItem instanceof C1CJY)) {
            ((C1CJY) menuItem).LIZIZ(c1cjo);
        }
        CharSequence charSequence = this.LJJII;
        boolean z3 = menuItem instanceof C1CJY;
        if (z3) {
            ((C1CJY) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C2232481CJf.LJII(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.LJJIII;
        if (z3) {
            ((C1CJY) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C2232481CJf.LJIIL(menuItem, charSequence2);
        }
        char c = this.LJIILIIL;
        int i3 = this.LJIILJJIL;
        if (z3) {
            ((C1CJY) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C2232481CJf.LJI(menuItem, c, i3);
        }
        char c2 = this.LJIILL;
        int i4 = this.LJIILLIIL;
        if (z3) {
            ((C1CJY) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            C2232481CJf.LJIIJ(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.LJJIIJZLJL;
        if (mode != null) {
            if (z3) {
                ((C1CJY) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                C2232481CJf.LJIIIZ(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.LJJIIJ;
        if (colorStateList != null) {
            if (z3) {
                ((C1CJY) menuItem).setIconTintList(colorStateList);
            } else {
                if (Build.VERSION.SDK_INT < 26) {
                    return;
                }
                C2232481CJf.LJIIIIZZ(menuItem, colorStateList);
            }
        }
    }

    public C2232461CJd(C2232471CJe c2232471CJe, Menu menu) {
        this.LJJIIZ = c2232471CJe;
        this.LIZ = menu;
    }
}
