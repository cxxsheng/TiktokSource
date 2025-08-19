package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.AsyncStackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IDelegate;
import com.ss.android.ugc.nimbleworker.task.Wrapper;

/* renamed from: X.0iCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1237410iCG implements Runnable, Comparable, Wrapper {
    public CallbackRunnable _d_p;
    public final Runnable a;

    @Override // com.ss.android.ugc.nimbleworker.task.Wrapper
    public final Object getOrigin() {
        return LIZIZ(this.a);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }

    public final int hashCode() {
        return getOrigin().hashCode();
    }

    public RunnableC1237410iCG(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Object origin = getOrigin();
        if (origin instanceof Comparable) {
            return ((Comparable) origin).compareTo(LIZIZ(obj));
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Wrapper) {
            if (getOrigin() == ((Wrapper) obj).getOrigin()) {
                return true;
            }
            return false;
        }
        if (getOrigin() == obj) {
            return true;
        }
        return false;
    }

    public static Object LIZIZ(Object obj) {
        if (obj instanceof Wrapper) {
            return LIZIZ(((Wrapper) obj).getOrigin());
        }
        if (obj instanceof IDelegate) {
            Object objOrigin = ((IDelegate) obj).origin();
            if (objOrigin != null) {
                return LIZIZ(objOrigin);
            }
            return obj;
        }
        if (obj instanceof AsyncStackRunnable) {
            return LIZIZ(((AsyncStackRunnable) obj).getOrigin());
        }
        return obj;
    }
}
