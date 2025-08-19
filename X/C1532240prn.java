package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0prn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532240prn {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1532240prn) {
            return CheckNpe.checkEqual(((C1532240prn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeckoInfo:%s,%s", LIZ());
    }

    public C1532240prn(String accessKey, String rootDir) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.LIZ = accessKey;
        this.LIZIZ = rootDir;
    }
}
