package X;

import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335420kkL implements InterfaceC1340790kt0 {
    public final FlashMobInfoStruct LIZ;
    public FlashMobCollectStatus LIZIZ;
    public TrendCollectInfoStruct LIZJ;
    public TrendsInfo LIZLLL;
    public final String LJ;
    public final HashMap<String, String> LJFF;
    public final TrendsDetailActivityPageData LJI;

    @Override // X.InterfaceC1340790kt0
    public final long LIZIZ() {
        return 0L;
    }

    @Override // X.InterfaceC1340790kt0
    public final boolean LIZ() {
        if (this.LIZIZ == FlashMobCollectStatus.COLLECTED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1340790kt0
    public final String id() {
        String str;
        FlashMobInfoStruct flashMobInfoStruct = this.LIZ;
        if (flashMobInfoStruct == null || (str = flashMobInfoStruct.id) == null) {
            return "";
        }
        return str;
    }

    public final void LIZJ(FlashMobCollectStatus flashMobCollectStatus) {
        Intrinsics.checkNotNullParameter(flashMobCollectStatus, "<set-?>");
        this.LIZIZ = flashMobCollectStatus;
    }

    public C1335420kkL(FlashMobInfoStruct flashMobInfoStruct, FlashMobCollectStatus collect, TrendCollectInfoStruct trendCollectInfoStruct, TrendsInfo trendsInfo, String str, HashMap<String, String> mobParams, TrendsDetailActivityPageData trendsDetailActivityPageData) {
        Intrinsics.checkNotNullParameter(collect, "collect");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = flashMobInfoStruct;
        this.LIZIZ = collect;
        this.LIZJ = trendCollectInfoStruct;
        this.LIZLLL = trendsInfo;
        this.LJ = str;
        this.LJFF = mobParams;
        this.LJI = trendsDetailActivityPageData;
    }
}
