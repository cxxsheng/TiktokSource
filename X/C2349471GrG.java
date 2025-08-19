package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.ss.android.videoshop.context.VideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349471GrG implements C07VH, InterfaceC1740106ku {
    public final C463701kW a = new C463701kW();
    public boolean b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1740106ku
    public final void LIZJ(C1728606j3 screenOrientationEventListener) {
        Intrinsics.checkNotNullParameter(screenOrientationEventListener, "screenOrientationEventListener");
        this.a.a = screenOrientationEventListener;
    }

    @Override // X.InterfaceC1740106ku
    public final void LIZIZ(Context context) {
        VideoContext videoContext = VideoContext.getVideoContext(context);
        if (videoContext != null) {
            videoContext.setScreenOrientationChangeListener(null);
            videoContext.stopTrackOrientation();
        }
        this.b = false;
    }

    @Override // X.InterfaceC1740106ku
    public final void LIZ(Context context) {
        if (context != null && !this.b) {
            VideoContext videoContext = VideoContext.getVideoContext(context);
            if (videoContext != null) {
                videoContext.setScreenOrientation(OrientationUtils.LIZ());
                videoContext.setEnablePortraitFullScreen(true);
                videoContext.setScreenOrientationChangeListener((InterfaceC2362081HRr) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C2349471GrG.class.getClassLoader(), new Class[]{InterfaceC2362081HRr.class}, this.a));
                videoContext.startTrackOrientation();
            }
            this.b = true;
        }
    }
}
