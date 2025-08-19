package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.reflect.Field;

/* renamed from: X.02Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626102Po {
    public static Object LIZ(TTVideoEngine tTVideoEngine) throws NoSuchFieldException, SecurityException {
        Class<?> superclass = tTVideoEngine.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField("mIsPlayComplete");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.com.Reflect", "gfieorthr2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return declaredField.get(tTVideoEngine);
    }
}
