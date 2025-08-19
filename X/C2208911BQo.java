package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.tab.ability.HomeTabInnerServiceImpl;
import com.ss.android.ugc.aweme.homepage.tab.ability.IHomeTabInnerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208911BQo implements IHomeTabInnerService {
    public static final C2208911BQo LIZIZ = new C2208911BQo();
    public final /* synthetic */ IHomeTabInnerService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.tab.ability.IHomeTabInnerService
    public final C2207911BMs LIZ(LifecycleOwner lifecycleOwner, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LIZ(lifecycleOwner, tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.ability.IHomeTabInnerService
    public final C2207911BMs LIZIZ(LifecycleOwner lifecycleOwner, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LIZIZ(lifecycleOwner, tabId);
    }

    public C2208911BQo() {
        IHomeTabInnerService iHomeTabInnerServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabInnerService.class, false);
        if (serviceFromMap != null) {
            iHomeTabInnerServiceLIZJ = (IHomeTabInnerService) serviceFromMap;
        } else {
            iHomeTabInnerServiceLIZJ = HomeTabInnerServiceImpl.LIZJ();
        }
        this.LIZ = iHomeTabInnerServiceLIZJ;
    }
}
