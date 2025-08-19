package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0GTX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTX {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("task_expire_time")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GTX) {
            return CheckNpe.checkEqual(((C0GTX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetryConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C0GTX() {
        this(0, TimeUnit.DAYS.toSeconds(30L));
    }

    public C0GTX(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
