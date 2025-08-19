package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680850QgS {
    public final Pair<Boolean, String> LIZ;
    public final Pair<Integer, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C680850QgS)) {
            return false;
        }
        C680850QgS c680850QgS = (C680850QgS) obj;
        return Intrinsics.areEqual(this.LIZ, c680850QgS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c680850QgS.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Pair<Integer, Integer> pair = this.LIZIZ;
        return iHashCode + (pair == null ? 0 : pair.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCCameraDoneSceneStates(show=");
        sb.append(this.LIZ);
        sb.append(", maskViewData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C680850QgS(Pair<Boolean, String> show, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(show, "show");
        this.LIZ = show;
        this.LIZIZ = pair;
    }

    public static C680850QgS LIZ(C680850QgS c680850QgS, Pair show, Pair pair, int i) {
        if ((i & 1) != 0) {
            show = c680850QgS.LIZ;
        }
        if ((i & 2) != 0) {
            pair = c680850QgS.LIZIZ;
        }
        c680850QgS.getClass();
        Intrinsics.checkNotNullParameter(show, "show");
        return new C680850QgS(show, pair);
    }
}
