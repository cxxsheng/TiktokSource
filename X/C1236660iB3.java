package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236660iB3 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("block_switch")
    public final boolean LIZIZ;

    @SerializedName("filter_protocol")
    public final List<String> LIZJ;

    @SerializedName("net_timeout")
    public final long LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236660iB3) {
            return CheckNpe.checkEqual(((C1236660iB3) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeclinkConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public C1236660iB3() {
        this(false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https", "http"}), 10L);
    }

    public C1236660iB3(boolean z, boolean z2, List<String> list, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = j;
    }
}
