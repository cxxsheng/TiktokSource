package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iU3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248440iU3 {

    @SerializedName("api_ids")
    public final Set<Integer> LIZ;

    @SerializedName("invoke_type")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248440iU3) {
            return CheckNpe.checkEqual(((C1248440iU3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AllowNetworkIdConfig:%s,%s", LIZ());
    }

    public C1248440iU3() {
        this(SetsKt__SetsKt.emptySet(), "around");
    }

    public C1248440iU3(Set<Integer> set, String str) {
        this.LIZ = set;
        this.LIZIZ = str;
    }
}
