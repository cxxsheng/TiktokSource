package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b95, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966360b95 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966360b95) {
            return CheckNpe.checkEqual(((C966360b95) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheConfigItem:%s,%s,%s,%s", LIZ());
    }

    public C966360b95(boolean z, boolean z2, List<String> apiStorageKeys, List<String> localStorageKeys) {
        Intrinsics.checkNotNullParameter(apiStorageKeys, "apiStorageKeys");
        Intrinsics.checkNotNullParameter(localStorageKeys, "localStorageKeys");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = apiStorageKeys;
        this.LIZLLL = localStorageKeys;
    }
}
