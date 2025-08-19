package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776770USi {

    @SerializedName("anchor_suffix_ui")
    public final int LIZ;

    @SerializedName("title_replace")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776770USi) {
            return CheckNpe.checkEqual(((C776770USi) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorSuffixUIConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C776770USi() {
        this(0, 0);
    }

    public C776770USi(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
