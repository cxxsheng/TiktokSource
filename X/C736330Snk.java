package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0Snk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736330Snk {
    public boolean LIZ;
    public final Set<Integer> LIZIZ;

    public C736330Snk() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C736330Snk) {
            return CheckNpe.checkEqual(((C736330Snk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditStickerServiceComponent$DataHolder:%s,%s", LIZ());
    }

    public C736330Snk(Object obj) {
        HashSet hashSet = new HashSet(3);
        this.LIZ = false;
        this.LIZIZ = hashSet;
    }
}
