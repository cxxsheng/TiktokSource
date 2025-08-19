package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.widget.TintTypedArray;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1CJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232471CJe extends MenuInflater {
    public static final Class<?>[] LJ;
    public static final Class<?>[] LJFF;
    public final Object[] LIZ;
    public final Object[] LIZIZ;
    public final Context LIZJ;
    public Object LIZLLL;

    static {
        Class<?>[] clsArr = {Context.class};
        LJ = clsArr;
        LJFF = clsArr;
    }

    public C2232471CJe(Context context) {
        super(context);
        this.LIZJ = context;
        Object[] objArr = {context};
        this.LIZ = objArr;
        this.LIZIZ = objArr;
    }

    public static Object LIZ(Object obj) {
        if (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) {
            return LIZ(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof C1CJW)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                layout = this.LIZJ.getResources().getLayout(i);
                LIZIZ(layout, Xml.asAttributeSet(layout), menu);
                layout.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    public final void LIZIZ(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        char cCharAt;
        char cCharAt2;
        ColorStateList colorStateList;
        Object objNewInstance;
        C2232461CJd c2232461CJd = new C2232461CJd(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            int i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    int next = xmlPullParser.next();
                    boolean z = false;
                    boolean z2 = false;
                    String str = null;
                    while (next != 1) {
                        if (next != i) {
                            if (next == 3) {
                                String name2 = xmlPullParser.getName();
                                if (z2 && name2.equals(str)) {
                                    z2 = false;
                                    str = null;
                                } else if (name2.equals("group")) {
                                    c2232461CJd.LIZIZ = 0;
                                    c2232461CJd.LIZJ = 0;
                                    c2232461CJd.LIZLLL = 0;
                                    c2232461CJd.LJ = 0;
                                    c2232461CJd.LJFF = true;
                                    c2232461CJd.LJI = true;
                                } else if (name2.equals("item")) {
                                    if (!c2232461CJd.LJII) {
                                        C1CJO c1cjo = c2232461CJd.LJJIFFI;
                                        if (c1cjo != null && c1cjo.LIZ()) {
                                            c2232461CJd.LJII = true;
                                            c2232461CJd.LIZ(c2232461CJd.LIZ.addSubMenu(c2232461CJd.LIZIZ, c2232461CJd.LJIIIIZZ, c2232461CJd.LJIIIZ, c2232461CJd.LJIIJ).getItem());
                                        } else {
                                            c2232461CJd.LJII = true;
                                            c2232461CJd.LIZ(c2232461CJd.LIZ.add(c2232461CJd.LIZIZ, c2232461CJd.LJIIIIZZ, c2232461CJd.LJIIIZ, c2232461CJd.LJIIJ));
                                        }
                                    }
                                } else if (name2.equals("menu")) {
                                    z = true;
                                }
                            }
                        } else if (!z2) {
                            String name3 = xmlPullParser.getName();
                            if (name3.equals("group")) {
                                TypedArray typedArrayObtainStyledAttributes = c2232461CJd.LJJIIZ.LIZJ.obtainStyledAttributes(attributeSet, new int[]{R.attr.enabled, R.attr.id, R.attr.visible, R.attr.menuCategory, R.attr.orderInCategory, R.attr.checkableBehavior});
                                c2232461CJd.LIZIZ = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                                c2232461CJd.LIZJ = typedArrayObtainStyledAttributes.getInt(3, 0);
                                c2232461CJd.LIZLLL = typedArrayObtainStyledAttributes.getInt(4, 0);
                                c2232461CJd.LJ = typedArrayObtainStyledAttributes.getInt(5, 0);
                                c2232461CJd.LJFF = typedArrayObtainStyledAttributes.getBoolean(2, true);
                                c2232461CJd.LJI = typedArrayObtainStyledAttributes.getBoolean(0, true);
                                typedArrayObtainStyledAttributes.recycle();
                            } else if (name3.equals("item")) {
                                TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(c2232461CJd.LJJIIZ.LIZJ, attributeSet, new int[]{R.attr.icon, R.attr.enabled, R.attr.id, R.attr.checked, R.attr.visible, R.attr.menuCategory, R.attr.orderInCategory, R.attr.title, R.attr.titleCondensed, R.attr.alphabeticShortcut, R.attr.numericShortcut, R.attr.checkable, R.attr.onClick, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040102, com.ss.android.ugc.aweme.R.attr.__res_0x7f040103, com.ss.android.ugc.aweme.R.attr.__res_0x7f040121, com.ss.android.ugc.aweme.R.attr.__res_0x7f040429, com.ss.android.ugc.aweme.R.attr.__res_0x7f040695, com.ss.android.ugc.aweme.R.attr.__res_0x7f040696, com.ss.android.ugc.aweme.R.attr.__res_0x7f040961, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a92, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e07});
                                c2232461CJd.LJIIIIZZ = tintTypedArrayObtainStyledAttributes.getResourceId(2, 0);
                                int i2 = tintTypedArrayObtainStyledAttributes.getInt(5, c2232461CJd.LIZJ);
                                c2232461CJd.LJIIIZ = (tintTypedArrayObtainStyledAttributes.getInt(6, c2232461CJd.LIZLLL) & 65535) | (i2 & (-65536));
                                c2232461CJd.LJIIJ = tintTypedArrayObtainStyledAttributes.getText(7);
                                c2232461CJd.LJIIJJI = tintTypedArrayObtainStyledAttributes.getText(8);
                                c2232461CJd.LJIIL = tintTypedArrayObtainStyledAttributes.getResourceId(0, 0);
                                String strLJ = tintTypedArrayObtainStyledAttributes.LJ(9);
                                if (strLJ == null) {
                                    cCharAt = 0;
                                } else {
                                    cCharAt = strLJ.charAt(0);
                                }
                                c2232461CJd.LJIILIIL = cCharAt;
                                c2232461CJd.LJIILJJIL = tintTypedArrayObtainStyledAttributes.getInt(16, 4096);
                                String strLJ2 = tintTypedArrayObtainStyledAttributes.LJ(10);
                                if (strLJ2 == null) {
                                    cCharAt2 = 0;
                                } else {
                                    cCharAt2 = strLJ2.charAt(0);
                                }
                                c2232461CJd.LJIILL = cCharAt2;
                                c2232461CJd.LJIILLIIL = tintTypedArrayObtainStyledAttributes.getInt(20, 4096);
                                if (tintTypedArrayObtainStyledAttributes.hasValue(11)) {
                                    c2232461CJd.LJIIZILJ = tintTypedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
                                } else {
                                    c2232461CJd.LJIIZILJ = c2232461CJd.LJ;
                                }
                                c2232461CJd.LJIJ = tintTypedArrayObtainStyledAttributes.getBoolean(3, false);
                                c2232461CJd.LJIJI = tintTypedArrayObtainStyledAttributes.getBoolean(4, c2232461CJd.LJFF);
                                c2232461CJd.LJIJJ = tintTypedArrayObtainStyledAttributes.getBoolean(1, c2232461CJd.LJI);
                                c2232461CJd.LJIJJLI = tintTypedArrayObtainStyledAttributes.getInt(21, -1);
                                c2232461CJd.LJJI = tintTypedArrayObtainStyledAttributes.LJ(12);
                                c2232461CJd.LJIL = tintTypedArrayObtainStyledAttributes.getResourceId(13, 0);
                                c2232461CJd.LJJ = tintTypedArrayObtainStyledAttributes.LJ(15);
                                String strLJ3 = tintTypedArrayObtainStyledAttributes.LJ(14);
                                if (strLJ3 != null && c2232461CJd.LJIL == 0 && c2232461CJd.LJJ == null) {
                                    Class<?>[] clsArr = LJFF;
                                    C2232471CJe c2232471CJe = c2232461CJd.LJJIIZ;
                                    Object[] objArr = c2232471CJe.LIZIZ;
                                    try {
                                        Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLJ3, false, c2232471CJe.LIZJ.getClassLoader()).getConstructor(clsArr);
                                        constructor.setAccessible(true);
                                        objNewInstance = constructor.newInstance(objArr);
                                    } catch (Exception unused) {
                                        objNewInstance = null;
                                    }
                                    c2232461CJd.LJJIFFI = (C1CJO) objNewInstance;
                                } else {
                                    c2232461CJd.LJJIFFI = null;
                                }
                                c2232461CJd.LJJII = tintTypedArrayObtainStyledAttributes.getText(17);
                                c2232461CJd.LJJIII = tintTypedArrayObtainStyledAttributes.getText(22);
                                if (tintTypedArrayObtainStyledAttributes.hasValue(19)) {
                                    c2232461CJd.LJJIIJZLJL = C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(19, -1), c2232461CJd.LJJIIJZLJL);
                                    colorStateList = null;
                                } else {
                                    colorStateList = null;
                                    c2232461CJd.LJJIIJZLJL = null;
                                }
                                if (tintTypedArrayObtainStyledAttributes.hasValue(18)) {
                                    c2232461CJd.LJJIIJ = tintTypedArrayObtainStyledAttributes.getColorStateList(18);
                                } else {
                                    c2232461CJd.LJJIIJ = colorStateList;
                                }
                                tintTypedArrayObtainStyledAttributes.recycle();
                                c2232461CJd.LJII = false;
                            } else if (name3.equals("menu")) {
                                c2232461CJd.LJII = true;
                                SubMenu subMenuAddSubMenu = c2232461CJd.LIZ.addSubMenu(c2232461CJd.LIZIZ, c2232461CJd.LJIIIIZZ, c2232461CJd.LJIIIZ, c2232461CJd.LJIIJ);
                                c2232461CJd.LIZ(subMenuAddSubMenu.getItem());
                                LIZIZ(xmlPullParser, attributeSet, subMenuAddSubMenu);
                            } else {
                                str = name3;
                                z2 = true;
                            }
                        }
                        next = xmlPullParser.next();
                        i = 2;
                        if (z) {
                            return;
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expecting menu, got ");
                    sb.append(name);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        throw new RuntimeException("Unexpected end of document");
    }
}
