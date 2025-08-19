package X;

import com.ss.android.mannor.api.mob.MannorComponentLoadLifecycle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21503318yq {
    public static final C21503318yq LJI = new C21503318yq(MannorComponentLoadLifecycle.NotAvailable);
    public final String LIZ;
    public final MannorComponentLoadLifecycle LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;
    public final Map<String, Object> LJFF;

    public C21503318yq() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21503318yq) {
            return CheckNpe.checkEqual(((C21503318yq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MannorAdShowEventConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21503318yq(MannorComponentLoadLifecycle bindComponentLoadLifecycle) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Intrinsics.checkNotNullParameter(bindComponentLoadLifecycle, "bindComponentLoadLifecycle");
        this.LIZ = "";
        this.LIZIZ = bindComponentLoadLifecycle;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = map;
        this.LJFF = map2;
    }
}
