package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wT1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785960wT1 {
    public static final Set<String> LJIIIIZZ;
    public static final Set<String> LJIIIZ;
    public static final Set<String> LJIIJ;
    public static final Set<String> LJIIJJI;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final long LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, this.LJI, Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1785960wT1) {
            return CheckNpe.checkEqual(((C1785960wT1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowLynxEventCardCommonEntity:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    static {
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"scene_id", "business"});
        LJIIIIZZ = of;
        Set<String> of2 = SetsKt__SetsKt.setOf((Object[]) new String[]{"scene_id", "business"});
        LJIIIZ = of2;
        LJIIJ = of;
        LJIIJJI = of2;
    }

    public C1785960wT1(int i, String userId, String sceneId, String business, String data, long j, long j2, String reservedString) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reservedString, "reservedString");
        this.LIZ = userId;
        this.LIZIZ = sceneId;
        this.LIZJ = business;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = data;
        this.LJI = reservedString;
        this.LJII = j2;
    }
}
