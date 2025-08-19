package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Edk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373410Edk {

    @SerializedName("cache_limit")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C373410Edk) {
            return CheckNpe.checkEqual(((C373410Edk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationCreateProcessOptDownloadEffectCoverConfig$Config:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C373410Edk() {
        this(3);
    }

    public C373410Edk(int i) {
        this.LIZ = i;
    }
}
