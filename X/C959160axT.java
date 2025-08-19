package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959160axT {

    @SerializedName("preload_bubble")
    public boolean LIZ;

    @SerializedName("self_preload_num")
    public int LIZIZ;

    @SerializedName("other_self_preload_num")
    public int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959160axT) {
            return CheckNpe.checkEqual(((C959160axT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadBubbleConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C959160axT() {
        this(true, 3, 5);
    }

    public C959160axT(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
