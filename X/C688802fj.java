package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: X.02fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C688802fj {
    public static volatile C688802fj LIZIZ;
    public final Unsafe LIZ;

    public static C688802fj LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C688802fj.class) {
                if (LIZIZ == null) {
                    try {
                        Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                        declaredField.setAccessible(true);
                        LIZIZ = new C688802fj((Unsafe) declaredField.get(null));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.hideapi.UnsafeProxy", "gins1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return LIZIZ;
    }

    public C688802fj(Unsafe unsafe) {
        this.LIZ = unsafe;
    }

    public final long LJ(Field field) {
        return this.LIZ.objectFieldOffset(field);
    }

    public final boolean LIZ(Object obj, long j) {
        return this.LIZ.getBoolean(obj, j);
    }

    public final int LIZJ(Object obj, long j) {
        return this.LIZ.getInt(obj, j);
    }

    public final Object LIZLLL(Object obj, long j) {
        return this.LIZ.getObject(obj, j);
    }

    public final void LJFF(Object obj, long j) {
        this.LIZ.putBoolean(obj, j, false);
    }

    public final void LJI(Object obj, long j, RunnableC688702fi runnableC688702fi) {
        this.LIZ.putObject(obj, j, runnableC688702fi);
    }
}
