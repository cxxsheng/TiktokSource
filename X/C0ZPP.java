package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZPP, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPP {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("event_name")
    public final String LIZIZ;

    @SerializedName("origin_content")
    public final String LIZJ;

    @SerializedName("timestamp")
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZPP) {
            return CheckNpe.checkEqual(((C0ZPP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectorTransf$LogTrace:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C0ZPP(String str, String str2, String str3, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
    }
}
