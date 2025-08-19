package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bE7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969480bE7 {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969480bE7) {
            return CheckNpe.checkEqual(((C969480bE7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HandlerInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C969480bE7() {
        this(-1, "", "", false, -1, CollectionsKt__CollectionsKt.emptyList());
    }

    public C969480bE7(int i, String owner, String desc, boolean z, int i2, List uriList) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = owner;
        this.LIZIZ = uriList;
        this.LIZJ = desc;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = i2;
    }
}
