package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382590lyQ {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("dataSize")
    public final long LIZIZ;

    @SerializedName("dataType")
    public final int LIZJ;

    @SerializedName("version")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1382590lyQ) {
            return CheckNpe.checkEqual(((C1382590lyQ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransHeader:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1382590lyQ() {
        this("", 0L, 0, 1);
    }

    public C1382590lyQ(String uri, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
