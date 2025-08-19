package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;

/* renamed from: X.0NpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609840NpD {
    public static Object LIZ;

    public static void LIZ(C609500Nof c609500Nof) {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            Object obj = LIZ;
            if (obj != null) {
                liveWindowService.removeVideoFloatManagerListener(obj);
                LIZ = null;
            }
            if (c609500Nof != null) {
                LIZ = liveWindowService.addVideoFloatManagerListener(c609500Nof);
            }
        }
    }
}
