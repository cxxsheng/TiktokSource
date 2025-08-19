package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.INearbyC2HalfScreenService;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2HalfScreenServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C847503Cs implements INearbyC2HalfScreenService {
    public static final C847503Cs LIZIZ = new C847503Cs();
    public final /* synthetic */ INearbyC2HalfScreenService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.INearbyC2HalfScreenService
    public final InterfaceC987890bho LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LIZ(lifecycleOwner);
    }

    public C847503Cs() {
        INearbyC2HalfScreenService iNearbyC2HalfScreenServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2HalfScreenService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2HalfScreenServiceLIZIZ = (INearbyC2HalfScreenService) serviceFromMap;
        } else {
            iNearbyC2HalfScreenServiceLIZIZ = NearbyC2HalfScreenServiceImpl.LIZIZ();
        }
        this.LIZ = iNearbyC2HalfScreenServiceLIZIZ;
    }
}
