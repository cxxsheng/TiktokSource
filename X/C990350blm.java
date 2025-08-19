package X;

import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyDiamondPreloadConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990350blm {
    public final CacheScene LIZ;
    public final long LIZIZ;
    public final CacheStrategy LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C990350blm) {
            return CheckNpe.checkEqual(((C990350blm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiamondCacheGetParams:%s,%s,%s", LIZ());
    }

    public C990350blm(CacheScene cacheScene, CacheStrategy cacheStrategy) {
        this(cacheScene, ((Number) NearbyDiamondPreloadConfig.LIZJ.getValue()).longValue(), cacheStrategy);
    }

    public C990350blm(CacheScene scene, long j, CacheStrategy strategy) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = scene;
        this.LIZIZ = j;
        this.LIZJ = strategy;
    }
}
