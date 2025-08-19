package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421901dm {

    @SerializedName("anchor_type")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C421901dm) {
            return CheckNpe.checkEqual(((C421901dm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorInfo:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C421901dm() {
        this(-1);
    }

    public C421901dm(int i) {
        this.LIZ = i;
    }
}
