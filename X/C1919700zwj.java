package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919700zwj {

    @SerializedName("offline_version")
    public long LIZ;

    @SerializedName("online_version")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919700zwj) {
            return CheckNpe.checkEqual(((C1919700zwj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoTranscodeNAPlayerGeckoMinVersion$Config:%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C1919700zwj() {
        this(490002615L, 497653320L);
    }

    public C1919700zwj(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
