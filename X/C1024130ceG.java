package X;

import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarDownloaderCache;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedCacheBaseManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedSerializer;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ceG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024130ceG extends FamiliarFeedCacheBaseManager {
    public static final C1024130ceG h = new C1024130ceG();
    public static List<String> i = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.InterfaceC1024260ceT
    public final String LIZJ() {
        return "familiar_preload_video_cache";
    }

    @Override // X.InterfaceC1024260ceT
    public final String LIZLLL() {
        return "familiar_last_preload_data_cached_time_millis";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "FamiliarFeedCacheManager";
    }

    @Override // X.InterfaceC1024260ceT
    public final InterfaceC1024300ceX LJII() {
        FamiliarDownloaderCache.LJFF.getClass();
        return FamiliarDownloaderCache.LJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJ() {
        C1024140ceH c1024140ceH = C1024150ceI.LIZ;
        int iLIZJ = C1024150ceI.LIZ.LIZJ();
        if (iLIZJ <= 0) {
            return 1;
        }
        return iLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final int LJIJI() {
        C1024140ceH c1024140ceH = C1024150ceI.LIZ;
        int iLIZ = C1024150ceI.LIZ.LIZ();
        if (iLIZ <= 0) {
            return 1;
        }
        return iLIZ;
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedSerializer LJIIIIZZ() {
        if (FamiliarFeedStashBaseManager.LJIL()) {
            return FamiliarFeedSerializer.LJI.getValue();
        }
        return FamiliarFeedSerializer.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJJIJIIJIL(FamiliarFeedList familiarFeedList, int i2, int i3) {
        int iIntValue;
        Integer size;
        if (i2 != 1) {
            if (FamiliarFeedStashBaseManager.LJIL()) {
                LJJIIZ("日常瀑布流不缓存非刷新数据");
                return;
            }
            FamiliarFeedList familiarFeedList2 = this.a;
            if (familiarFeedList2 != null && (size = familiarFeedList2.size()) != null) {
                iIntValue = size.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue >= LJIJ()) {
                LJJIIZ("非刷新场景 & 缓存数量超过限制，不缓存");
                return;
            }
        }
        super.LJJIJIIJIL(familiarFeedList, i2, i3);
    }
}
