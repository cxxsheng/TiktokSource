package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRG {

    @SerializedName("disable_pre_request_nfk")
    public final boolean LIZ;

    @SerializedName("use_non_main_callback")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRG) {
            return CheckNpe.checkEqual(((C0LRG) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CJNfcConfigBean:%s,%s", LIZIZ());
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C0LRG() {
        this(false, true);
    }

    public final boolean LIZ() {
        return !this.LIZ;
    }

    public C0LRG(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
