package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.02Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C619502Na implements InvocationHandler {
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            boolean z = true;
            if (method.getName().equals("equals")) {
                if (obj != objArr[0]) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            objArr[0].getClass().getDeclaredField("touchableRegion").setAccessible(true);
            Field declaredField = objArr[0].getClass().getDeclaredField("mTouchableInsets");
            declaredField.setAccessible(true);
            declaredField.set(objArr[0], 0);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.onc", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
