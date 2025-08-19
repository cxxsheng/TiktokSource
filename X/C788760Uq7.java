package X;

import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788760Uq7 {
    public final int LIZ;
    public final FeedRootModuleConfig LIZIZ;
    public final VideoItemParams LIZJ;
    public final BaseFeedPageParams LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C788760Uq7) {
            return CheckNpe.checkEqual(((C788760Uq7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedRootModuleContext:%s,%s,%s,%s,%s", LIZ());
    }

    public C788760Uq7(int i, FeedRootModuleConfig feedRootModuleConfig, VideoItemParams videoItemParams, BaseFeedPageParams baseFeedPageParam, int i2) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(baseFeedPageParam, "baseFeedPageParam");
        this.LIZ = i;
        this.LIZIZ = feedRootModuleConfig;
        this.LIZJ = videoItemParams;
        this.LIZLLL = baseFeedPageParam;
        this.LJ = i2;
    }
}
