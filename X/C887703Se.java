package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.ABParcelWrapperService;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C887703Se {
    public static final /* synthetic */ C887703Se LIZ = new C887703Se();
    public static final Object LIZIZ = new Object();
    public static IABParcelWrapperService LIZJ;

    @JvmStatic
    public static IABParcelWrapperService LIZ() {
        IABParcelWrapperService iABParcelWrapperServiceLIZLLL;
        if (LIZJ == null) {
            synchronized (LIZIZ) {
                if (LIZJ == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IABParcelWrapperService.class, false);
                    if (serviceFromMap != null) {
                        iABParcelWrapperServiceLIZLLL = (IABParcelWrapperService) serviceFromMap;
                    } else {
                        iABParcelWrapperServiceLIZLLL = ABParcelWrapperService.LIZLLL();
                    }
                    Intrinsics.checkNotNullExpressionValue(iABParcelWrapperServiceLIZLLL, "getService(...)");
                    LIZJ = iABParcelWrapperServiceLIZLLL;
                }
            }
        }
        IABParcelWrapperService iABParcelWrapperService = LIZJ;
        if (iABParcelWrapperService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }
        return iABParcelWrapperService;
    }
}
