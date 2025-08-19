package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435800nMF {
    public final C1435700nM5 LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1435800nMF) {
            return CheckNpe.checkEqual(((C1435800nMF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveComposerSQLiteHelperB$ChangInfo:%s,%s", LIZ());
    }

    public C1435800nMF(C1435700nM5 node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = node;
        this.LIZIZ = i;
    }
}
