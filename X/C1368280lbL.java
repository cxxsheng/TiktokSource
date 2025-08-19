package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368280lbL {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368280lbL) {
            return CheckNpe.checkEqual(((C1368280lbL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterPaths:%s,%s", LIZ());
    }

    public C1368280lbL(String filterFilePath, String filterFolder) {
        Intrinsics.checkNotNullParameter(filterFilePath, "filterFilePath");
        Intrinsics.checkNotNullParameter(filterFolder, "filterFolder");
        this.LIZ = filterFilePath;
        this.LIZIZ = filterFolder;
    }
}
