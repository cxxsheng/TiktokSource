package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548970LYe {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fetch_interval")
    public final long LIZIZ;

    @SerializedName("entrances")
    public final List<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548970LYe) {
            return CheckNpe.checkEqual(((C548970LYe) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoCreateLiveStatusConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C548970LYe() {
        this(false, 10L, CollectionsKt__CollectionsKt.mutableListOf("homepage_hot", "homepage_follow", "homepage_familiar", "homepage_fresh"));
    }

    public C548970LYe(boolean z, long j, List<String> entrances) {
        Intrinsics.checkNotNullParameter(entrances, "entrances");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = entrances;
    }
}
