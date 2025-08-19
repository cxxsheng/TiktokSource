package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2054607uX {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("duration")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2054607uX) {
            return CheckNpe.checkEqual(((C2054607uX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongVideoPlusFeedStyleExp$LVideoFeedDescShowDurationConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C2054607uX() {
        this(false, 180L);
    }

    public C2054607uX(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
