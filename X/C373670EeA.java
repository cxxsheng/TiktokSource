package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373670EeA {
    public final List<Long> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C373670EeA) {
            return CheckNpe.checkEqual(((C373670EeA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserItemRequestParams:%s,%s,%s", LIZ());
    }

    public C373670EeA(List uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        this.LIZ = uidList;
        this.LIZIZ = 2;
        this.LIZJ = true;
    }
}
