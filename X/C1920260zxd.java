package X;

import com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920260zxd {
    public final PopCardResponse LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920260zxd) {
            return CheckNpe.checkEqual(((C1920260zxd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopCardCacheManager$CacheEntry:%s,%s", LIZ());
    }

    public C1920260zxd(PopCardResponse data, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = j;
    }
}
