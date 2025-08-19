package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248450iU4 {

    @SerializedName("end_with_domains")
    public final Set<String> LIZ;

    @SerializedName("start_with_paths")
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
        if (obj instanceof C1248450iU4) {
            return CheckNpe.checkEqual(((C1248450iU4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AllowNetworkApiConfig:%s,%s,%s", LIZ());
    }

    public C1248450iU4() {
        this(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), "around");
    }

    public C1248450iU4(Set<String> set, Set<String> set2, String str) {
        this.LIZ = set;
        this.LIZIZ = set2;
        this.LIZJ = str;
    }
}
