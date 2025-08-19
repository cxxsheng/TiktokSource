package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8224033b {

    @SerializedName("pre_load_more")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8224033b) {
            return CheckNpe.checkEqual(((C8224033b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchVideoLoadMoreConfig:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C8224033b() {
        this(3);
    }

    public C8224033b(int i) {
        this.LIZ = i;
    }
}
