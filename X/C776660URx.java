package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776660URx {

    @SerializedName("max_delete_count")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776660URx) {
            return CheckNpe.checkEqual(((C776660URx) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchDeleteItemConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C776660URx() {
        this(20);
    }

    public C776660URx(int i) {
        this.LIZ = i;
    }
}
