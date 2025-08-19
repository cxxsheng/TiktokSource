package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0b6M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964670b6M {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    @SerializedName("zip_url_list")
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964670b6M) {
            return CheckNpe.checkEqual(((C964670b6M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileUrl:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C964670b6M() {
        this(null, null, null);
    }

    public C964670b6M(String str, List<String> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
