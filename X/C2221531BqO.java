package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221531BqO {
    public final C2221271Bpy LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221531BqO) {
            return CheckNpe.checkEqual(((C2221531BqO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSChunkMeta:%s,%s", LIZ());
    }

    public C2221531BqO(C2221271Bpy c2221271Bpy, long j) {
        this.LIZ = c2221271Bpy;
        this.LIZIZ = j;
    }
}
