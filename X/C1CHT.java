package X;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import androidx.collection.RenamedArrayMap;
import androidx.transition.Transition;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1CHT, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CHT {
    public static final Class<?>[] LIZIZ = {Context.class, AttributeSet.class};
    public static final RenamedArrayMap<String, Constructor> LIZJ = new RenamedArrayMap<>();
    public final Context LIZ;

    public C1CHT(Context context) {
        this.LIZ = context;
    }

    public final Transition LIZJ(int i) {
        XmlResourceParser xml = this.LIZ.getResources().getXml(i);
        try {
            try {
                return LIZIZ(xml, Xml.asAttributeSet(xml), null);
            } catch (IOException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(xml.getPositionDescription());
                sb.append(": ");
                sb.append(e.getMessage());
                throw new InflateException(StringBuilderCache.release(sb), e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        } finally {
            xml.close();
        }
    }

    public final Object LIZ(AttributeSet attributeSet, Class cls, String str) {
        Object objNewInstance;
        Class clsAsSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue != null) {
            try {
                RenamedArrayMap<String, Constructor> renamedArrayMap = LIZJ;
                synchronized (renamedArrayMap) {
                    Constructor constructor = renamedArrayMap.get(attributeValue);
                    if (constructor == null && (clsAsSubclass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(this.LIZ.getClassLoader(), attributeValue).asSubclass(cls)) != null) {
                        constructor = clsAsSubclass.getConstructor(LIZIZ);
                        constructor.setAccessible(true);
                        renamedArrayMap.put(attributeValue, constructor);
                    }
                    objNewInstance = constructor.newInstance(this.LIZ, attributeSet);
                }
                return objNewInstance;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not instantiate ");
                sb.append(cls);
                sb.append(" class ");
                sb.append(attributeValue);
                throw new InflateException(StringBuilderCache.release(sb), e);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" tag must have a 'class' attribute");
        throw new InflateException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0223, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.transition.Transition LIZIZ(org.xmlpull.v1.XmlPullParser r13, final android.util.AttributeSet r14, androidx.transition.Transition r15) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CHT.LIZIZ(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, androidx.transition.Transition):androidx.transition.Transition");
    }
}
