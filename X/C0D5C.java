package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0D5C, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D5C {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
    }

    public static boolean LIZIZ() {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.isFloatWindowShowing()) {
            return true;
        }
        return false;
    }
}
