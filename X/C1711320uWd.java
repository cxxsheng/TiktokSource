package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711320uWd {
    public final Lazy LIZ;
    public final Class<?> LIZIZ;
    public final String LIZJ;

    public C1711320uWd(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZIZ = clazz;
        this.LIZJ = "assetsSeq";
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 950));
    }

    public final Object LIZ(Object obj) {
        try {
            Field field = (Field) this.LIZ.getValue();
            if (field != null) {
                return field.get(obj);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.fie1", "g", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZIZ(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        try {
            Field field = (Field) this.LIZ.getValue();
            if (field != null) {
                field.set(obj, obj2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.fie1", "se", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
