package X;

import com.bytedance.helios.statichook.api.ActionInvoker;
import java.util.Objects;

/* renamed from: X.0iRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246850iRU {
    public static final ActionInvoker[] LJIIJ = new ActionInvoker[0];
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String[] LJ;
    public final int LJFF;
    public final String[] LJI;
    public String[] LJII;
    public ActionInvoker[] LJIIIIZZ = LJIIJ;
    public final String LJIIIZ;

    public final void LIZIZ() {
        this.LJII = null;
    }

    public final String[] LIZ() {
        return this.LJII;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZ), this.LIZIZ);
    }

    public final void LIZJ(ActionInvoker[] actionInvokerArr) {
        this.LJIIIIZZ = actionInvokerArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1246850iRU.class != obj.getClass()) {
            return false;
        }
        C1246850iRU c1246850iRU = (C1246850iRU) obj;
        if (this.LIZ == c1246850iRU.LIZ && Objects.equals(this.LIZIZ, c1246850iRU.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1246850iRU(int i, String str, String str2, String str3, String[] strArr, int i2, String[] strArr2, String[] strArr3, String str4) {
        this.LIZ = -1;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = strArr;
        this.LJFF = i2;
        this.LJI = strArr2;
        this.LJII = strArr3;
        this.LJIIIZ = str4;
    }
}
