package com.bytedance.android.live.effect.sticker.insert;

import X.C1427430n8k;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1436050nMe;
import X.C1621630sBy;
import X.InterfaceC1427370n8e;
import X.InterfaceC1432230nGU;
import X.InterfaceC1432320nGd;
import X.InterfaceC1436340nN7;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class GalileoRecommendStrategy implements PermeateStickerStrategy {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(277));

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final boolean LIZ() {
        return true;
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final void LIZJ() {
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final InsertEffectType LJI() {
        return InsertEffectType.Recommend;
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final String LIZLLL() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195cc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final void LIZIZ() {
        if (!LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
            InterfaceC1432320nGd.LJJIIZI.LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final long LJ() {
        Long value = LiveEffectSettings.LIVE_STICKER_GALILEO_RECOMMEND_DURATION.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.longValue();
    }

    @Override // com.bytedance.android.live.effect.sticker.insert.PermeateStickerStrategy
    public final void LJFF(final C1427430n8k listener) {
        Long lLIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        SettingKey<Boolean> settingKey = LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE;
        if (!settingKey.getValue().booleanValue() && ((lLIZ = InterfaceC1432320nGd.LJJIIZI.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT)) == null || lLIZ.longValue() != 0)) {
            Intrinsics.checkNotNull(lLIZ);
            Date date = new Date(lLIZ.longValue());
            Date date2 = new Date(System.currentTimeMillis());
            if (date.getYear() == date2.getYear() && date.getMonth() == date2.getMonth() && date.getDay() == date2.getDay()) {
                C1436050nMe.LJIILIIL(1004, "");
                listener.onFail();
                return;
            }
        }
        if (settingKey.getValue().booleanValue()) {
            ((InterfaceC1432230nGU) this.LIZ.getValue()).LJIJ(C1431860nFt.LIZJ, new InterfaceC1427370n8e() { // from class: X.0n8a
                @Override // X.InterfaceC1427370n8e
                public final void LIZ(PanelInfoModel panelInfo) {
                    JSONObject jsonObject;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    String extra;
                    Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                    EffectPanelModel effect_panel = panelInfo.getEffect_panel();
                    if (effect_panel != null && (extra = effect_panel.getExtra()) != null) {
                        jsonObject = JsonUtilsKt.toJsonObject(extra);
                        if (jsonObject != null) {
                            try {
                                long j = JSONObjectProtectorUtils.getLong(jsonObject, "guide_recommend_id");
                                if (j != 0) {
                                    C1436050nMe.LJIILJJIL(j);
                                    listener.onSuccess(j);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ins32.GalileoRecommendStrategy$prepareInsertStickerInfo$1", "ou", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        ((InterfaceC1432230nGU) this.LIZ.getValue()).LJIIZILJ(C1431860nFt.LIZJ, this);
                    }
                    jsonObject = null;
                    if (jsonObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    C1436050nMe.LJIILIIL(1000, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    listener.onFail();
                    ((InterfaceC1432230nGU) this.LIZ.getValue()).LJIIZILJ(C1431860nFt.LIZJ, this);
                }
            });
        } else {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ().LJ(LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue().LIZLLL(), 0, new InterfaceC1436340nN7() { // from class: X.0n8b
                @Override // X.InterfaceC1436340nN7
                public final void LIZ() {
                    C1436050nMe.LJIILIIL(1001, "");
                    listener.onFail();
                }

                @Override // X.InterfaceC1436340nN7
                public final void LIZIZ(PanelInfoModel panelInfo, EffectDataFetchCacheType cacheType) {
                    JSONObject jsonObject;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    String extra;
                    Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                    Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                    EffectPanelModel effect_panel = panelInfo.getEffect_panel();
                    if (effect_panel != null && (extra = effect_panel.getExtra()) != null) {
                        jsonObject = JsonUtilsKt.toJsonObject(extra);
                        if (jsonObject != null) {
                            try {
                                long j = JSONObjectProtectorUtils.getLong(jsonObject, "guide_recommend_id");
                                if (j != 0) {
                                    C1436050nMe.LJIILJJIL(j);
                                    listener.onSuccess(j);
                                    return;
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ins32.GalileoRecommendStrategy$prepareInsertStickerInfo$2", "onFetchSuccess", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    C1436050nMe.LJIILIIL(1000, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    listener.onFail();
                }
            }, C1431860nFt.LIZJ, "", false, true, false);
        }
    }
}
