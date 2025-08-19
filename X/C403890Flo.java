package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Flo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403890Flo {

    @SerializedName("gecko_cdn_retry_time")
    public final int LIZ;

    @SerializedName("force_skip_invalid_gecko")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403890Flo) {
            return CheckNpe.checkEqual(((C403890Flo) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArgusInitSetting:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C403890Flo() {
        this(0, false);
    }

    public C403890Flo(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
