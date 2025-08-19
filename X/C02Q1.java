package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Q1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Q1 {
    public final String LIZ;
    public final int LIZIZ;
    public final List<C07G7> LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02Q1) {
            return CheckNpe.checkEqual(((C02Q1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LifeStrategy:%s,%s,%s,%s,%s", LIZ());
    }

    public C02Q1() {
        List<C07G7> conditions = CollectionsKt__CollectionsKt.emptyList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        this.LIZ = "";
        this.LIZIZ = 0;
        this.LIZJ = conditions;
        this.LIZLLL = "";
        this.LJ = linkedHashMap;
    }
}
