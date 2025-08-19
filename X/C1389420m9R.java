package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389420m9R {
    public final boolean LIZ;
    public final Triple<Integer, Integer, Integer> LIZIZ;
    public final boolean LIZJ;

    public C1389420m9R() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389420m9R)) {
            return false;
        }
        C1389420m9R c1389420m9R = (C1389420m9R) obj;
        return this.LIZ == c1389420m9R.LIZ && Intrinsics.areEqual(this.LIZIZ, c1389420m9R.LIZIZ) && this.LIZJ == c1389420m9R.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Triple<Integer, Integer, Integer> triple = this.LIZIZ;
        return ((i + (triple == null ? 0 : triple.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationEntranceSceneStates(entranceShow=");
        sb.append(this.LIZ);
        sb.append(", startLocation=");
        sb.append(this.LIZIZ);
        sb.append(", hasShowPrompt=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1389420m9R(boolean z, int i) {
        this(false, null, (i & 4) != 0 ? true : z);
    }

    public C1389420m9R(boolean z, Triple<Integer, Integer, Integer> triple, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = triple;
        this.LIZJ = z2;
    }
}
