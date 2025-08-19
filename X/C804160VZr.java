package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804160VZr {
    public boolean LIZ;
    public int LIZIZ;
    public String LIZJ = "";
    public String LIZLLL = "";
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final String LJIIIZ;

    public final int hashCode() {
        return Objects.hash(this.LJIIIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetTokenResult:%s", this.LJIIIZ);
    }

    public C804160VZr(String str) {
        this.LJIIIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C804160VZr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C804160VZr) obj).LJIIIZ}, new Object[]{this.LJIIIZ});
    }
}
