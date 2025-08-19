package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C779902uQ {

    @SerializedName("message_split_en_char_count")
    public final int LIZ;

    @SerializedName("dynamic_min_delay")
    public final long LIZIZ;

    @SerializedName("dynamic_max_delay")
    public final long LIZJ;

    @SerializedName("stream_default_delay")
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779902uQ) {
            return CheckNpe.checkEqual(((C779902uQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InnerTyperConfig:%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C779902uQ() {
        this(3, 20L, 120L, 60L);
    }

    public C779902uQ(int i, long j, long j2, long j3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
