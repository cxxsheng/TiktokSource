package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959070axK {

    @SerializedName("batch_of_feed_contact_card_insert")
    public final int LIZ;

    @SerializedName("index_of_feed_contact_card_insert")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959070axK) {
            return CheckNpe.checkEqual(((C959070axK) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotFeedContactCardInsertConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C959070axK() {
        this(2, 2);
    }

    public C959070axK(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
