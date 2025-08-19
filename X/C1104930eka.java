package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.0eka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104930eka {

    @SerializedName("show_total_times")
    public int LIZ;

    @SerializedName("show_daily_times")
    public final int LIZIZ;

    @SerializedName("show_hour_times")
    public final int LIZJ;

    @SerializedName("show_minute_times")
    public final int LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1104930eka() {
        int i = 0;
        this(i, i, i, i, 15, null);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1104930eka) {
            return CheckNpe.checkEqual(((C1104930eka) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FreqTimeInfo:%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public C1104930eka(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }

    public /* synthetic */ C1104930eka(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? -1 : i2, (i5 & 4) != 0 ? -1 : i3, (i5 & 8) != 0 ? -1 : i4);
    }
}
