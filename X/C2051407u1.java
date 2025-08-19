package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07u1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2051407u1 {

    @SerializedName("compensate_page_selected")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2051407u1) {
            return CheckNpe.checkEqual(((C2051407u1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongVideoRelateFixConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2051407u1() {
        this(true);
    }

    public C2051407u1(boolean z) {
        this.LIZ = z;
    }
}
