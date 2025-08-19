package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.container.api.service.INearbyC2LiveService;
import com.bytedance.locallife.aweme.groupon.container.api.service.NearbyC2LiveServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C847603Ct implements INearbyC2LiveService {
    public static final C847603Ct LIZIZ = new C847603Ct();
    public final /* synthetic */ INearbyC2LiveService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.container.api.service.INearbyC2LiveService
    public final InterfaceC985000bd9 LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZ(lifecycleOwner);
    }

    public C847603Ct() {
        INearbyC2LiveService iNearbyC2LiveServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2LiveService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2LiveServiceLIZIZ = (INearbyC2LiveService) serviceFromMap;
        } else {
            iNearbyC2LiveServiceLIZIZ = NearbyC2LiveServiceImpl.LIZIZ();
        }
        this.LIZ = iNearbyC2LiveServiceLIZIZ;
    }
}
