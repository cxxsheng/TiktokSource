package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248460iU5 {

    @SerializedName("content_types")
    public final Set<String> LIZ;

    @SerializedName("content_sub_types")
    public final Set<String> LIZIZ;

    @SerializedName("invoke_type")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248460iU5) {
            return CheckNpe.checkEqual(((C1248460iU5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AllowNetworkApmConfig:%s,%s,%s", LIZ());
    }

    public C1248460iU5() {
        this(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), "around");
    }

    public C1248460iU5(Set<String> set, Set<String> set2, String str) {
        this.LIZ = set;
        this.LIZIZ = set2;
        this.LIZJ = str;
    }
}
