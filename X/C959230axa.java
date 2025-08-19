package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959230axa {

    @SerializedName("duration")
    public final long LIZ;

    @SerializedName("random_count")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959230axa) {
            return CheckNpe.checkEqual(((C959230axa) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMRandomAlbumOpt$ImRandomAlbumOptConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C959230axa() {
        this(2100L, 12);
    }

    public C959230axa(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
