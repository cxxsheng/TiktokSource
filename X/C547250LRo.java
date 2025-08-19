package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547250LRo implements C0LRA {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547250LRo) {
            return CheckNpe.checkEqual(((C547250LRo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticePageSyncContactState:%s", LIZ());
    }

    public C547250LRo() {
        this(false);
    }

    public C547250LRo(boolean z) {
        this.LIZ = z;
    }
}
