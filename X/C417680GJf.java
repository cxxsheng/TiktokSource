package X;

import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCEstimateTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0GJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417680GJf {
    public long LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final List<AIGCEstimateTime> LJFF;
    public final List<AIGCEstimateTime> LJI;

    public C417680GJf() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C417680GJf) {
            return CheckNpe.checkEqual(((C417680GJf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCMemoryMobParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C417680GJf(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.LIZ = 0L;
        this.LIZIZ = "";
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = true;
        this.LJFF = arrayList;
        this.LJI = arrayList2;
    }
}
