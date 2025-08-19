package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Au0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281570Au0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Map<String, Integer> LIZLLL;
    public final boolean LJ;

    public C281570Au0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C281570Au0)) {
            return false;
        }
        C281570Au0 c281570Au0 = (C281570Au0) obj;
        return this.LIZ == c281570Au0.LIZ && this.LIZIZ == c281570Au0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c281570Au0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c281570Au0.LIZLLL) && this.LJ == c281570Au0.LJ;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveIndependentGuideConfig(isShownGuide=");
        sb.append(this.LIZ);
        sb.append(", isShownClose=");
        sb.append(this.LIZIZ);
        sb.append(", currentDate=");
        sb.append(this.LIZJ);
        sb.append(", dateCountMap=");
        sb.append(this.LIZLLL);
        sb.append(", isFirstBackGround=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final C281570Au0 LIZIZ() {
        return new C281570Au0(0);
    }

    public /* synthetic */ C281570Au0(int i) {
        this("", new LinkedHashMap(), false, false, false);
    }

    public C281570Au0(String str, Map dateCountMap, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(dateCountMap, "dateCountMap");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = dateCountMap;
        this.LJ = z3;
    }

    public static C281570Au0 LIZ(C281570Au0 c281570Au0, boolean z, boolean z2, String str, Map map, boolean z3, int i) {
        boolean z4 = z3;
        Map dateCountMap = map;
        String str2 = str;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i & 1) != 0) {
            z6 = c281570Au0.LIZ;
        }
        if ((i & 2) != 0) {
            z5 = c281570Au0.LIZIZ;
        }
        if ((i & 4) != 0) {
            str2 = c281570Au0.LIZJ;
        }
        if ((i & 8) != 0) {
            dateCountMap = c281570Au0.LIZLLL;
        }
        if ((i & 16) != 0) {
            z4 = c281570Au0.LJ;
        }
        c281570Au0.getClass();
        Intrinsics.checkNotNullParameter(dateCountMap, "dateCountMap");
        return new C281570Au0(str2, dateCountMap, z6, z5, z4);
    }
}
