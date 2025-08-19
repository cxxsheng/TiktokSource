package X;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981320bXD {
    public final String LIZ;
    public String LIZIZ;
    public final BcmRawChain.Item LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C981320bXD)) {
            return false;
        }
        C981320bXD c981320bXD = (C981320bXD) obj;
        return Intrinsics.areEqual(this.LIZ, c981320bXD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c981320bXD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c981320bXD.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterIdCache(paramName=");
        sb.append(this.LIZ);
        sb.append(", frozenTag=");
        sb.append(this.LIZIZ);
        sb.append(", node=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C981320bXD(String paramName, BcmRawChain.Item node) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = paramName;
        this.LIZIZ = null;
        this.LIZJ = node;
    }
}
