package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0NpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609910NpK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
    }
}
