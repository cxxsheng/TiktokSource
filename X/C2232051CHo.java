package X;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.collection.RenamedLongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1CHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232051CHo {
    public static final Object LIZ = new Object();
    public static final Map<String, Class<? extends Drawable>> LIZIZ;
    public static final RenamedLongSparseArray<WeakReference<Drawable.ConstantState>> LIZJ;
    public static final RenamedLongSparseArray<WeakReference<Drawable.ConstantState>> LIZLLL;
    public static final C2232061CHp LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CHp] */
    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        LIZJ = new RenamedLongSparseArray<>();
        LIZLLL = new RenamedLongSparseArray<>();
        map.put("ripple", RippleDrawable.class);
        LJ = new C2232071CHq() { // from class: X.1CHp
        };
    }

    public static Drawable LIZJ(Resources resources) throws Resources.NotFoundException {
        RenamedLongSparseArray<WeakReference<Drawable.ConstantState>> renamedLongSparseArray;
        long j;
        Drawable drawableLIZLLL;
        TypedValue typedValue = new TypedValue();
        boolean z = true;
        resources.getValue(R.drawable.__res_0x7f081612, typedValue, true);
        Drawable drawableNewDrawable = null;
        if (typedValue.resourceId != 0) {
            try {
                int i = typedValue.type;
                if (i >= 28 && i <= 31) {
                    renamedLongSparseArray = LIZLLL;
                    j = typedValue.data;
                } else {
                    renamedLongSparseArray = LIZJ;
                    j = (typedValue.assetCookie << 32) | typedValue.data;
                    z = false;
                }
                synchronized (LIZ) {
                    WeakReference<Drawable.ConstantState> weakReference = renamedLongSparseArray.get(j);
                    if (weakReference != null) {
                        Drawable.ConstantState constantState = weakReference.get();
                        if (constantState != null) {
                            drawableNewDrawable = constantState.newDrawable(resources);
                        } else {
                            renamedLongSparseArray.delete(j);
                        }
                    }
                }
                if (drawableNewDrawable == null) {
                    if (z) {
                        drawableLIZLLL = new ColorDrawable(typedValue.data);
                    } else {
                        drawableLIZLLL = LIZLLL(typedValue, typedValue.resourceId, resources);
                    }
                    drawableNewDrawable = drawableLIZLLL;
                    if (drawableLIZLLL != null) {
                        drawableNewDrawable.setChangingConfigurations(typedValue.changingConfigurations);
                        LIZ(j, drawableNewDrawable, renamedLongSparseArray);
                        return drawableNewDrawable;
                    }
                }
            } catch (Throwable th) {
                if (Logger.debug()) {
                    Logger.throwException(th);
                }
            }
        }
        return drawableNewDrawable;
    }

    public static Drawable LIZIZ(Resources resources, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next;
        Drawable drawableCreateFromXmlInner;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            String name = xmlPullParser.getName();
            try {
                Class cls = (Class) ((HashMap) LIZIZ).get(name);
                if (cls != null) {
                    drawableCreateFromXmlInner = (Drawable) cls.newInstance();
                } else if (name.indexOf(46) > 0) {
                    drawableCreateFromXmlInner = (Drawable) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(name).newInstance();
                } else {
                    drawableCreateFromXmlInner = null;
                }
                if (drawableCreateFromXmlInner == null) {
                    drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSetAsAttributeSet, null);
                } else {
                    LJ.getClass();
                    drawableCreateFromXmlInner.inflate(resources, xmlPullParser, attributeSetAsAttributeSet, null);
                }
                if (drawableCreateFromXmlInner != null) {
                    return drawableCreateFromXmlInner;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown initial tag: ");
                sb.append(xmlPullParser.getName());
                throw new RuntimeException(StringBuilderCache.release(sb));
            } catch (Exception e) {
                throw new XmlPullParserException("Error while inflating drawable resource", xmlPullParser, e);
            }
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static void LIZ(long j, Drawable drawable, RenamedLongSparseArray renamedLongSparseArray) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return;
        }
        synchronized (LIZ) {
            renamedLongSparseArray.put(j, new WeakReference(constantState));
        }
    }

    public static Drawable LIZLLL(TypedValue typedValue, int i, Resources resources) throws IOException {
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String string = charSequence.toString();
            if (string.endsWith(".xml")) {
                try {
                    XmlResourceParser xmlResourceParserOpenXmlResourceParser = resources.getAssets().openXmlResourceParser(typedValue.assetCookie, string);
                    Drawable drawableLIZIZ = LIZIZ(resources, xmlResourceParserOpenXmlResourceParser);
                    xmlResourceParserOpenXmlResourceParser.close();
                    return drawableLIZIZ;
                } catch (Exception unused) {
                    return resources.getDrawable(typedValue.resourceId);
                }
            }
            try {
                FileInputStream fileInputStreamCreateInputStream = resources.getAssets().openNonAssetFd(typedValue.assetCookie, string).createInputStream();
                Drawable drawableCreateFromResourceStream = Drawable.createFromResourceStream(resources, typedValue, fileInputStreamCreateInputStream, string, null);
                fileInputStreamCreateInputStream.close();
                return drawableCreateFromResourceStream;
            } catch (Exception unused2) {
                return resources.getDrawable(typedValue.resourceId);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Resource \"");
        sb.append(resources.getResourceName(i));
        sb.append("\" (");
        sb.append(Integer.toHexString(i));
        sb.append(")  is not a Drawable (color or path): ");
        sb.append(typedValue);
        throw new Resources.NotFoundException(StringBuilderCache.release(sb));
    }
}
