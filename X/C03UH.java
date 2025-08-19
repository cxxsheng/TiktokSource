package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03UH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UH {

    @SerializedName("first_show_timestamp")
    public final long LIZ;

    @SerializedName("show_count")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03UH) {
            return CheckNpe.checkEqual(((C03UH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicPromotionRepo$ShownAnchorRecord:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C03UH(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
