package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407640Frr {
    public List<C439301ga> LIZ;
    public final String LIZIZ;
    public boolean LIZJ;

    public C407640Frr() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C407640Frr) {
            return CheckNpe.checkEqual(((C407640Frr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserCardPayload:%s,%s,%s", LIZ());
    }

    public C407640Frr(Object obj) {
        List<C439301ga> list = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = "";
        this.LIZJ = true;
    }
}
