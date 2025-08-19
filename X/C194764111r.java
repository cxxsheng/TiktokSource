package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194764111r<T> {
    public final List<T> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C194764111r() {
        this((List) null, false, 7);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194764111r) {
            return CheckNpe.checkEqual(((C194764111r) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RawListState:%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C194764111r(List<? extends T> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }

    public /* synthetic */ C194764111r(List list, boolean z, int i) {
        this((i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i & 2) != 0 ? false : z, false);
    }

    public static C194764111r LIZ(C194764111r c194764111r, List list, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            list = c194764111r.LIZ;
        }
        if ((i & 2) != 0) {
            z = c194764111r.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c194764111r.LIZJ;
        }
        c194764111r.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        return new C194764111r(list, z, z2);
    }
}
