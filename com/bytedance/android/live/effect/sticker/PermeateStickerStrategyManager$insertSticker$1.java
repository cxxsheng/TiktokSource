package com.bytedance.android.live.effect.sticker;

import X.C1427460n8n;
import X.C1436050nMe;
import X.C1637570sbg;
import X.C944660aa5;
import X.C945080aal;
import X.InterfaceC1432230nGU;
import X.InterfaceC1432320nGd;
import X.InterfaceC1438000nPn;
import Y.AConsumerS106S0100000_19;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager;
import com.bytedance.android.livesdkapi.depend.model.PermeateEffectType;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class PermeateStickerStrategyManager$insertSticker$1 implements InterfaceC1438000nPn {
    public final /* synthetic */ C1427460n8n LIZ;
    public final /* synthetic */ PermeateStickerStrategyManager LIZIZ;

    @Override // X.InterfaceC1438000nPn
    public final void LIZ(int i) throws JSONException {
        PermeateStickerStrategyManager.Companion.PermeateResult permeateResult;
        if (i == 0) {
            this.LIZ.LIZ.LIZIZ();
            Observable<Long> observableTimer = Observable.timer(this.LIZ.LIZ.LJ(), TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS914S0100000_30(this.LIZIZ, 805), 5)), this.LIZIZ.LIZIZ);
            C1427460n8n c1427460n8n = this.LIZ;
            PermeateEffectType permeateEffectType = c1427460n8n.LIZIZ;
            long j = c1427460n8n.LIZLLL;
            String page = this.LIZIZ.LIZLLL;
            Intrinsics.checkNotNullParameter(permeateEffectType, "permeateEffectType");
            Intrinsics.checkNotNullParameter(page, "page");
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_PERMEATE_STICKER, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LIZJ(page);
            c944660aa5LIZJ.LIZLLL(permeateEffectType.getTypeName());
            c944660aa5LIZJ.LJIIIIZZ(String.valueOf(j), "effect_id");
            c944660aa5LIZJ.LIZ().LIZ();
            PermeateStickerStrategyManager.LIZLLL(PermeateStickerStrategyManager.Companion.PermeateResult.Success, this.LIZIZ.LIZLLL, this.LIZ.LIZIZ, System.currentTimeMillis() - this.LIZIZ.LJFF);
            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
                String str = this.LIZIZ.LIZLLL;
                if (Intrinsics.areEqual(str, "live_take_page")) {
                    InterfaceC1432320nGd.LJJIIZI.LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, Long.valueOf(System.currentTimeMillis()));
                } else if (Intrinsics.areEqual(str, "live_take_detail")) {
                    InterfaceC1432320nGd.LJJIJ.LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, Long.valueOf(System.currentTimeMillis()));
                }
                ((InterfaceC1432230nGU) this.LIZIZ.LJII.getValue()).LJIIJ(this.LIZ.LIZLLL);
                return;
            }
            return;
        }
        this.LIZ.LIZ.LIZJ();
        C1436050nMe.LJIIJJI(i, this.LIZ.LIZIZ, this.LIZIZ.LIZLLL);
        if (i != 1003) {
            if (i != 1006) {
                permeateResult = PermeateStickerStrategyManager.Companion.PermeateResult.FetchStickerInfoFail;
            } else {
                permeateResult = PermeateStickerStrategyManager.Companion.PermeateResult.HasStartLive;
            }
        } else {
            permeateResult = PermeateStickerStrategyManager.Companion.PermeateResult.HasOpenStickerPanel;
        }
        PermeateStickerStrategyManager.LIZLLL(permeateResult, this.LIZIZ.LIZLLL, this.LIZ.LIZIZ, 0L);
    }

    public PermeateStickerStrategyManager$insertSticker$1(C1427460n8n c1427460n8n, PermeateStickerStrategyManager permeateStickerStrategyManager) {
        this.LIZ = c1427460n8n;
        this.LIZIZ = permeateStickerStrategyManager;
    }
}
