package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10k1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19373010k1 implements InterfaceC19346010ff {
    public final AbstractC19373610k7 LIZ;
    public final List<InterfaceC1856910yJS> LIZIZ;
    public final C2046507tE LIZJ;

    public C19373010k1() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19373010k1)) {
            return false;
        }
        C19373010k1 c19373010k1 = (C19373010k1) obj;
        return Intrinsics.areEqual(this.LIZ, c19373010k1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19373010k1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19373010k1.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C2046507tE c2046507tE = this.LIZJ;
        return iHashCode + (c2046507tE == null ? 0 : c2046507tE.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserAvatarConfig(dimension=");
        sb.append(this.LIZ);
        sb.append(", bottomRightConfigs=");
        sb.append(this.LIZIZ);
        sb.append(", liveConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19373010k1(C19373710k8 c19373710k8, List bottomRightConfigs, int i) {
        AbstractC19373610k7 dimension = c19373710k8;
        dimension = (i & 1) != 0 ? C19373810k9.LIZ : dimension;
        bottomRightConfigs = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : bottomRightConfigs;
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        Intrinsics.checkNotNullParameter(bottomRightConfigs, "bottomRightConfigs");
        this.LIZ = dimension;
        this.LIZIZ = bottomRightConfigs;
        this.LIZJ = null;
    }
}
