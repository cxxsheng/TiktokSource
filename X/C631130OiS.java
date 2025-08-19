package X;

import android.view.SurfaceView;
import com.bytedance.android.livesdk.config.LIVE_AUDIO_RESOLUTION_OPT;

/* renamed from: X.0OiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631130OiS {
    public static void LIZ(SurfaceView surfaceView, InterfaceC639450Ovs interfaceC639450Ovs) {
        int i;
        if (interfaceC639450Ovs != null && surfaceView != null) {
            if (!C631140OiT.LIZ.getValue().mEnable) {
                surfaceView.setVisibility(0);
            } else {
                surfaceView.setVisibility(8);
            }
            LIVE_AUDIO_RESOLUTION_OPT live_audio_resolution_opt = LIVE_AUDIO_RESOLUTION_OPT.INSTANCE;
            if (live_audio_resolution_opt.getValue().mEnable) {
                int i2 = 16;
                if (live_audio_resolution_opt.getValue().mOptWidth > 0) {
                    i = live_audio_resolution_opt.getValue().mOptWidth;
                } else {
                    i = 16;
                }
                if (live_audio_resolution_opt.getValue().mOptHeight > 0) {
                    i2 = live_audio_resolution_opt.getValue().mOptHeight;
                }
                interfaceC639450Ovs.LLFF(i, i2);
            }
        }
    }
}
