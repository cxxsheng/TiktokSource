package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19895512m6 {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19895512m6) {
            return CheckNpe.checkEqual(((C19895512m6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDiggResult:%s,%s", LIZ());
    }

    public C19895512m6(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = i;
    }
}
