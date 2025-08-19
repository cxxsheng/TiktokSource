package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Lzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565360Lzf {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("play_duration")
    public final long LIZ;

    @SerializedName("loop_status")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C565360Lzf) {
            return CheckNpe.checkEqual(((C565360Lzf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayInfo:%s,%s", LIZ());
    }

    public C565360Lzf() {
        this(0L, 0);
    }

    public C565360Lzf(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
