package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.executor.TaskExecutor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0zTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901620zTZ extends TaskExecutor {
    public static volatile C1901620zTZ LIZJ;
    public final ThreadLocal<AtomicInteger> LIZ = new ThreadLocal<>();
    public final TaskExecutor LIZIZ;

    @Override // androidx.arch.core.executor.TaskExecutor
    public final boolean LIZIZ() {
        AtomicInteger atomicInteger = this.LIZ.get();
        if ((atomicInteger == null || atomicInteger.get() <= 0) && !this.LIZIZ.LIZIZ()) {
            return false;
        }
        return true;
    }

    public static C1901620zTZ LIZJ() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
        TaskExecutor taskExecutor = null;
        TaskExecutor taskExecutor2 = null;
        for (Field field : ArchTaskExecutor.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                if (!Modifier.isStatic(field.getModifiers())) {
                    Object obj = field.get(archTaskExecutor);
                    if (obj != null && obj.getClass() != C436580GxR.class && (obj instanceof TaskExecutor)) {
                        taskExecutor = (TaskExecutor) obj;
                    }
                    if (obj instanceof C436580GxR) {
                        taskExecutor2 = (TaskExecutor) obj;
                    }
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.pro92", "pro3cuexe2", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        if (taskExecutor == null && (taskExecutor = taskExecutor2) == null) {
            return null;
        }
        C1901620zTZ c1901620zTZ = new C1901620zTZ(taskExecutor);
        archTaskExecutor.LIZ = c1901620zTZ;
        return c1901620zTZ;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void LIZ(Runnable runnable) {
        this.LIZIZ.LIZ(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void postToMainThread(Runnable runnable) {
        this.LIZIZ.postToMainThread(runnable);
    }

    public C1901620zTZ(TaskExecutor taskExecutor) {
        this.LIZIZ = taskExecutor;
    }
}
