package X;

import com.ss.android.messagebus.ThreadMode;
import java.lang.reflect.Method;

/* renamed from: X.0Gvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435580Gvp {
    public final Method LIZ;
    public final C435570Gvo LIZIZ;
    public final ThreadMode LIZJ;

    public final int hashCode() {
        int iHashCode;
        C435570Gvo c435570Gvo = this.LIZIZ;
        int iHashCode2 = 0;
        if (c435570Gvo == null) {
            iHashCode = 0;
        } else {
            iHashCode = c435570Gvo.hashCode();
        }
        int i = (iHashCode + 31) * 31;
        Method method = this.LIZ;
        if (method != null) {
            iHashCode2 = method.getName().hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C435580Gvp.class != obj.getClass()) {
            return false;
        }
        C435580Gvp c435580Gvp = (C435580Gvp) obj;
        C435570Gvo c435570Gvo = this.LIZIZ;
        if (c435570Gvo == null) {
            if (c435580Gvp.LIZIZ != null) {
                return false;
            }
        } else if (!c435570Gvo.equals(c435580Gvp.LIZIZ)) {
            return false;
        }
        Method method = this.LIZ;
        if (method == null) {
            if (c435580Gvp.LIZ != null) {
                return false;
            }
        } else if (!method.getName().equals(c435580Gvp.LIZ.getName())) {
            return false;
        }
        return true;
    }

    public C435580Gvp(Method method, C435570Gvo c435570Gvo, ThreadMode threadMode) throws SecurityException {
        this.LIZ = method;
        method.setAccessible(true);
        this.LIZIZ = c435570Gvo;
        this.LIZJ = threadMode;
    }
}
