package androidx.core.content.res;

import X.AbstractC2177011A1w;
import X.C1CFE;
import X.C2176911A1m;
import X.C2219951Bnq;
import X.C2232021CHl;
import X.C2232031CHm;
import X.C2232041CHn;
import X.C2232081CHr;
import X.InterfaceC2176901A1l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes43.dex */
public final class ResourcesCompat {
    public static final ThreadLocal<TypedValue> sTempTypedValue = new ThreadLocal<>();
    public static final WeakHashMap<C1CFE, SparseArray<C2232021CHl>> sColorStateCaches = new WeakHashMap<>(0);
    public static final Object sColorStateCacheLock = new Object();

    public static TypedValue getTypedValue() {
        ThreadLocal<TypedValue> threadLocal = sTempTypedValue;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }

    public static void clearCachesForTheme(Resources.Theme theme) {
        synchronized (sColorStateCacheLock) {
            Iterator<C1CFE> it = sColorStateCaches.keySet().iterator();
            while (it.hasNext()) {
                C1CFE next = it.next();
                if (next != null && theme.equals(next.LIZIZ)) {
                    it.remove();
                }
            }
        }
    }

    public static Typeface getCachedFont(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, new TypedValue(), 0, null, null, false, true);
    }

    public static Typeface getFont(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, new TypedValue(), 0, null, null, false, false);
    }

    public static boolean isColorInt(Resources resources, int i) throws Resources.NotFoundException {
        TypedValue typedValue = getTypedValue();
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 >= 28 && i2 <= 31) {
            return true;
        }
        return false;
    }

    public static ColorStateList getCachedColorStateList(C1CFE c1cfe, int i) {
        C2232021CHl c2232021CHl;
        Resources.Theme theme;
        synchronized (sColorStateCacheLock) {
            SparseArray<C2232021CHl> sparseArray = sColorStateCaches.get(c1cfe);
            if (sparseArray != null && sparseArray.size() > 0 && (c2232021CHl = sparseArray.get(i)) != null) {
                if (c2232021CHl.LIZIZ.equals(c1cfe.LIZ.getConfiguration()) && (((theme = c1cfe.LIZIZ) == null && c2232021CHl.LIZJ == 0) || (theme != null && c2232021CHl.LIZJ == theme.hashCode()))) {
                    return c2232021CHl.LIZ;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static float getFloat(Resources resources, int i) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 29) {
            return C2232041CHn.LIZ(resources, i);
        }
        TypedValue typedValue = getTypedValue();
        resources.getValue(i, typedValue, true);
        if (typedValue.type == 4) {
            return typedValue.getFloat();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Resource ID #0x");
        sb.append(Integer.toHexString(i));
        sb.append(" type #0x");
        sb.append(Integer.toHexString(typedValue.type));
        sb.append(" is not valid");
        throw new Resources.NotFoundException(StringBuilderCache.release(sb));
    }

    public static int getColor(Resources resources, int i, Resources.Theme theme) {
        return C2232031CHm.LIZ(resources, i, theme);
    }

    public static Drawable getDrawable(Resources resources, int i, Resources.Theme theme) {
        return C2219951Bnq.LIZ(resources, i, theme);
    }

    public static ColorStateList getColorStateList(Resources resources, int i, Resources.Theme theme) {
        C1CFE c1cfe = new C1CFE(resources, theme);
        ColorStateList cachedColorStateList = getCachedColorStateList(c1cfe, i);
        if (cachedColorStateList != null) {
            return cachedColorStateList;
        }
        ColorStateList colorStateListInflateColorStateList = inflateColorStateList(resources, i, theme);
        if (colorStateListInflateColorStateList != null) {
            addColorStateListToCache(c1cfe, i, colorStateListInflateColorStateList, theme);
            return colorStateListInflateColorStateList;
        }
        return C2232031CHm.LIZIZ(resources, i, theme);
    }

    public static ColorStateList inflateColorStateList(Resources resources, int i, Resources.Theme theme) {
        if (isColorInt(resources, i)) {
            return null;
        }
        try {
            return C2232081CHr.LIZ(resources, resources.getXml(i), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Drawable getDrawableForDensity(Resources resources, int i, int i2, Resources.Theme theme) {
        return C2219951Bnq.LIZIZ(resources, i, i2, theme);
    }

    public static void addColorStateListToCache(C1CFE c1cfe, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (sColorStateCacheLock) {
            WeakHashMap<C1CFE, SparseArray<C2232021CHl>> weakHashMap = sColorStateCaches;
            SparseArray<C2232021CHl> sparseArray = weakHashMap.get(c1cfe);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(c1cfe, sparseArray);
            }
            sparseArray.append(i, new C2232021CHl(colorStateList, c1cfe.LIZ.getConfiguration(), theme));
        }
    }

    public static void getFont(Context context, int i, AbstractC2177011A1w abstractC2177011A1w, Handler handler) throws Resources.NotFoundException {
        abstractC2177011A1w.getClass();
        if (context.isRestricted()) {
            abstractC2177011A1w.callbackFailAsync(-4, handler);
        } else {
            loadFont(context, i, new TypedValue(), 0, abstractC2177011A1w, handler, false, false);
        }
    }

    public static Typeface getFont(Context context, int i, TypedValue typedValue, int i2, AbstractC2177011A1w abstractC2177011A1w) {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, typedValue, i2, abstractC2177011A1w, null, true, false);
    }

    public static Typeface loadFont(Context context, int i, TypedValue typedValue, int i2, AbstractC2177011A1w abstractC2177011A1w, Handler handler, boolean z, boolean z2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceLoadFont = loadFont(context, resources, typedValue, i, i2, abstractC2177011A1w, handler, z, z2);
        if (typefaceLoadFont == null && abstractC2177011A1w == null && !z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Font resource ID #0x");
            sb.append(Integer.toHexString(i));
            sb.append(" could not be retrieved.");
            throw new Resources.NotFoundException(StringBuilderCache.release(sb));
        }
        return typefaceLoadFont;
    }

    public static Typeface loadFont(Context context, Resources resources, TypedValue typedValue, int i, int i2, AbstractC2177011A1w abstractC2177011A1w, Handler handler, boolean z, boolean z2) {
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String string = charSequence.toString();
            if (!string.startsWith("res/")) {
                if (abstractC2177011A1w != null) {
                    abstractC2177011A1w.callbackFailAsync(-3, handler);
                }
                return null;
            }
            int i3 = typedValue.assetCookie;
            RenamedLruCache<String, Typeface> renamedLruCache = C2176911A1m.LIZIZ;
            Typeface typeface = renamedLruCache.get(C2176911A1m.LIZIZ(resources, i, string, i3, i2));
            if (typeface != null) {
                if (abstractC2177011A1w != null) {
                    abstractC2177011A1w.callbackSuccessAsync(typeface, handler);
                }
                return typeface;
            }
            if (z2) {
                return null;
            }
            try {
                if (string.toLowerCase().endsWith(".xml")) {
                    InterfaceC2176901A1l interfaceC2176901A1lLIZ = FontResourcesParserCompat.LIZ(resources.getXml(i), resources);
                    if (interfaceC2176901A1lLIZ == null) {
                        if (abstractC2177011A1w != null) {
                            abstractC2177011A1w.callbackFailAsync(-3, handler);
                        }
                        return null;
                    }
                    return C2176911A1m.LIZ(context, interfaceC2176901A1lLIZ, resources, i, string, typedValue.assetCookie, i2, abstractC2177011A1w, handler, z);
                }
                int i4 = typedValue.assetCookie;
                Typeface typefaceLIZLLL = C2176911A1m.LIZ.LIZLLL(context, resources, i, string, i2);
                if (typefaceLIZLLL != null) {
                    renamedLruCache.put(C2176911A1m.LIZIZ(resources, i, string, i4, i2), typefaceLIZLLL);
                }
                if (abstractC2177011A1w != null) {
                    if (typefaceLIZLLL != null) {
                        abstractC2177011A1w.callbackSuccessAsync(typefaceLIZLLL, handler);
                        return typefaceLIZLLL;
                    }
                    abstractC2177011A1w.callbackFailAsync(-3, handler);
                }
                return typefaceLIZLLL;
            } catch (IOException | XmlPullParserException unused) {
                if (abstractC2177011A1w != null) {
                    abstractC2177011A1w.callbackFailAsync(-3, handler);
                }
                return null;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Resource \"");
        sb.append(resources.getResourceName(i));
        sb.append("\" (");
        sb.append(Integer.toHexString(i));
        sb.append(") is not a Font: ");
        sb.append(typedValue);
        throw new Resources.NotFoundException(StringBuilderCache.release(sb));
    }
}
