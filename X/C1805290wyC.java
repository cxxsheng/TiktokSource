package X;

import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback;
import com.minigame.merge.miniapp.ad.AdApiServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0wyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1805290wyC implements PangolinEnabledCallback {
    public final /* synthetic */ C1805230wy6 LIZ;
    public final /* synthetic */ GameAdModel LIZIZ;
    public final /* synthetic */ AdCallback LIZJ;
    public final /* synthetic */ AdApiServiceImpl LIZLLL;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback
    public final void onResult(boolean z) {
        if (z) {
            C1805230wy6 c1805230wy6 = this.LIZ;
            GameAdModel gameAdModel = this.LIZIZ;
            c1805230wy6.getClass();
            gameAdModel.onAdStateChanged("loaded", new JSONObject());
            this.LIZJ.onSuccess();
            return;
        }
        final InterfaceC1805310wyE gameAdManager = this.LIZLLL.getGameAdManager();
        if (gameAdManager != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wyD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1805310wyE interfaceC1805310wyE = gameAdManager;
                    C1805290wyC c1805290wyC = this.b;
                    interfaceC1805310wyE.createVideoAd(c1805290wyC.LIZIZ, c1805290wyC.LIZJ);
                }
            });
        } else {
            this.LIZJ.onContextException();
        }
    }

    public C1805290wyC(AdApiServiceImpl adApiServiceImpl, C1805230wy6 c1805230wy6, GameAdModel gameAdModel, AdCallback adCallback) {
        this.LIZLLL = adApiServiceImpl;
        this.LIZ = c1805230wy6;
        this.LIZIZ = gameAdModel;
        this.LIZJ = adCallback;
    }
}
