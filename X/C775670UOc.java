package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775670UOc {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("preload_num")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775670UOc) {
            return CheckNpe.checkEqual(((C775670UOc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMExtDtailAdaptingExtensionData:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C775670UOc() {
        this(false, 0);
    }

    public C775670UOc(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
