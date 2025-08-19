package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368330EPk {

    @SerializedName("max_len")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368330EPk) {
            return CheckNpe.checkEqual(((C368330EPk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImAutoSearchConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C368330EPk() {
        this(20);
    }

    public C368330EPk(int i) {
        this.LIZ = i;
    }
}
