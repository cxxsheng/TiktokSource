package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: X.02OA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OA {
    public static final Map<String, Field> LIZ = new HashMap();

    public static Field LIZ(Class<?> cls, String str) throws SecurityException {
        Field field;
        Field field2;
        boolean z;
        Object[] objArr;
        Object[] objArr2 = new Object[0];
        if (!TextUtils.isEmpty(str)) {
            new StringBuilder();
            String strC = O.C(cls.toString(), "#", str);
            Map<String, Field> map = LIZ;
            synchronized (map) {
                field = (Field) ((HashMap) map).get(strC);
            }
            if (field != null) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return field;
            }
            for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    Field declaredField = superclass.getDeclaredField(str);
                    if (!Modifier.isPublic(declaredField.getModifiers())) {
                        declaredField.setAccessible(true);
                    }
                    Map<String, Field> map2 = LIZ;
                    synchronized (map2) {
                        ((HashMap) map2).put(strC, declaredField);
                    }
                    return declaredField;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ref24.FieldUtils", "getFiledWithAccessible", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C02O9.LIZ(cls, linkedHashSet);
            Iterator it = new ArrayList(linkedHashSet).iterator();
            Field field3 = null;
            while (it.hasNext()) {
                try {
                    field2 = ((Class) it.next()).getField(str);
                    if (field3 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objArr = new Object[]{str, cls};
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.ali19.mon.ref24.FieldUtils", "getFiledWithAccessible", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!z) {
                    field3 = field2;
                } else {
                    throw new IllegalArgumentException(String.format("field %s on %s is ambiguous, more than one interface have the field", objArr));
                }
            }
            Map<String, Field> map3 = LIZ;
            synchronized (map3) {
                if (field3 != null) {
                    ((HashMap) map3).put(strC, field3);
                }
            }
            return field3;
        }
        throw new IllegalArgumentException(String.format("fieldName can not be null or empty", objArr2));
    }
}
