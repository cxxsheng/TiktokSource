package X;

import com.bytedance.locallife.aweme.groupon.container.api.service.INearbyC2PageService;
import com.bytedance.locallife.aweme.groupon.container.api.service.NearbyC2PageServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972550bJ4 implements INearbyC2PageService {
    public static final C972550bJ4 LIZIZ = new C972550bJ4();
    public final /* synthetic */ INearbyC2PageService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.container.api.service.INearbyC2PageService
    public final InterfaceC972900bJd LIZ(InterfaceC973680bKt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(context);
    }

    public C972550bJ4() {
        INearbyC2PageService iNearbyC2PageServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2PageService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2PageServiceLIZIZ = (INearbyC2PageService) serviceFromMap;
        } else {
            iNearbyC2PageServiceLIZIZ = NearbyC2PageServiceImpl.LIZIZ();
        }
        this.LIZ = iNearbyC2PageServiceLIZIZ;
    }
}
