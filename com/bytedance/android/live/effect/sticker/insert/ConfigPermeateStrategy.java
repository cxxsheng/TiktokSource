package com.bytedance.android.live.effect.sticker.insert;

import X.C1427430n8k;
import X.C1431860nFt;
import X.C1621630sBy;
import X.InterfaceC1427370n8e;
import X.InterfaceC1432230nGU;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ConfigPermeateStrategy implements PermeateStickerStrategy {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(276));

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final boolean LIZ() {
        return true;
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final void LIZJ() {
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final InsertEffectType LJI() {
        return InsertEffectType.Config;
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final String LIZLLL() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195cc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final long LJ() {
        Long value = LiveEffectSettings.LIVE_STICKER_CONFIG_INSERT_DURATION.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.longValue();
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final void LJFF(final C1427430n8k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC1432230nGU) this.LIZ.getValue()).LJIJ(C1431860nFt.LIZJ, new InterfaceC1427370n8e() { // from class: X.0n8Z
            @Override // X.InterfaceC1427370n8e
            public final void LIZ(PanelInfoModel panelInfo) {
                String extra;
                long asLong;
                Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                EffectPanelModel effect_panel = panelInfo.getEffect_panel();
                if (effect_panel == null || (extra = effect_panel.getExtra()) == null) {
                    extra = "";
                }
                try {
                    asLong = JsonUtil.parseObject(extra).get("pm_recommend_id").getAsLong();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ef.st.ins32.ConfigPermeateStrategy$prepareInsertStickerInfo$1", "ou", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (asLong <= 0) {
                    listener.onFail();
                } else {
                    listener.onSuccess(asLong);
                }
                ((InterfaceC1432230nGU) this.LIZ.getValue()).LJIIZILJ(C1431860nFt.LIZJ, this);
            }
        });
    }
}
