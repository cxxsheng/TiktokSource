package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682330tls {
    public final List<C1682310tlq> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1682330tls) {
            return CheckNpe.checkEqual(((C1682330tls) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarCardInsertResult:%s,%s", LIZ());
    }

    public /* synthetic */ C1682330tls(String str) {
        this(new ArrayList(), str);
    }

    public C1682330tls(List<C1682310tlq> list, String businessId) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = list;
        this.LIZIZ = businessId;
    }
}
