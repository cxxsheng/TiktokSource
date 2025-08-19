package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Znf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914640Znf {

    @SerializedName("show_id")
    public final String LIZ;

    @SerializedName("number")
    public final long[] LIZIZ;

    @SerializedName("all_user")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C914640Znf)) {
            return false;
        }
        C914640Znf c914640Znf = (C914640Znf) obj;
        return Intrinsics.areEqual(this.LIZ, c914640Znf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c914640Znf.LIZIZ) && this.LIZJ == c914640Znf.LIZJ;
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KproPopupPeriod(show_id=");
        sb.append(this.LIZ);
        sb.append(", timePair=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", allUserShow=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C914640Znf(String show_id, long[] timePair, boolean z) {
        Intrinsics.checkNotNullParameter(show_id, "show_id");
        Intrinsics.checkNotNullParameter(timePair, "timePair");
        this.LIZ = show_id;
        this.LIZIZ = timePair;
        this.LIZJ = z;
    }
}
