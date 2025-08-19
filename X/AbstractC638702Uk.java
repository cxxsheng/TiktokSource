package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC638702Uk<T> {
    public AbstractC638702Uk<T>.a LIZ;
    public boolean LIZIZ;

    public abstract List<? extends AbstractC638702Uk<T>.a> LIZ();

    /* renamed from: X.02Uk$a */
    public abstract class a {
        public Method LIZ;

        public abstract Method LIZ();

        public T LIZIZ(Object obj, Object... objArr) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ, obj, objArr);
        }
    }

    public final T LIZIZ(Object obj, Object... objArr) throws NoSuchMethodException {
        AbstractC638702Uk<T>.a next;
        if (this.LIZIZ) {
            next = this.LIZ;
        } else {
            this.LIZIZ = true;
            List<? extends AbstractC638702Uk<T>.a> listLIZ = LIZ();
            if (listLIZ != null && !listLIZ.isEmpty()) {
                Iterator<? extends AbstractC638702Uk<T>.a> it = listLIZ.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    try {
                        Method methodLIZ = next.LIZ();
                        next.LIZ = methodLIZ;
                        methodLIZ.setAccessible(true);
                        break;
                    } catch (NoSuchMethodException e) {
                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.ref24.ClassMethodFinder", "realGetOneMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.reparo.co.ut.ref24.ClassMethodFinder", "realGetOneMethod", "java/lang/Throwable", ProfileManager.VERSION);
                        C2331391G7q.LIZJ("Error when getMethod in " + getClass(), th);
                    }
                }
                next = null;
                this.LIZ = next;
            } else {
                next = null;
                this.LIZ = next;
            }
        }
        if (next != null) {
            return next.LIZIZ(obj, objArr);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotFound method with ");
        sb.append(getClass());
        throw new NoSuchMethodException(StringBuilderCache.release(sb));
    }
}
