package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.IHomeTabLottieService;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.lottie.HomeTabLottieServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0egv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102660egv implements IHomeTabLottieService {
    public static final C1102660egv LIZIZ = new C1102660egv();
    public final /* synthetic */ IHomeTabLottieService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.lottie.IHomeTabLottieService
    public final C2307681FEl LIZ(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        return this.LIZ.LIZ(bizId);
    }

    public C1102660egv() {
        IHomeTabLottieService iHomeTabLottieServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeTabLottieService.class, false);
        if (serviceFromMap != null) {
            iHomeTabLottieServiceLIZIZ = (IHomeTabLottieService) serviceFromMap;
        } else {
            iHomeTabLottieServiceLIZIZ = HomeTabLottieServiceImpl.LIZIZ();
        }
        this.LIZ = iHomeTabLottieServiceLIZIZ;
    }
}
