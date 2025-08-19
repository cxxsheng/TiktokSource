package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService;
import com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl.TabVisibilityChangeServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8210032n implements ITabVisibilityChangeService {
    public static final C8210032n LIZIZ = new C8210032n();
    public final /* synthetic */ ITabVisibilityChangeService LIZ;

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService
    public final Map<String, List<C0XTY>> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService
    public final void LIZIZ(C0XTY listener, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(listener, tabId);
    }

    public C8210032n() {
        ITabVisibilityChangeService iTabVisibilityChangeServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITabVisibilityChangeService.class, false);
        if (serviceFromMap != null) {
            iTabVisibilityChangeServiceLIZJ = (ITabVisibilityChangeService) serviceFromMap;
        } else {
            iTabVisibilityChangeServiceLIZJ = TabVisibilityChangeServiceImpl.LIZJ();
        }
        this.LIZ = iTabVisibilityChangeServiceLIZJ;
    }
}
