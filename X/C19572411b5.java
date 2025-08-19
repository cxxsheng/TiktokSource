package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11b5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19572411b5 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("host")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19572411b5) {
            return CheckNpe.checkEqual(((C19572411b5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdOrderRecordModelAB:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C19572411b5() {
        this(true, "https://ad.zijieapi.com");
    }

    public C19572411b5(boolean z, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = z;
        this.LIZIZ = host;
    }
}
