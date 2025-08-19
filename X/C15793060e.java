package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15793060e {

    @SerializedName("explain_enable")
    public final int LIZ;

    @SerializedName("toolbar_enable")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15793060e) {
            return CheckNpe.checkEqual(((C15793060e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GamePromoteMiniEntranceConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C15793060e() {
        this(1, 1);
    }

    public C15793060e(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
