package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929320aBL {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_all_component")
    public final boolean LIZIZ;

    @SerializedName("enable_new_impl")
    public final boolean LIZJ;

    @SerializedName("enable_duration_record")
    public final boolean LIZLLL;

    @SerializedName("enable_record_all_bind_components")
    public final boolean LJ;

    @SerializedName("record_components")
    public final List<String> LJFF;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C929320aBL) {
            return CheckNpe.checkEqual(((C929320aBL) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentTraceConfigModel:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }

    public C929320aBL() {
        this(true, false, true, false, true, CollectionsKt__CollectionsKt.emptyList());
    }

    public C929320aBL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<String> recordComponents) {
        Intrinsics.checkNotNullParameter(recordComponents, "recordComponents");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = recordComponents;
    }
}
