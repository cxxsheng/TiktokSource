package X;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRender;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZY0, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZY0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SurfaceControlRenderManager.NormalSurfaceSmoothSolution a;
    public final /* synthetic */ SurfaceControlRenderManager b;

    public C0ZY0(SurfaceControlRenderManager.NormalSurfaceSmoothSolution normalSurfaceSmoothSolution, SurfaceControlRenderManager surfaceControlRenderManager) {
        this.a = normalSurfaceSmoothSolution;
        this.b = surfaceControlRenderManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C905480ZXj playerContext;
        ITTLivePlayer iTTLivePlayer;
        SurfaceControlRender surfaceControlRender = this.a.LIZ;
        if (surfaceControlRender != null) {
            SurfaceControlRenderManager.NormalSurfaceSmoothSolution normalSurfaceSmoothSolution = this.a;
            SurfaceControlRenderManager surfaceControlRenderManager = this.b;
            surfaceControlRender.LIZJ();
            normalSurfaceSmoothSolution.LIZ = null;
            LivePlayerClient livePlayerClient = surfaceControlRenderManager.a.get();
            if (livePlayerClient != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                iTTLivePlayer.a0(0);
            }
            normalSurfaceSmoothSolution.LIZJ = null;
            normalSurfaceSmoothSolution.LJFF = false;
            surfaceControlRenderManager.LJIILIIL("doubleRender release");
        }
    }
}
