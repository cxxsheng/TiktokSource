package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: X.0jc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291830jc2 {
    public static Class LIZ(int i, Class cls, Object obj) {
        ParameterizedType parameterizedType;
        if (i < 0 || !cls.isInstance(obj)) {
            return null;
        }
        try {
            Type[] genericInterfaces = obj.getClass().getGenericInterfaces();
            int length = genericInterfaces.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    Type type = genericInterfaces[i2];
                    if ((type instanceof ParameterizedType) && ((ParameterizedType) type).getRawType() == cls) {
                        parameterizedType = (ParameterizedType) type;
                        break;
                    }
                    i2++;
                } else {
                    parameterizedType = null;
                    break;
                }
            }
            if (parameterizedType == null) {
                Type genericSuperclass = obj.getClass().getGenericSuperclass();
                if ((genericSuperclass instanceof ParameterizedType) && ((ParameterizedType) genericSuperclass).getRawType() == cls) {
                    parameterizedType = (ParameterizedType) genericSuperclass;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.ref14", "getTypeArgument", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (parameterizedType == null) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i < actualTypeArguments.length) {
            return (Class) actualTypeArguments[i];
        }
        return null;
    }
}
