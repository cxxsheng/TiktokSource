package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775960UPf {

    @SerializedName("reply_image")
    public final long LIZ;

    @SerializedName("reply_location")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775960UPf) {
            return CheckNpe.checkEqual(((C775960UPf) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplyExitTime:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C775960UPf() {
        this(86400L, 86400L);
    }

    public C775960UPf(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
