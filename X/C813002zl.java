package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C813002zl {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813002zl) {
            return CheckNpe.checkEqual(((C813002zl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoreAction:%s,%s", LIZ());
    }

    public C813002zl(int i, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = i;
        this.LIZIZ = eventName;
    }
}
