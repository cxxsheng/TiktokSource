package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369290lcy {
    public boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<C1369280lcx> LIZLLL;

    public C1369290lcy() {
        this(null, null, null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1369290lcy) {
            return CheckNpe.checkEqual(((C1369290lcy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterTabModel:%s,%s,%s,%s", LIZ());
    }

    public C1369290lcy(String tabName, String tabID, List content, int i) {
        tabName = (i & 2) != 0 ? "" : tabName;
        tabID = (i & 4) != 0 ? "" : tabID;
        content = (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : content;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = false;
        this.LIZIZ = tabName;
        this.LIZJ = tabID;
        this.LIZLLL = content;
    }
}
