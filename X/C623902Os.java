package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C623902Os {
    public static final Map<String, Field> LIZ = new HashMap();

    public static Object LIZIZ(Object obj, String str) throws NoSuchFieldException, SecurityException {
        Field fieldLIZ = LIZ(obj.getClass(), str);
        if (fieldLIZ != null) {
            if (!fieldLIZ.isAccessible()) {
                fieldLIZ.setAccessible(true);
            }
            return fieldLIZ.get(obj);
        }
        return null;
    }

    public static Field LIZ(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field field;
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
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                Map<String, Field> map2 = LIZ;
                synchronized (map2) {
                    ((HashMap) map2).put(strC, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.uti.FieldUtils", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                cls = cls.getSuperclass();
            }
        }
        return null;
    }
}
