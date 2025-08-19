package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.083J, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083J {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("keywordActions")
    public final Map<String, List<String>> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C083J) {
            return CheckNpe.checkEqual(((C083J) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportFilterConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZIZ;
    }

    public C083J() {
        this(false, MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C083J(boolean z, Map<String, ? extends List<String>> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
