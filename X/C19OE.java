package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OE implements C19OP {
    public final AdDetailFeedRewardModel LIZ;
    public final Map<Long, DrawTaskData> LIZIZ;
    public final DrawTrackModel LIZJ;
    public final Map<String, C405901bC> LIZLLL;
    public final boolean LJ;
    public final Function0<List<Aweme>> LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<Boolean> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19OE)) {
            return false;
        }
        C19OE c19oe = (C19OE) obj;
        return Intrinsics.areEqual(this.LIZ, c19oe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19oe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19oe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19oe.LIZLLL) && this.LJ == c19oe.LJ && Intrinsics.areEqual(this.LJFF, c19oe.LJFF) && Intrinsics.areEqual(this.LJI, c19oe.LJI) && Intrinsics.areEqual(this.LJII, c19oe.LJII);
    }

    public final int hashCode() {
        AdDetailFeedRewardModel adDetailFeedRewardModel = this.LIZ;
        int iHashCode = (((adDetailFeedRewardModel == null ? 0 : adDetailFeedRewardModel.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        DrawTrackModel drawTrackModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (drawTrackModel == null ? 0 : drawTrackModel.hashCode())) * 31;
        Map<String, C405901bC> map = this.LIZLLL;
        return ((((((((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantInfoV3(feedParams=");
        sb.append(this.LIZ);
        sb.append(", taskCache=");
        sb.append(this.LIZIZ);
        sb.append(", trackModel=");
        sb.append(this.LIZJ);
        sb.append(", schemaMap=");
        sb.append(this.LIZLLL);
        sb.append(", isFallbackAd=");
        sb.append(this.LJ);
        sb.append(", awemeListProvider=");
        sb.append(this.LJFF);
        sb.append(", hasMoreCallback=");
        sb.append(this.LJI);
        sb.append(", currentIsFinalCallback=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C19OP
    public final boolean isValid() {
        DrawAdExtraModel extra;
        AdDetailFeedRewardModel adDetailFeedRewardModel = this.LIZ;
        if (adDetailFeedRewardModel == null || (extra = adDetailFeedRewardModel.getExtra()) == null || extra.getRoundSecond() <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19OE(AdDetailFeedRewardModel adDetailFeedRewardModel, Map<Long, DrawTaskData> taskCache, DrawTrackModel drawTrackModel, Map<String, C405901bC> map, boolean z, Function0<? extends List<Aweme>> awemeListProvider, Function0<Boolean> hasMoreCallback, Function0<Boolean> currentIsFinalCallback) {
        Intrinsics.checkNotNullParameter(taskCache, "taskCache");
        Intrinsics.checkNotNullParameter(awemeListProvider, "awemeListProvider");
        Intrinsics.checkNotNullParameter(hasMoreCallback, "hasMoreCallback");
        Intrinsics.checkNotNullParameter(currentIsFinalCallback, "currentIsFinalCallback");
        this.LIZ = adDetailFeedRewardModel;
        this.LIZIZ = taskCache;
        this.LIZJ = drawTrackModel;
        this.LIZLLL = map;
        this.LJ = z;
        this.LJFF = awemeListProvider;
        this.LJI = hasMoreCallback;
        this.LJII = currentIsFinalCallback;
    }
}
