package X;

import com.ss.android.messagebus.ThreadMode;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* renamed from: X.0Gvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435590Gvq {
    public final Reference<Object> LIZ;
    public final Method LIZIZ;
    public final ThreadMode LIZJ;

    public final int hashCode() {
        int iHashCode;
        Reference<Object> reference = this.LIZ;
        int iHashCode2 = 0;
        if (reference == null) {
            iHashCode = 0;
        } else {
            iHashCode = reference.hashCode();
        }
        int i = (iHashCode + 31) * 31;
        Method method = this.LIZIZ;
        if (method != null) {
            iHashCode2 = method.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C435590Gvq.class != obj.getClass()) {
            return false;
        }
        C435590Gvq c435590Gvq = (C435590Gvq) obj;
        if (this.LIZ.get() == null) {
            if (c435590Gvq.LIZ.get() != null) {
                return false;
            }
        } else if (!this.LIZ.get().equals(c435590Gvq.LIZ.get())) {
            return false;
        }
        Method method = this.LIZIZ;
        if (method == null) {
            if (c435590Gvq.LIZIZ != null) {
                return false;
            }
        } else if (!method.equals(c435590Gvq.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C435590Gvq(Object obj, C435580Gvp c435580Gvp) {
        this.LIZ = new WeakReference(obj);
        this.LIZIZ = c435580Gvp.LIZ;
        this.LIZJ = c435580Gvp.LIZJ;
    }
}
