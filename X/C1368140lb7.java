package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368140lb7 {
    public final boolean LIZ;
    public final Integer LIZIZ;
    public final Pair<Float, Float> LIZJ;
    public final Triple<Float, Float, Float> LIZLLL;

    public C1368140lb7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1368140lb7)) {
            return false;
        }
        C1368140lb7 c1368140lb7 = (C1368140lb7) obj;
        return this.LIZ == c1368140lb7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1368140lb7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1368140lb7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1368140lb7.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Pair<Float, Float> pair = this.LIZJ;
        int iHashCode2 = (iHashCode + (pair == null ? 0 : pair.hashCode())) * 31;
        Triple<Float, Float, Float> triple = this.LIZLLL;
        return iHashCode2 + (triple != null ? triple.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateLoadingStates(show=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", scale=");
        sb.append(this.LIZJ);
        sb.append(", scalePadding=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1368140lb7(int i) {
        this(false, null, null, null);
    }

    public C1368140lb7(boolean z, Integer num, Pair<Float, Float> pair, Triple<Float, Float, Float> triple) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = pair;
        this.LIZLLL = triple;
    }

    public static C1368140lb7 LIZ(C1368140lb7 c1368140lb7, boolean z, Integer num, Pair pair, Triple triple, int i) {
        if ((i & 1) != 0) {
            z = c1368140lb7.LIZ;
        }
        if ((i & 2) != 0) {
            num = c1368140lb7.LIZIZ;
        }
        if ((i & 4) != 0) {
            pair = c1368140lb7.LIZJ;
        }
        if ((i & 8) != 0) {
            triple = c1368140lb7.LIZLLL;
        }
        c1368140lb7.getClass();
        return new C1368140lb7(z, num, pair, triple);
    }
}
