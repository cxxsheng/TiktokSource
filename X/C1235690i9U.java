package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0i9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235690i9U {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("report_filter")
    public C1235880i9n LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235690i9U) {
            return CheckNpe.checkEqual(((C1235690i9U) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExportedComposeConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final C1235880i9n LIZJ() {
        return this.LIZIZ;
    }

    public C1235690i9U() {
        this(false, new C1235880i9n(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")));
    }

    public final void LIZLLL(C1235880i9n c1235880i9n) {
        this.LIZIZ = c1235880i9n;
    }

    public C1235690i9U(boolean z, C1235880i9n c1235880i9n) {
        this.LIZ = z;
        this.LIZIZ = c1235880i9n;
    }
}
