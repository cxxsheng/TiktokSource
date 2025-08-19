package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371470lgU {
    public final C1371490lgW LIZ;
    public final C1371280lgB LIZIZ;

    public C1371470lgU() {
        this((C1371280lgB) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371470lgU)) {
            return false;
        }
        C1371470lgU c1371470lgU = (C1371470lgU) obj;
        return Intrinsics.areEqual(this.LIZ, c1371470lgU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1371470lgU.LIZIZ);
    }

    public final int hashCode() {
        C1371490lgW c1371490lgW = this.LIZ;
        int iHashCode = (c1371490lgW == null ? 0 : c1371490lgW.hashCode()) * 31;
        C1371280lgB c1371280lgB = this.LIZIZ;
        return iHashCode + (c1371280lgB != null ? c1371280lgB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStyleInfo(effect=");
        sb.append(this.LIZ);
        sb.append(", textParas=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1371470lgU(C1371280lgB c1371280lgB, int i) {
        this((C1371490lgW) null, (i & 2) != 0 ? null : c1371280lgB);
    }

    public C1371470lgU(C1371490lgW c1371490lgW, C1371280lgB c1371280lgB) {
        this.LIZ = c1371490lgW;
        this.LIZIZ = c1371280lgB;
    }
}
