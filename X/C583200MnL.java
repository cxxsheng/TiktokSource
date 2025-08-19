package X;

import com.bytedance.android.shopping.api.mall.IECMallHomepageService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583200MnL {
    public static ECMallHomepageService LIZ(IECNativeHomeContainer iECNativeHomeContainer) {
        ECMallHomepageService eCMallHomepageService;
        IECMallHomepageService iECMallHomepageServiceLJFF = ECMallHomepageService.LJFF();
        if (!(iECMallHomepageServiceLJFF instanceof ECMallHomepageService) || (eCMallHomepageService = (ECMallHomepageService) iECMallHomepageServiceLJFF) == null || (iECNativeHomeContainer != null && !Intrinsics.areEqual(eCMallHomepageService.LIZ, iECNativeHomeContainer))) {
            return null;
        }
        return eCMallHomepageService;
    }

    public static void LIZIZ(IECNativeHomeContainer homepage, boolean z, boolean z2) {
        CopyOnWriteArraySet<InterfaceC583220MnN> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        ECMallHomepageService eCMallHomepageServiceLIZ = LIZ(homepage);
        if (eCMallHomepageServiceLIZ != null && (copyOnWriteArraySet = eCMallHomepageServiceLIZ.LJI) != null) {
            Iterator<InterfaceC583220MnN> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(z, z2);
            }
        }
    }

    public static void LIZJ(ECMallFragment homepage, boolean z, Map extraInfo) {
        CopyOnWriteArraySet<InterfaceC583230MnO> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        ECMallHomepageService eCMallHomepageServiceLIZ = LIZ(homepage);
        if (eCMallHomepageServiceLIZ != null && (copyOnWriteArraySet = eCMallHomepageServiceLIZ.LIZLLL) != null) {
            Iterator<InterfaceC583230MnO> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(extraInfo, z);
            }
        }
    }
}
