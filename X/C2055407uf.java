package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2055407uf {

    @SerializedName("duration_choices")
    public final List<Integer> LIZ;

    @SerializedName("link_state")
    public final int LIZIZ;

    @SerializedName("other_room_id")
    public final long LIZJ;

    @SerializedName("rules")
    public final List<C391201Xf> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2055407uf) {
            return CheckNpe.checkEqual(((C2055407uf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s,%s,%s", LIZ());
    }

    public C2055407uf() {
        this(CollectionsKt__CollectionsKt.emptyList(), 1, 0L, CollectionsKt__CollectionsKt.emptyList());
    }

    public C2055407uf(List<Integer> duration, int i, long j, List<C391201Xf> rules) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.LIZ = duration;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = rules;
    }
}
