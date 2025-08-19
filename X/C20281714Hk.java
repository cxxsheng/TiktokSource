package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.homepage.operation.business.gray.IGrayService;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray.GrayServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20281714Hk implements IGrayService {
    public static final C20281714Hk LIZIZ = new C20281714Hk();
    public final /* synthetic */ IGrayService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.gray.IGrayService
    public final InterfaceC21678519m0 LIZIZ(ConfigMode configMode) {
        Intrinsics.checkNotNullParameter(configMode, "configMode");
        return this.LIZ.LIZIZ(configMode);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.gray.IGrayService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    public C20281714Hk() {
        IGrayService iGrayServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGrayService.class, false);
        if (serviceFromMap != null) {
            iGrayServiceLIZ = (IGrayService) serviceFromMap;
        } else {
            iGrayServiceLIZ = GrayServiceImpl.LIZ();
        }
        this.LIZ = iGrayServiceLIZ;
    }
}
