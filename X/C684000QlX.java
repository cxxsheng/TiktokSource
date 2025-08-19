package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684000QlX {
    public final Pair<Integer, Integer> LIZ;
    public final C683990QlW LIZIZ;
    public final CharSequence LIZJ;

    public C684000QlX() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684000QlX) {
            return CheckNpe.checkEqual(((C684000QlX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanCenterShootHintStates:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C684000QlX(int i) {
        this(new Pair(0, 0), new C683990QlW(true, true), "scan");
    }

    public C684000QlX(Pair<Integer, Integer> orientationData, C683990QlW balanceData, CharSequence currentTag) {
        Intrinsics.checkNotNullParameter(orientationData, "orientationData");
        Intrinsics.checkNotNullParameter(balanceData, "balanceData");
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        this.LIZ = orientationData;
        this.LIZIZ = balanceData;
        this.LIZJ = currentTag;
    }

    public static C684000QlX LIZ(C684000QlX c684000QlX, Pair orientationData, C683990QlW balanceData, CharSequence currentTag, int i) {
        if ((i & 1) != 0) {
            orientationData = c684000QlX.LIZ;
        }
        if ((i & 2) != 0) {
            balanceData = c684000QlX.LIZIZ;
        }
        if ((i & 4) != 0) {
            currentTag = c684000QlX.LIZJ;
        }
        c684000QlX.getClass();
        Intrinsics.checkNotNullParameter(orientationData, "orientationData");
        Intrinsics.checkNotNullParameter(balanceData, "balanceData");
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return new C684000QlX(orientationData, balanceData, currentTag);
    }
}
