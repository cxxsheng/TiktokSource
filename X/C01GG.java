package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GG {

    @SerializedName("timeline_idx")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GG) {
            return CheckNpe.checkEqual(((C01GG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveMsgPrepareLiveTextReq:%s", LIZ());
    }

    public C01GG() {
        this(0);
    }

    public C01GG(int i) {
        this.LIZ = i;
    }
}
