package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961450b1A {

    @SerializedName("pattern_luckydog_short_token")
    public final String LIZ;

    @SerializedName("clipboard_toast")
    public final String LIZIZ;

    @SerializedName("open_clipboard_toast")
    public final boolean LIZJ;

    @SerializedName("optimize_type")
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961450b1A) {
            return CheckNpe.checkEqual(((C961450b1A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AcquisitionFinishOptimization:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C961450b1A(String str, String str2, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = i;
    }
}
