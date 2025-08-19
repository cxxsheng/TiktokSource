package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.session.model.DatabaseException;
import java.lang.reflect.Constructor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZH {
    @JvmStatic
    public static final <T> T LIZ(Class<T> targetClass) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
        T tNewInstance;
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        try {
            tNewInstance = targetClass.newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.uti.ins20", "neins1", "java/lang/Exception", ProfileManager.VERSION);
            tNewInstance = null;
        }
        if (tNewInstance == null) {
            try {
                Constructor<T> declaredConstructor = targetClass.getDeclaredConstructor(new Class[0]);
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(new Object[0]);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ses.uti.ins20", "neins1", "java/lang/Exception", ProfileManager.VERSION);
                throw new DatabaseException("InstanceUtils new instance", e2);
            }
        }
        return tNewInstance;
    }
}
