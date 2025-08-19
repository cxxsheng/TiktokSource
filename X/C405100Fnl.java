package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405100Fnl {
    public int LIZ;
    public long LIZIZ;

    public C405100Fnl() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405100Fnl) {
            return CheckNpe.checkEqual(((C405100Fnl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OwnReadStateSwitchOpen:%s,%s", LIZ());
    }

    public C405100Fnl(int i) {
        this.LIZ = 0;
        this.LIZIZ = -1L;
    }
}
