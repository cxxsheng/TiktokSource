package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Supplier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSN {
    public final C1391850mDM LIZ;
    public final C1391890mDQ LIZIZ;
    public final Supplier<String> LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RSN)) {
            return false;
        }
        C0RSN c0rsn = (C0RSN) obj;
        return Intrinsics.areEqual(this.LIZ, c0rsn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rsn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0rsn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0rsn.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Supplier<String> supplier = this.LIZJ;
        int iHashCode2 = (iHashCode + (supplier == null ? 0 : supplier.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CXBeautyConfig(abConfig=");
        sb.append(this.LIZ);
        sb.append(", providerConfig=");
        sb.append(this.LIZIZ);
        sb.append(", panelSupplier=");
        sb.append(this.LIZJ);
        sb.append(", ignoreABgroup=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RSN(C1391850mDM abConfig, C1391890mDQ providerConfig, Supplier<String> supplier, Boolean bool) {
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        this.LIZ = abConfig;
        this.LIZIZ = providerConfig;
        this.LIZJ = supplier;
        this.LIZLLL = bool;
    }
}
