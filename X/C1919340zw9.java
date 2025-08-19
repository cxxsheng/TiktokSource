package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919340zw9 {

    @SerializedName("show_count")
    public final int LIZ;

    @SerializedName("exit_days")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919340zw9) {
            return CheckNpe.checkEqual(((C1919340zw9) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OtherProfileSyncContactNameConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1919340zw9() {
        this(3, 7);
    }

    public C1919340zw9(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
