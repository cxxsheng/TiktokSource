package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.02Ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C624202Ov {
    public static Object LIZIZ(Object obj, String str) throws SecurityException {
        try {
            Field fieldLIZ = LIZ(obj.getClass(), str);
            fieldLIZ.setAccessible(true);
            return fieldLIZ.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.scr1.FieldHelper", "gfieva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Field LIZ(Class cls, String str) throws NoSuchFieldException {
        for (Class superclass = cls; superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The field ");
        sb.append(str);
        sb.append(" isn't found for ");
        sb.append(cls.toString());
        throw new NoSuchFieldException(StringBuilderCache.release(sb));
    }
}
