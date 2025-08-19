package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartTriggerService;
import com.ss.android.ugc.aweme.ml.infra.trigger.SmartTriggerServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199852131j {
    public static final ISmartTriggerService LIZ;

    static {
        ISmartTriggerService iSmartTriggerServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartTriggerService.class, false);
        if (serviceFromMap != null) {
            iSmartTriggerServiceLIZ = (ISmartTriggerService) serviceFromMap;
        } else {
            iSmartTriggerServiceLIZ = SmartTriggerServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartTriggerServiceLIZ, "getService(...)");
        LIZ = iSmartTriggerServiceLIZ;
    }
}
