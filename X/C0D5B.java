package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;

/* renamed from: X.0D5B, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D5B {
    public static Object LIZ;

    public static void LIZ(C602630Nda c602630Nda) {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            Object obj = LIZ;
            if (obj != null) {
                liveWindowService.removeVideoFloatManagerListener(obj);
                LIZ = null;
            }
            if (c602630Nda != null) {
                LIZ = liveWindowService.addVideoFloatManagerListener(c602630Nda);
            }
        }
    }
}
