package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547990LUk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547990LUk) {
            return CheckNpe.checkEqual(((C547990LUk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcVideoPlayResInfo:%s,%s,%s", LIZ());
    }

    public C547990LUk(String primaryUrl, String secondaryUrl, String key) {
        Intrinsics.checkNotNullParameter(primaryUrl, "primaryUrl");
        Intrinsics.checkNotNullParameter(secondaryUrl, "secondaryUrl");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = primaryUrl;
        this.LIZIZ = secondaryUrl;
        this.LIZJ = key;
    }
}
