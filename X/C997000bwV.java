package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.container.api.INearbyMultiFeedService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.NearbyMultiFeedServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997000bwV implements INearbyMultiFeedService {
    public static final C997000bwV LIZIZ = new C997000bwV();
    public final /* synthetic */ INearbyMultiFeedService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyMultiFeedService
    public final InterfaceC975880bOR LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZ(lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyMultiFeedService
    public final void LIZIZ(InterfaceC973680bKt context, InterfaceC975880bOR impl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ.LIZIZ(context, impl);
    }

    public C997000bwV() {
        INearbyMultiFeedService iNearbyMultiFeedServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyMultiFeedService.class, false);
        if (serviceFromMap != null) {
            iNearbyMultiFeedServiceLIZJ = (INearbyMultiFeedService) serviceFromMap;
        } else {
            iNearbyMultiFeedServiceLIZJ = NearbyMultiFeedServiceImpl.LIZJ();
        }
        this.LIZ = iNearbyMultiFeedServiceLIZJ;
    }
}
