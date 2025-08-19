package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iUF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248560iUF {

    @SerializedName("authority")
    public final String LIZ;

    @SerializedName("monitor_normal")
    public final double LIZIZ;

    @SerializedName("monitor_error")
    public final double LIZJ;

    @SerializedName("data_types")
    public final List<String> LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248560iUF) {
            return CheckNpe.checkEqual(((C1248560iUF) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterestContentProviderConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final double LIZIZ() {
        return this.LIZJ;
    }

    public final double LIZJ() {
        return this.LIZIZ;
    }

    public C1248560iUF() {
        this("", 0.0d, 0.0d, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1248560iUF(String str, double d, double d2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = d;
        this.LIZJ = d2;
        this.LIZLLL = list;
    }
}
