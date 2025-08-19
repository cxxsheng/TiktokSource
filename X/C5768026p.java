package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.026p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5768026p {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName("domains")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5768026p) {
            return CheckNpe.checkEqual(((C5768026p) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecBDomain:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C5768026p() {
        this(-1L, CollectionsKt__CollectionsKt.emptyList());
    }

    public C5768026p(long j, List<String> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
