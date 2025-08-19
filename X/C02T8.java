package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02T8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02T8 {
    public static final Map<String, Field> LIZ = new HashMap();

    public static Field LIZ(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field field;
        Field declaredField;
        if (cls != null) {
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
                while (cls != null) {
                    try {
                        if (!C02TA.LIZ() || (declaredField = C02T7.LIZ(cls, str)) == null) {
                            declaredField = cls.getDeclaredField(str);
                        }
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Map<String, Field> map2 = LIZ;
                        synchronized (map2) {
                            ((HashMap) map2).put(strC, declaredField);
                        }
                        return declaredField;
                    } catch (NoSuchFieldException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pla.horae.com.FieldUtils", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                        cls = cls.getSuperclass();
                    }
                }
                return null;
            }
            throw new IllegalArgumentException("The field name must not be blank");
        }
        throw new IllegalArgumentException("The class must not be null");
    }
}
