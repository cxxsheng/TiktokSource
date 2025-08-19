package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;

/* renamed from: X.0B14, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B14 implements C0B13 {
    @Override // X.C0B13
    public final boolean LIZ() {
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_anchor_surface_gather_transparent_region", Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
