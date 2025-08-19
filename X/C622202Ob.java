package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C622202Ob {
    public static final Map<String, Field> LIZ = new HashMap();
    public static boolean LIZIZ;

    static {
        new HashMap();
        new HashMap();
        LIZIZ = false;
    }

    public static void LIZIZ() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (!LIZIZ) {
            try {
                Field fieldLIZ = LIZ(C622302Oc.class.getClass(), "classLoader");
                if (fieldLIZ != null) {
                    if (!fieldLIZ.isAccessible()) {
                        fieldLIZ.setAccessible(true);
                    }
                    fieldLIZ.set(C622302Oc.class, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.hac", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ = true;
        }
    }

    public static Field LIZ(Class<?> cls, String str) throws SecurityException {
        Field field;
        if (cls != null) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(cls.getName());
                sb.append("#");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                Map<String, Field> map = LIZ;
                synchronized (map) {
                    field = (Field) ((HashMap) map).get(strRelease);
                }
                if (field != null) {
                    if (!field.isAccessible()) {
                        field.setAccessible(true);
                    }
                    return field;
                }
                try {
                    Field declaredField = cls.getDeclaredField(str);
                    if (declaredField != null && !declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    if (declaredField != null) {
                        synchronized (map) {
                            ((HashMap) map).put(strRelease, declaredField);
                        }
                        return declaredField;
                    }
                    return declaredField;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.hac", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
            throw new IllegalArgumentException("The field name must not be blank !!!");
        }
        throw new IllegalArgumentException("The class must not be null !!!");
    }
}
