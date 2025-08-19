package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247860iT7 {
    public final String LIZ;
    public final List<Integer> LIZIZ;
    public final boolean LIZJ;
    public final List<Integer> LIZLLL;
    public final List<C1247820iT3> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247860iT7) {
            return CheckNpe.checkEqual(((C1247860iT7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneRuleInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C1247860iT7(List list, List list2, List list3, String str, int i) {
        list = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        list2 = (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2;
        list3 = (i & 16) != 0 ? new ArrayList() : list3;
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = false;
        this.LIZLLL = list2;
        this.LJ = list3;
    }
}
