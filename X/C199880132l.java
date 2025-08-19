package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.132l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199880132l {
    public String LIZ = "";
    public boolean LIZIZ = false;
    public boolean LIZJ = false;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C199880132l) {
            return CheckNpe.checkEqual(((C199880132l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LastResult:%s,%s,%s", LIZ());
    }
}
