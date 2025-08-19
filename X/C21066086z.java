package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21066086z {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21066086z) {
            return CheckNpe.checkEqual(((C21066086z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowSubTitleEvent:%s,%s,%s", LIZ());
    }

    public C21066086z(long j, String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = j;
        this.LIZIZ = title;
        this.LIZJ = z;
    }
}
