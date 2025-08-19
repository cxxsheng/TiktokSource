package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788990UqU {
    public final List<Class<? extends C1IWY>> LIZ;
    public final List<C1IWY> LIZIZ;

    public C788990UqU() {
        this(null, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C788990UqU) {
            return CheckNpe.checkEqual(((C788990UqU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchWebViewContainerConfig:%s,%s", LIZ());
    }

    public C788990UqU(List abilityObjectList, int i) {
        List<Class<? extends C1IWY>> abilityList;
        if ((i & 1) != 0) {
            abilityList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            abilityList = null;
        }
        abilityObjectList = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : abilityObjectList;
        Intrinsics.checkNotNullParameter(abilityList, "abilityList");
        Intrinsics.checkNotNullParameter(abilityObjectList, "abilityObjectList");
        this.LIZ = abilityList;
        this.LIZIZ = abilityObjectList;
    }
}
