package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadService;
import com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566450M3k implements IHPFreqVisitedUnreadService {
    public static final C566450M3k LIZIZ = new C566450M3k();
    public final /* synthetic */ IHPFreqVisitedUnreadService LIZ;

    @Override // com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService
    public final void LIZ(String uid, List<String> expectedList, List<? extends Aweme> actualList) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(expectedList, "expectedList");
        Intrinsics.checkNotNullParameter(actualList, "actualList");
        this.LIZ.LIZ(uid, expectedList, actualList);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService
    public final void LIZIZ(String itemIdList) {
        Intrinsics.checkNotNullParameter(itemIdList, "itemIdList");
        this.LIZ.LIZIZ(itemIdList);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService
    public final IUnwatchStateMachine<String> LIZJ() {
        return this.LIZ.LIZJ();
    }

    public C566450M3k() {
        IHPFreqVisitedUnreadService iHPFreqVisitedUnreadServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHPFreqVisitedUnreadService.class, false);
        if (serviceFromMap != null) {
            iHPFreqVisitedUnreadServiceLIZLLL = (IHPFreqVisitedUnreadService) serviceFromMap;
        } else {
            iHPFreqVisitedUnreadServiceLIZLLL = HPFreqVisitedUnreadService.LIZLLL();
        }
        this.LIZ = iHPFreqVisitedUnreadServiceLIZLLL;
    }
}
