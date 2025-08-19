package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876030yoI {
    public final C1875930yo8 LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1876030yoI) {
            return CheckNpe.checkEqual(((C1876030yoI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumAutoFilmDownloadResource$AdjustResult:%s,%s", LIZ());
    }

    public C1876030yoI(C1875930yo8 result, boolean z) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
        this.LIZIZ = z;
    }
}
