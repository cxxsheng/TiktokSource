package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.host.api.player.IHostAudioMuteService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0Coq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329330Coq {
    public static boolean LIZ() {
        IHostAudioMuteService iHostAudioMuteService = C329320Cop.LJIILL;
        if (iHostAudioMuteService != null && iHostAudioMuteService.isGlobalMute()) {
            return true;
        }
        return false;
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
