package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684100Qlh {
    public final Pair<Integer, Integer> LIZ;
    public final CharSequence LIZIZ;

    public C684100Qlh() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684100Qlh) {
            return CheckNpe.checkEqual(((C684100Qlh) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanCenterTabHintStates:%s,%s", LIZIZ());
    }

    public /* synthetic */ C684100Qlh(int i) {
        this(new Pair(0, 0), "scan");
    }

    public C684100Qlh(Pair<Integer, Integer> orientationData, CharSequence currentTag) {
        Intrinsics.checkNotNullParameter(orientationData, "orientationData");
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        this.LIZ = orientationData;
        this.LIZIZ = currentTag;
    }

    public static C684100Qlh LIZ(C684100Qlh c684100Qlh, Pair orientationData, CharSequence currentTag, int i) {
        if ((i & 1) != 0) {
            orientationData = c684100Qlh.LIZ;
        }
        if ((i & 2) != 0) {
            currentTag = c684100Qlh.LIZIZ;
        }
        c684100Qlh.getClass();
        Intrinsics.checkNotNullParameter(orientationData, "orientationData");
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return new C684100Qlh(orientationData, currentTag);
    }
}
