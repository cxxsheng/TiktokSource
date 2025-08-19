package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680130QfI {
    public final int LIZ;
    public final Pair<Integer, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C680130QfI)) {
            return false;
        }
        C680130QfI c680130QfI = (C680130QfI) obj;
        return this.LIZ == c680130QfI.LIZ && Intrinsics.areEqual(this.LIZIZ, c680130QfI.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Pair<Integer, Integer> pair = this.LIZIZ;
        return i + (pair == null ? 0 : pair.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCCameraFlashUISceneStates(flashMode=");
        sb.append(this.LIZ);
        sb.append(", maskViewData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C680130QfI(int i, Pair<Integer, Integer> pair) {
        this.LIZ = i;
        this.LIZIZ = pair;
    }
}
