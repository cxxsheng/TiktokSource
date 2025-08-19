package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378740EmL {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C378820EmT LJI;
    public final Map<String, Object> LJII;
    public Function1<? super C378810EmS, ? extends List<? extends InterfaceC375520Eh9>> LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C378740EmL) {
            return CheckNpe.checkEqual(((C378740EmL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMContactNetReadParam:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C378740EmL(List<String> uids, boolean z, String source, boolean z2, boolean z3, boolean z4, C378820EmT diffConfig, Map<String, ? extends Object> netExtraQuery) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(diffConfig, "diffConfig");
        Intrinsics.checkNotNullParameter(netExtraQuery, "netExtraQuery");
        this.LIZ = uids;
        this.LIZIZ = z;
        this.LIZJ = source;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = diffConfig;
        this.LJII = netExtraQuery;
    }
}
