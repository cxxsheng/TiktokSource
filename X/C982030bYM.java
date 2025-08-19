package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.search_api.INearbyC2SearchService;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.search_impl.NearbyC2SearchService;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982030bYM implements INearbyC2SearchService {
    public static final C982030bYM LIZIZ = new C982030bYM();
    public final /* synthetic */ INearbyC2SearchService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.search_api.INearbyC2SearchService
    public final InterfaceC987320bgt LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZ(lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.search_api.INearbyC2SearchService
    public final void LIZIZ(ViewGroup rootView, C1007020cCf guideManager, C981140bWv c2Context, C982080bYR fullPageClickRecognition) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(guideManager, "guideManager");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(fullPageClickRecognition, "fullPageClickRecognition");
        this.LIZ.LIZIZ(rootView, guideManager, c2Context, fullPageClickRecognition);
    }

    public C982030bYM() {
        INearbyC2SearchService iNearbyC2SearchServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2SearchService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2SearchServiceLIZJ = (INearbyC2SearchService) serviceFromMap;
        } else {
            iNearbyC2SearchServiceLIZJ = NearbyC2SearchService.LIZJ();
        }
        this.LIZ = iNearbyC2SearchServiceLIZJ;
    }
}
