package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C623802Or {
    public static final Map<String, Field> LIZ = new HashMap();

    public static Object LIZ(Object obj) throws NoSuchFieldException, SecurityException {
        Field declaredField;
        Class<?> superclass = obj.getClass();
        new StringBuilder();
        String strC = O.C(superclass.toString(), "#mTargetActivity");
        Map<String, Field> map = LIZ;
        synchronized (map) {
            declaredField = (Field) ((HashMap) map).get(strC);
        }
        if (declaredField == null) {
            while (true) {
                if (superclass != null) {
                    try {
                        declaredField = superclass.getDeclaredField("mTargetActivity");
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Map<String, Field> map2 = LIZ;
                        synchronized (map2) {
                            ((HashMap) map2).put(strC, declaredField);
                        }
                        break;
                    } catch (NoSuchFieldException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.ut.ecf12", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                        superclass = superclass.getSuperclass();
                    }
                } else {
                    declaredField = null;
                    break;
                }
            }
        } else if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        if (declaredField == null) {
            return null;
        }
        if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        return declaredField.get(obj);
    }
}
