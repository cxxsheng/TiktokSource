package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100D, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100D {
    public String LIZ;
    public List<? extends Object> LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public C100D() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C100D) {
            return CheckNpe.checkEqual(((C100D) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingCleanPayload:%s,%s,%s,%s", LIZ());
    }

    public C100D(int i) {
        List<? extends Object> list = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = "";
        this.LIZIZ = list;
        this.LIZJ = 0;
        this.LIZLLL = "";
    }
}
