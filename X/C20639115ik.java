package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.FamiliarPageFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20639115ik implements IFamiliarPageFlavorService {
    public static final C20639115ik LIZIZ = new C20639115ik();
    public final /* synthetic */ IFamiliarPageFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final List<C1365220lWP> buildFamiliarPageTab(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.buildFamiliarPageTab(context);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final String getFamiliarHomeTabTitle(String defaultTitle) {
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
        return this.LIZ.getFamiliarHomeTabTitle(defaultTitle);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final Integer getIndicatorVisibilityOnSwipeRefreshOverScroll() {
        return this.LIZ.getIndicatorVisibilityOnSwipeRefreshOverScroll();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final Integer getTabTitleLayoutVisibilityOnSwipeRefreshStartManually() {
        return this.LIZ.getTabTitleLayoutVisibilityOnSwipeRefreshStartManually();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final boolean shouldForceSwitchToFriendsFeed() {
        return this.LIZ.shouldForceSwitchToFriendsFeed();
    }

    public C20639115ik() {
        IFamiliarPageFlavorService iFamiliarPageFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarPageFlavorService.class, false);
        if (serviceFromMap != null) {
            iFamiliarPageFlavorServiceLIZ = (IFamiliarPageFlavorService) serviceFromMap;
        } else {
            iFamiliarPageFlavorServiceLIZ = FamiliarPageFlavorServiceImpl.LIZ();
        }
        this.LIZ = iFamiliarPageFlavorServiceLIZ;
    }
}
