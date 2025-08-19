package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRO {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fallback_delay")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRO) {
            return CheckNpe.checkEqual(((C0LRO) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheCardPlayConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C0LRO() {
        this(false, PageSessionHandleDelay.DEFAULT);
    }

    public C0LRO(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
