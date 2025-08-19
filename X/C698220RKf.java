package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698220RKf {

    @SerializedName("is_prior_to_effect")
    public final boolean LIZ;

    @SerializedName("only_consume_config")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C698220RKf) {
            return CheckNpe.checkEqual(((C698220RKf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConfigItem:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C698220RKf() {
        this(false, false);
    }

    public C698220RKf(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
