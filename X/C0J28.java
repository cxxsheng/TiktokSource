package X;

import Y.ARunnableS150S0200000_11;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import org.json.JSONException;

/* renamed from: X.0J28, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J28 implements C0JFL {
    public final /* synthetic */ IBatManManger LIZ;
    public final /* synthetic */ C0J27 LIZIZ;

    @Override // X.C0JFL
    public final void onPlaySuccess() {
        BdpLogger.d("MiniGameCloudAbility", "Play succeeded");
        if (!this.LIZIZ.k.booleanValue()) {
            this.LIZIZ.h.run();
            this.LIZIZ.removeLoadingLayout();
        }
    }

    @Override // X.C0JFL
    public final void onFirstFrame() throws JSONException {
        BdpLogger.d("MiniGameCloudAbility", "First frame received");
        ((MiniGameLaunchViewService) this.LIZIZ.f.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(100);
        if (this.LIZIZ.k.booleanValue()) {
            this.LIZIZ.h.run();
            this.LIZIZ.removeLoadingLayout();
        }
        this.LIZIZ.i.run();
        C0J27 c0j27 = this.LIZIZ;
        CloudMiniGameUIService cloudMiniGameUIService = (CloudMiniGameUIService) c0j27.getAppContext().getService(CloudMiniGameUIService.class);
        cloudMiniGameUIService.showTitleBarAnimation();
        cloudMiniGameUIService.showNetworkLatencyView(c0j27.mRootLayout);
        this.LIZIZ.firstFramePaint();
    }

    @Override // X.C0JFL
    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Initialization failed: ");
        sb.append(str);
        BdpLogger.d("MiniGameCloudAbility", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ARunnableS150S0200000_11(this, this.LIZ, 10));
    }

    @Override // X.C0JFL
    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Play failed: ");
        sb.append(str);
        BdpLogger.d("MiniGameCloudAbility", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ARunnableS150S0200000_11(this, this.LIZ, 11));
    }

    public C0J28(C0J27 c0j27, IBatManManger iBatManManger) {
        this.LIZIZ = c0j27;
        this.LIZ = iBatManManger;
    }
}
