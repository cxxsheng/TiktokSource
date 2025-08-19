package X;

import Y.AConsumerS187S0000000_30;
import Y.AConsumerS5S2300000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.performance.LivePerformanceDefenceManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0n2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1423770n2q implements IFetchEffectListener {
    public final C1423780n2r LIZ = new InterfaceC1434110nJW() { // from class: X.0n2r
        @Override // X.InterfaceC1435540nLp
        public final void LLJJI(Sticker sticker) {
            LivePerformanceDefenceManager.LIZJ = true;
        }

        @Override // X.InterfaceC1434110nJW
        public final void onProgress(int i, long j) {
            LivePerformanceDefenceManager.LIZJ = true;
        }

        @Override // X.InterfaceC1435540nLp
        public final void LJZI(Sticker sticker, String str) {
            LivePerformanceDefenceManager.LIZJ = false;
            if (sticker != null) {
                sticker.setDownloading(false);
                sticker.setDownloaded(true);
                C1423770n2q c1423770n2q = this.a;
                c1423770n2q.LIZ(sticker, c1423770n2q.LIZIZ);
            }
        }

        @Override // X.InterfaceC1435540nLp
        public final void LJJLIIIJILLIZJL(String str, Sticker sticker, ExceptionResult exceptionResult) {
            LivePerformanceDefenceManager.LIZJ = false;
        }
    };
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ LiveEffectContextFactoryDelegate$Type LIZJ;
    public final /* synthetic */ String LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        LivePerformanceDefenceManager.LIZJ = true;
        ALogger.e("LivePerformanceDefence", "effect start download");
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        Effect effect2 = effect;
        LivePerformanceDefenceManager.LIZJ = false;
        ALogger.e("LivePerformanceDefence", "effect download success");
        LivePerformanceDefenceManager.LIZIZ.LIZ.add(C1434660nKP.LIZJ(effect2).subscribe(new AConsumerS5S2300000_30(this, effect2, this.LIZJ, this.LIZIZ, this.LIZLLL, 1), new AConsumerS187S0000000_30(3)));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult exceptionResult) {
        LivePerformanceDefenceManager.LIZJ = false;
        ALogger.e("LivePerformanceDefence", "effect download failed");
    }

    public final void LIZ(Sticker sticker, String str) {
        LiveEffectContext.LJIIIZ(this.LIZJ).LIZ().removeCurrentPanelSticker(str, "LivePerformanceDefence_addGiftOrEffectToWindow_addSticker");
        LiveEffectContext.LJIIIZ(this.LIZJ).LIZ().addCurrentSticker(str, sticker, "LivePerformanceDefence_addGiftOrEffectToWindow_addSticker");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0n2r] */
    public C1423770n2q(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, String str, String str2) {
        this.LIZIZ = str;
        this.LIZJ = liveEffectContextFactoryDelegate$Type;
        this.LIZLLL = str2;
    }
}
