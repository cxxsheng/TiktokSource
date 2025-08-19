package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D11, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D11 {
    public final String LIZ;
    public C0D1H LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D11)) {
            return false;
        }
        C0D11 c0d11 = (C0D11) obj;
        return Intrinsics.areEqual(this.LIZ, c0d11.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d11.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0D1H c0d1h = this.LIZIZ;
        return iHashCode + (c0d1h == null ? 0 : c0d1h.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpSkuEventParams(sceneType=");
        sb.append(this.LIZ);
        sb.append(", skuInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D11(String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.LIZ = sceneType;
        this.LIZIZ = null;
    }
}
