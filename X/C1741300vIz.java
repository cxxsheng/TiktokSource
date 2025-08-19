package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741300vIz {

    @SerializedName("request_interval")
    public final int LIZ;

    @SerializedName("request_count")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1741300vIz) {
            return CheckNpe.checkEqual(((C1741300vIz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GifTabUpdate:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1741300vIz() {
        this(60000, 80);
    }

    public C1741300vIz(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
