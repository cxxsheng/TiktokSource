package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ynU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875530ynU {

    @SerializedName("not_more_than_15s")
    public final int LIZ;

    @SerializedName("more_than_15s_and_not_more_than_30s")
    public final int LIZIZ;

    @SerializedName("more_than_30s_and_not_more_than_60s")
    public final int LIZJ;

    @SerializedName("more_than_60s")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1875530ynU) {
            return CheckNpe.checkEqual(((C1875530ynU) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumUploadVideoExtractFrameNumber$ExtractFrameNumber:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1875530ynU() {
        this(5, 5, 5, 5);
    }

    public C1875530ynU(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
