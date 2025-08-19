package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653670Pdi {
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
        if (obj instanceof C653670Pdi) {
            return CheckNpe.checkEqual(((C653670Pdi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PracticeMusicUIState:%s,%s,%s", LIZ());
    }

    public C653670Pdi(String name, String duration, String authorName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(authorName, "authorName");
        this.LIZ = name;
        this.LIZIZ = duration;
        this.LIZJ = authorName;
    }
}
