package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.impl.playtime.SmartPlaytimePredictServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.136J, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C136J {
    public static final ISmartPlaytimePredictService LIZ;

    static {
        ISmartPlaytimePredictService iSmartPlaytimePredictServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartPlaytimePredictService.class, false);
        if (serviceFromMap != null) {
            iSmartPlaytimePredictServiceLIZ = (ISmartPlaytimePredictService) serviceFromMap;
        } else {
            iSmartPlaytimePredictServiceLIZ = SmartPlaytimePredictServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartPlaytimePredictServiceLIZ, "getService(...)");
        LIZ = iSmartPlaytimePredictServiceLIZ;
    }
}
