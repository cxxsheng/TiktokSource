package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759160vln {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759160vln) {
            return CheckNpe.checkEqual(((C1759160vln) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2FeedNita:%s,%s", LIZ());
    }

    public C1759160vln(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = i;
        this.LIZIZ = tag;
    }
}
