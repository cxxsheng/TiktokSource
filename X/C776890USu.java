package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776890USu {

    @SerializedName("clean_rules_if_earlier_than")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776890USu) {
            return CheckNpe.checkEqual(((C776890USu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DCardFreqControlSettings:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C776890USu() {
        this(0L);
    }

    public C776890USu(long j) {
        this.LIZ = j;
    }
}
