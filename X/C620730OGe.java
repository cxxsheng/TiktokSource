package X;

import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ProductIndex;
import com.bytedance.android.ec.model.playback.ReplayCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620730OGe {
    public final ExplainPlaybackRequest LIZ;
    public final int LIZIZ;
    public final List<ProductIndex> LIZJ;
    public final List<String> LIZLLL;
    public final List<ReplayCard> LJ;
    public final long LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C620730OGe)) {
            return false;
        }
        C620730OGe c620730OGe = (C620730OGe) obj;
        return Intrinsics.areEqual(this.LIZ, c620730OGe.LIZ) && this.LIZIZ == c620730OGe.LIZIZ && Intrinsics.areEqual(this.LIZJ, c620730OGe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c620730OGe.LIZLLL) && Intrinsics.areEqual(this.LJ, c620730OGe.LJ) && this.LJFF == c620730OGe.LJFF && Intrinsics.areEqual(this.LJI, c620730OGe.LJI) && Intrinsics.areEqual(this.LJII, c620730OGe.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c620730OGe.LJIIIIZZ);
    }

    public final int hashCode() {
        ExplainPlaybackRequest explainPlaybackRequest = this.LIZ;
        int iHashCode = (((explainPlaybackRequest == null ? 0 : explainPlaybackRequest.hashCode()) * 31) + this.LIZIZ) * 31;
        List<ProductIndex> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ReplayCard> list3 = this.LJ;
        int iHashCode4 = list3 == null ? 0 : list3.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LJI;
        int iHashCode5 = (i + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECReplayScrollProductCardRequestParams(explainPlaybackRequest=");
        sb.append(this.LIZ);
        sb.append(", pageSize=");
        sb.append(this.LIZIZ);
        sb.append(", promotionIdsWithIndex=");
        sb.append(this.LIZJ);
        sb.append(", promotionIDs=");
        sb.append(this.LIZLLL);
        sb.append(", firstReplayCards=");
        sb.append(this.LJ);
        sb.append(", serverTime=");
        sb.append(this.LJFF);
        sb.append(", replayType=");
        sb.append(this.LJI);
        sb.append(", isFromLive=");
        sb.append(this.LJII);
        sb.append(", targetEntranceInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C620730OGe(ExplainPlaybackRequest explainPlaybackRequest, int i, List<ProductIndex> list, List<String> list2, List<ReplayCard> list3, long j, String str, Boolean bool, String str2) {
        this.LIZ = explainPlaybackRequest;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = j;
        this.LJI = str;
        this.LJII = bool;
        this.LJIIIIZZ = str2;
    }
}
