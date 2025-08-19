package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19670911qy implements InterfaceC673990QPa {
    public final int LIZ;
    public final C19664311pu LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19670911qy) {
            return CheckNpe.checkEqual(((C19670911qy) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StatusBarProps:%s,%s,%s", LIZJ());
    }

    public C19670911qy(int i) {
        C19664311pu c19664311pu = new C19664311pu(0);
        this.LIZ = i;
        this.LIZIZ = c19664311pu;
        this.LIZJ = false;
    }
}
