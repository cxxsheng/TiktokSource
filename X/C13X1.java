package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import java.lang.ref.WeakReference;

/* renamed from: X.13X1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13X1 extends C20049813Qf implements IVideoSurfaceListener {
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener
    public final void LIZIZ() {
    }

    public C13X1(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener
    public final void LIZJ(SurfaceWrapper surfaceWrapper) {
        C13XJ player = this.b.getPlayer();
        if (player != null && surfaceWrapper == player.getSurface()) {
            player.setSurface(null);
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIIZILJ(Surface surface) {
        PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
        if (playerConfigLJJJJL != null && playerConfigLJJJJL.isEnableSurfaceLifeCycleNotification() && (surface instanceof SurfaceWrapper)) {
            ((SurfaceWrapper) surface).setSurfaceLifeCycleListener(new WeakReference<>(this));
        }
    }
}
