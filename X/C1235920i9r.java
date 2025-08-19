package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235920i9r {

    @SerializedName("bundle_include_key")
    public final List<String> LIZ;

    @SerializedName("query_include_key")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235920i9r) {
            return CheckNpe.checkEqual(((C1235920i9r) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportFilterConfig:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1235920i9r() {
        this(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none"));
    }

    public C1235920i9r(List<String> bundle_include_key, List<String> query_include_key) {
        Intrinsics.checkNotNullParameter(bundle_include_key, "bundle_include_key");
        Intrinsics.checkNotNullParameter(query_include_key, "query_include_key");
        this.LIZ = bundle_include_key;
        this.LIZIZ = query_include_key;
    }
}
