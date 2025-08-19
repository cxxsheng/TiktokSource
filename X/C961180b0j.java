package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961180b0j {

    @SerializedName("conversation_threshold")
    public final int LIZ;

    @SerializedName("message_threshold")
    public final int LIZIZ;

    @SerializedName("guide_interval_days")
    public final int LIZJ;

    @SerializedName("guide_max_closed")
    public final int LIZLLL;

    @SerializedName("custom_word_max_quantity")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961180b0j) {
            return CheckNpe.checkEqual(((C961180b0j) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CustomBlockConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C961180b0j() {
        this(50, 100, 7, 2, 5);
    }

    public C961180b0j(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
