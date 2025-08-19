package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URV {

    @SerializedName("limit_count")
    public final int LIZ;

    @SerializedName("inspirations")
    public final List<C784660UjV> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URV) {
            return CheckNpe.checkEqual(((C0URV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicDetailInterestConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<C784660UjV> LIZIZ() {
        return this.LIZIZ;
    }

    public C0URV() {
        this(0, CollectionsKt__CollectionsKt.emptyList());
    }

    public C0URV(int i, List<C784660UjV> inspirations) {
        Intrinsics.checkNotNullParameter(inspirations, "inspirations");
        this.LIZ = i;
        this.LIZIZ = inspirations;
    }
}
