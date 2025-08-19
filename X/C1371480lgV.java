package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371480lgV implements C0U1B {
    public final String LIZ;
    public final InterfaceC1371260lg9 LIZIZ;
    public final C1371470lgU LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371480lgV)) {
            return false;
        }
        C1371480lgV c1371480lgV = (C1371480lgV) obj;
        return Intrinsics.areEqual(this.LIZ, c1371480lgV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1371480lgV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1371480lgV.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C1371470lgU c1371470lgU = this.LIZJ;
        return iHashCode + (c1371470lgU == null ? 0 : c1371470lgU.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStyleModify(layerID=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", textParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1371480lgV(String layerID, InterfaceC1371260lg9 type, C1371470lgU c1371470lgU) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = layerID;
        this.LIZIZ = type;
        this.LIZJ = c1371470lgU;
    }
}
