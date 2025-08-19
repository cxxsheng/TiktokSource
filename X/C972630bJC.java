package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972630bJC<E> extends AbstractC972640bJD {
    public final List<E> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C972630bJC) {
            return CheckNpe.checkEqual(((C972630bJC) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewResponse$ListResponse:%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC972640bJD
    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public C972630bJC() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C972630bJC(List<? extends E> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
