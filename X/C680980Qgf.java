package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680980Qgf {
    public final UIEvent<C681010Qgi> LIZ;
    public final boolean LIZIZ;
    public final Pair<Integer, Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C680980Qgf)) {
            return false;
        }
        C680980Qgf c680980Qgf = (C680980Qgf) obj;
        return Intrinsics.areEqual(this.LIZ, c680980Qgf.LIZ) && this.LIZIZ == c680980Qgf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c680980Qgf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Pair<Integer, Integer> pair = this.LIZJ;
        return iHashCode + (pair == null ? 0 : pair.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCCameraGuideSceneStates(currentCameraGuideConfig=");
        sb.append(this.LIZ);
        sb.append(", uiVisible=");
        sb.append(this.LIZIZ);
        sb.append(", relayoutEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C680980Qgf(UIEvent<C681010Qgi> currentCameraGuideConfig, boolean z, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(currentCameraGuideConfig, "currentCameraGuideConfig");
        this.LIZ = currentCameraGuideConfig;
        this.LIZIZ = z;
        this.LIZJ = pair;
    }

    public static C680980Qgf LIZ(C680980Qgf c680980Qgf, UIEvent currentCameraGuideConfig, boolean z, Pair pair, int i) {
        if ((i & 1) != 0) {
            currentCameraGuideConfig = c680980Qgf.LIZ;
        }
        if ((i & 2) != 0) {
            z = c680980Qgf.LIZIZ;
        }
        if ((i & 4) != 0) {
            pair = c680980Qgf.LIZJ;
        }
        c680980Qgf.getClass();
        Intrinsics.checkNotNullParameter(currentCameraGuideConfig, "currentCameraGuideConfig");
        return new C680980Qgf(currentCameraGuideConfig, z, pair);
    }
}
