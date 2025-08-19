package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.collection.RenamedLongSparseArray;
import androidx.collection.RenamedLruCache;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1CII, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CII {
    public static C1CII LJIIIIZZ;
    public WeakHashMap<Context, RenamedSparseArrayCompat<ColorStateList>> LIZ;
    public RenamedSimpleArrayMap<String, InterfaceC2232111CHu> LIZIZ;
    public RenamedSparseArrayCompat<String> LIZJ;
    public final WeakHashMap<Context, RenamedLongSparseArray<WeakReference<Drawable.ConstantState>>> LIZLLL = new WeakHashMap<>(0);
    public TypedValue LJ;
    public boolean LJFF;
    public C1CIM LJI;
    public static final PorterDuff.Mode LJII = PorterDuff.Mode.SRC_IN;
    public static final C2232121CHv LJIIIZ = new RenamedLruCache<Integer, PorterDuffColorFilter>() { // from class: X.1CHv
    };

    public static synchronized C1CII LIZLLL() {
        if (LJIIIIZZ == null) {
            C1CII c1cii = new C1CII();
            LJIIIIZZ = c1cii;
            LJIIIZ(c1cii);
        }
        return LJIIIIZZ;
    }

    public final synchronized void LJIILIIL(C1CIJ c1cij) {
        this.LJI = c1cij;
    }

    public final synchronized void LJIIJJI(Context context) {
        RenamedLongSparseArray<WeakReference<Drawable.ConstantState>> renamedLongSparseArray = this.LIZLLL.get(context);
        if (renamedLongSparseArray != null) {
            renamedLongSparseArray.clear();
        }
    }

    public static void LJIIIZ(C1CII c1cii) {
        if (Build.VERSION.SDK_INT < 24) {
            c1cii.LIZ("vector", new InterfaceC2232111CHu() { // from class: X.1CIF
                @Override // X.InterfaceC2232111CHu
                public final Drawable LIZ(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
                    try {
                        Resources resources = context.getResources();
                        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
                        vectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
                        return vectorDrawableCompat;
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
            c1cii.LIZ("animated-vector", new InterfaceC2232111CHu() { // from class: X.1CIE
                @Override // X.InterfaceC2232111CHu
                public final Drawable LIZ(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
                    try {
                        Resources resources = context.getResources();
                        C1CI9 c1ci9 = new C1CI9(context);
                        c1ci9.inflate(resources, xmlPullParser, attributeSet, theme);
                        return c1ci9;
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
            c1cii.LIZ("animated-selector", new InterfaceC2232111CHu() { // from class: X.1CIL
                @Override // X.InterfaceC2232111CHu
                public final Drawable LIZ(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
                    try {
                        return AnimatedStateListDrawableCompat.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
            c1cii.LIZ("drawable", new InterfaceC2232111CHu() { // from class: X.1CHt
                @Override // X.InterfaceC2232111CHu
                public final Drawable LIZ(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
                    String classAttribute = attributeSet.getClassAttribute();
                    if (classAttribute != null) {
                        try {
                            Drawable drawable = (Drawable) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C2232101CHt.class.getClassLoader(), classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                            return drawable;
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                    return null;
                }
            });
        }
    }

    public final synchronized Drawable LJFF(Context context, int i) {
        return LJI(context, i, false);
    }

    public final void LIZ(String str, InterfaceC2232111CHu interfaceC2232111CHu) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new RenamedSimpleArrayMap<>();
        }
        this.LIZIZ.put(str, interfaceC2232111CHu);
    }

    public final synchronized Drawable LJIIL(Context context, int i) {
        Drawable drawableLJIIJ;
        drawableLJIIJ = LJIIJ(i, context);
        drawableLJIIJ.getClass();
        return LJIILJJIL(context, i, false, drawableLJIIJ);
    }

    public static synchronized PorterDuffColorFilter LJII(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C2232121CHv c2232121CHv = LJIIIZ;
        c2232121CHv.getClass();
        int i2 = (i + 31) * 31;
        porterDuffColorFilter = c2232121CHv.get(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            c2232121CHv.getClass();
            c2232121CHv.put(Integer.valueOf(i2 + mode.hashCode()), porterDuffColorFilter);
        }
        return porterDuffColorFilter;
    }

    public final synchronized Drawable LJ(long j, Context context) {
        RenamedLongSparseArray<WeakReference<Drawable.ConstantState>> renamedLongSparseArray = this.LIZLLL.get(context);
        if (renamedLongSparseArray == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReference = renamedLongSparseArray.get(j);
        if (weakReference != null) {
            Drawable.ConstantState constantState = weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            renamedLongSparseArray.remove(j);
        }
        return null;
    }

    public final Drawable LIZJ(int i, Context context) throws Resources.NotFoundException {
        LayerDrawable layerDrawableLIZJ;
        if (this.LJ == null) {
            this.LJ = new TypedValue();
        }
        TypedValue typedValue = this.LJ;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable drawableLJ = LJ(j, context);
        if (drawableLJ != null) {
            return drawableLJ;
        }
        if (this.LJI != null) {
            if (i == R.drawable.__res_0x7f080004) {
                layerDrawableLIZJ = new LayerDrawable(new Drawable[]{LJFF(context, R.drawable.__res_0x7f0802d8), LJFF(context, R.drawable.__res_0x7f0802d9)});
            } else {
                if (i == R.drawable.__res_0x7f0802de) {
                    layerDrawableLIZJ = C1CIJ.LIZJ(this, context, R.dimen.__res_0x7f0700bf);
                } else if (i == R.drawable.__res_0x7f0802dd) {
                    layerDrawableLIZJ = C1CIJ.LIZJ(this, context, R.dimen.__res_0x7f0700c0);
                } else if (i == R.drawable.__res_0x7f0802df) {
                    layerDrawableLIZJ = C1CIJ.LIZJ(this, context, R.dimen.__res_0x7f0700c1);
                } else {
                    return null;
                }
                if (layerDrawableLIZJ != null) {
                }
                return layerDrawableLIZJ;
            }
            layerDrawableLIZJ.setChangingConfigurations(typedValue.changingConfigurations);
            LIZIZ(context, j, layerDrawableLIZJ);
            return layerDrawableLIZJ;
        }
        return null;
    }

    public final synchronized ColorStateList LJIIIIZZ(Context context, int i) {
        ColorStateList colorStateList;
        RenamedSparseArrayCompat<ColorStateList> renamedSparseArrayCompat;
        WeakHashMap<Context, RenamedSparseArrayCompat<ColorStateList>> weakHashMap = this.LIZ;
        ColorStateList colorStateListLIZLLL = null;
        if (weakHashMap != null && (renamedSparseArrayCompat = weakHashMap.get(context)) != null) {
            colorStateList = renamedSparseArrayCompat.get(i);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            C1CIM c1cim = this.LJI;
            if (c1cim != null) {
                colorStateListLIZLLL = ((C1CIJ) c1cim).LIZLLL(i, context);
            }
            if (colorStateListLIZLLL != null) {
                if (this.LIZ == null) {
                    this.LIZ = new WeakHashMap<>();
                }
                RenamedSparseArrayCompat<ColorStateList> renamedSparseArrayCompat2 = this.LIZ.get(context);
                if (renamedSparseArrayCompat2 == null) {
                    renamedSparseArrayCompat2 = new RenamedSparseArrayCompat<>();
                    this.LIZ.put(context, renamedSparseArrayCompat2);
                }
                renamedSparseArrayCompat2.append(i, colorStateListLIZLLL);
            }
            colorStateList = colorStateListLIZLLL;
        }
        return colorStateList;
    }

    public final Drawable LJIIJ(int i, Context context) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        RenamedSimpleArrayMap<String, InterfaceC2232111CHu> renamedSimpleArrayMap = this.LIZIZ;
        if (renamedSimpleArrayMap == null || renamedSimpleArrayMap.isEmpty()) {
            return null;
        }
        RenamedSparseArrayCompat<String> renamedSparseArrayCompat = this.LIZJ;
        if (renamedSparseArrayCompat != null) {
            String str = renamedSparseArrayCompat.get(i);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.LIZIZ.get(str) == null)) {
                return null;
            }
        } else {
            this.LIZJ = new RenamedSparseArrayCompat<>();
        }
        if (this.LJ == null) {
            this.LJ = new TypedValue();
        }
        TypedValue typedValue = this.LJ;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable drawableLJ = LJ(j, context);
        if (drawableLJ != null) {
            return drawableLJ;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next == 2) {
                    String name = xml.getName();
                    this.LIZJ.append(i, name);
                    InterfaceC2232111CHu interfaceC2232111CHu = this.LIZIZ.get(name);
                    if (interfaceC2232111CHu != null) {
                        drawableLJ = interfaceC2232111CHu.LIZ(context, xml, attributeSetAsAttributeSet, context.getTheme());
                    }
                    if (drawableLJ != null) {
                        drawableLJ.setChangingConfigurations(typedValue.changingConfigurations);
                        LIZIZ(context, j, drawableLJ);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception unused) {
            }
        }
        if (drawableLJ == null) {
            this.LIZJ.append(i, "appcompat_skip_skip");
        }
        return drawableLJ;
    }

    public final synchronized void LIZIZ(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            RenamedLongSparseArray<WeakReference<Drawable.ConstantState>> renamedLongSparseArray = this.LIZLLL.get(context);
            if (renamedLongSparseArray == null) {
                renamedLongSparseArray = new RenamedLongSparseArray<>();
                this.LIZLLL.put(context, renamedLongSparseArray);
            }
            renamedLongSparseArray.put(j, new WeakReference<>(constantState));
        }
    }

    public final synchronized Drawable LJI(Context context, int i, boolean z) {
        Drawable drawableLJIIJ;
        if (!this.LJFF) {
            boolean z2 = true;
            this.LJFF = true;
            Drawable drawableLJFF = LJFF(context, R.drawable.__res_0x7f0802f2);
            if (drawableLJFF != null) {
                if (!(drawableLJFF instanceof VectorDrawableCompat) && !"android.graphics.drawable.VectorDrawable".equals(drawableLJFF.getClass().getName())) {
                    z2 = false;
                }
                if (z2) {
                }
            }
            this.LJFF = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
        drawableLJIIJ = LJIIJ(i, context);
        if (drawableLJIIJ == null) {
            drawableLJIIJ = LIZJ(i, context);
        }
        if (drawableLJIIJ == null) {
            drawableLJIIJ = ContextCompat.getDrawable(context, i);
        }
        if (drawableLJIIJ != null) {
            drawableLJIIJ = LJIILJJIL(context, i, z, drawableLJIIJ);
        }
        if (drawableLJIIJ != null) {
            Rect rect = C0XNE.LIZ;
        }
        return drawableLJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
        /*
            r6 = this;
            X.1CIM r1 = r6.LJI
            r5 = 0
            if (r1 == 0) goto L34
            X.1CIJ r1 = (X.C1CIJ) r1
            android.graphics.PorterDuff$Mode r3 = androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE
            int[] r0 = r1.LIZ
            boolean r0 = X.C1CIJ.LIZ(r8, r0)
            r2 = -1
            if (r0 == 0) goto L35
            r4 = 2130969279(0x7f0402bf, float:1.7547235E38)
        L15:
            r0 = 1
            r1 = -1
            if (r0 == 0) goto L34
        L19:
            boolean r0 = X.C0XNE.LIZ(r9)
            if (r0 == 0) goto L23
            android.graphics.drawable.Drawable r9 = r9.mutate()
        L23:
            int r0 = X.C1CIK.LIZJ(r4, r7)
            android.graphics.PorterDuffColorFilter r0 = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(r0, r3)
            r9.setColorFilter(r0)
            if (r1 == r2) goto L33
            r9.setAlpha(r1)
        L33:
            r5 = 1
        L34:
            return r5
        L35:
            int[] r0 = r1.LIZJ
            boolean r0 = X.C1CIJ.LIZ(r8, r0)
            if (r0 == 0) goto L41
            r4 = 2130969277(0x7f0402bd, float:1.7547231E38)
            goto L15
        L41:
            int[] r0 = r1.LIZLLL
            boolean r0 = X.C1CIJ.LIZ(r8, r0)
            if (r0 == 0) goto L50
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.MULTIPLY
        L4b:
            r4 = 16842801(0x1010031, float:2.3693695E-38)
            r1 = -1
            goto L19
        L50:
            r0 = 2131230742(0x7f080016, float:1.8077545E38)
            if (r8 != r0) goto L60
            r0 = 1109603123(0x42233333, float:40.8)
            int r1 = java.lang.Math.round(r0)
            r4 = 16842800(0x1010030, float:2.3693693E-38)
            goto L19
        L60:
            r0 = 2131230726(0x7f080006, float:1.8077513E38)
            if (r8 != r0) goto L34
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CII.LJIILL(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    public final Drawable LJIILJJIL(Context context, int i, boolean z, Drawable drawable) {
        PorterDuff.Mode mode;
        ColorStateList colorStateListLJIIIIZZ = LJIIIIZZ(context, i);
        if (colorStateListLJIIIIZZ != null) {
            if (C0XNE.LIZ(drawable)) {
                drawable = drawable.mutate();
            }
            DrawableCompat.wrap(drawable);
            DrawableCompat.setTintList(drawable, colorStateListLJIIIIZZ);
            if (this.LJI != null && i == R.drawable.__res_0x7f080022 && (mode = PorterDuff.Mode.MULTIPLY) != null) {
                DrawableCompat.setTintMode(drawable, mode);
            }
        } else {
            if (this.LJI != null) {
                if (i == R.drawable.__res_0x7f0802e7) {
                    LayerDrawable layerDrawable = (LayerDrawable) drawable;
                    Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                    int iLIZJ = C1CIK.LIZJ(R.attr.colorControlNormal, context);
                    PorterDuff.Mode mode2 = AppCompatDrawableManager.DEFAULT_MODE;
                    C1CIJ.LJ(drawableFindDrawableByLayerId, iLIZJ, mode2);
                    C1CIJ.LJ(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), C1CIK.LIZJ(R.attr.colorControlNormal, context), mode2);
                    C1CIJ.LJ(layerDrawable.findDrawableByLayerId(android.R.id.progress), C1CIK.LIZJ(R.attr.colorControlActivated, context), mode2);
                    return drawable;
                }
                if (i == R.drawable.__res_0x7f0802de || i == R.drawable.__res_0x7f0802dd || i == R.drawable.__res_0x7f0802df) {
                    LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                    Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                    int iLIZIZ = C1CIK.LIZIZ(R.attr.colorControlNormal, context);
                    PorterDuff.Mode mode3 = AppCompatDrawableManager.DEFAULT_MODE;
                    C1CIJ.LJ(drawableFindDrawableByLayerId2, iLIZIZ, mode3);
                    C1CIJ.LJ(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), C1CIK.LIZJ(R.attr.colorControlActivated, context), mode3);
                    C1CIJ.LJ(layerDrawable2.findDrawableByLayerId(android.R.id.progress), C1CIK.LIZJ(R.attr.colorControlActivated, context), mode3);
                    return drawable;
                }
            }
            if (!LJIILL(context, i, drawable) && z) {
                return null;
            }
        }
        return drawable;
    }
}
