package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;

/* renamed from: X.0ZNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902860ZNh {
    public static final boolean LIZ() {
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_use_new_toolbar_icon", Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
