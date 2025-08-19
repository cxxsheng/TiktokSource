package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.ILiveActiveInfoService;
import com.ss.android.ugc.aweme.service.LiveActiveInfoService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.03eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C934403eF {
    public static final /* synthetic */ C934403eF LIZ = new C934403eF();
    public static ILiveActiveInfoService LIZIZ;

    @JvmStatic
    public static ILiveActiveInfoService LIZ() {
        ILiveActiveInfoService iLiveActiveInfoServiceLJFF;
        if (LIZIZ == null) {
            synchronized (Reflection.getOrCreateKotlinClass(ILiveActiveInfoService.class)) {
                if (LIZIZ == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveActiveInfoService.class, false);
                    if (serviceFromMap != null) {
                        iLiveActiveInfoServiceLJFF = (ILiveActiveInfoService) serviceFromMap;
                    } else {
                        iLiveActiveInfoServiceLJFF = LiveActiveInfoService.LJFF();
                    }
                    Intrinsics.checkNotNullExpressionValue(iLiveActiveInfoServiceLJFF, "getService(...)");
                    LIZIZ = iLiveActiveInfoServiceLJFF;
                }
            }
        }
        ILiveActiveInfoService iLiveActiveInfoService = LIZIZ;
        if (iLiveActiveInfoService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }
        return iLiveActiveInfoService;
    }
}
