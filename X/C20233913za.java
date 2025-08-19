package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20233913za {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("keep_count")
    public final int LIZIZ;

    @SerializedName("change_count")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20233913za) {
            return CheckNpe.checkEqual(((C20233913za) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedOnBackPressedContentOptBean:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C20233913za() {
        this(-1, 0, 3);
    }

    public C20233913za(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
