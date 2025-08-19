package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0m6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387570m6S {
    public static final C1387570m6S LIZJ = new C1387570m6S(6, 4);

    @SerializedName("month")
    public final int LIZ;

    @SerializedName("day")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1387570m6S) {
            return CheckNpe.checkEqual(((C1387570m6S) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlashbackDayDenyList$DenyDateModel:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1387570m6S(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
