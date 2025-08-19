package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760160Tl5 {
    public final List<C752010TVc> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C760160Tl5) {
            return CheckNpe.checkEqual(((C760160Tl5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverData:%s,%s", LIZ());
    }

    public C760160Tl5(List<C752010TVc> thumbnailPaths, int i) {
        Intrinsics.checkNotNullParameter(thumbnailPaths, "thumbnailPaths");
        this.LIZ = thumbnailPaths;
        this.LIZIZ = i;
    }
}
