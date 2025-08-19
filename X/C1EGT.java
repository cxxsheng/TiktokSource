package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EGT, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGT {
    public final String LIZ;
    public final int LIZIZ;
    public final C0CZU LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1EGT) {
            return CheckNpe.checkEqual(((C1EGT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlenderReloadConfig:%s,%s,%s", LIZ());
    }

    public C1EGT(String apiName, int i, C0CZU apiConfig) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
        this.LIZ = apiName;
        this.LIZIZ = i;
        this.LIZJ = apiConfig;
    }
}
