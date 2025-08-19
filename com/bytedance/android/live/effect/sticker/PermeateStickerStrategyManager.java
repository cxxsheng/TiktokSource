package com.bytedance.android.live.effect.sticker;

import X.C1427430n8k;
import X.C1427460n8n;
import X.C1427470n8o;
import X.C1431860nFt;
import X.C1432260nGX;
import X.C1434660nKP;
import X.C1435400nLb;
import X.InterfaceC1427510n8s;
import X.InterfaceC1432230nGU;
import X.InterfaceC1432320nGd;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.PermeateEffectType;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class PermeateStickerStrategyManager {
    public static final /* synthetic */ int LJIIJ = 0;
    public final List<PermeateEffectType> LIZ;
    public final CompositeDisposable LIZIZ;
    public final InterfaceC1427510n8s LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public long LJFF;
    public C1427460n8n LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class PermeateResult {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ PermeateResult[] $VALUES;
            public static final PermeateResult FetchStickerInfoFail;
            public static final PermeateResult HasOpenStickerPanel;
            public static final PermeateResult HasStartLive;
            public static final PermeateResult Success;

            public static EnumEntries<PermeateResult> getEntries() {
                return $ENTRIES;
            }

            public static PermeateResult[] values() {
                return (PermeateResult[]) $VALUES.clone();
            }

            static {
                PermeateResult permeateResult = new PermeateResult("Success", 0);
                Success = permeateResult;
                PermeateResult permeateResult2 = new PermeateResult("FetchStickerInfoFail", 1);
                FetchStickerInfoFail = permeateResult2;
                PermeateResult permeateResult3 = new PermeateResult("HasOpenStickerPanel", 2);
                HasOpenStickerPanel = permeateResult3;
                PermeateResult permeateResult4 = new PermeateResult("HasStartLive", 3);
                HasStartLive = permeateResult4;
                PermeateResult[] permeateResultArr = {permeateResult, permeateResult2, permeateResult3, permeateResult4};
                $VALUES = permeateResultArr;
                $ENTRIES = EnumEntriesKt.enumEntries(permeateResultArr);
            }

            public static PermeateResult valueOf(String str) {
                return (PermeateResult) Enum.valueOf(PermeateResult.class, str);
            }

            public PermeateResult(String str, int i) {
            }
        }
    }

    public final void LIZ() {
        int i = 0;
        for (final C1427460n8n c1427460n8n : (List) this.LJIIIZ.getValue()) {
            int i2 = C1427470n8o.LIZIZ[c1427460n8n.LIZJ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    i++;
                }
            } else if (i == 0) {
                this.LJI = c1427460n8n;
                if (LiveEffectSettings.LIVE_STICKER_ENABLE_PERMEATE_STICKER_DURATION_OPTIMIZE.getValue().booleanValue()) {
                    List<String> list = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffectList2(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(c1427460n8n.LIZLLL)), null, new IFetchEffectListByIdsListener() { // from class: X.0n8l
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult exceptionResult) throws JSONException {
                            c1427460n8n.LIZ.LIZJ();
                            C1436050nMe.LJIIJJI(1001, c1427460n8n.LIZIZ, this.LIZLLL);
                            PermeateStickerStrategyManager.LIZLLL(PermeateStickerStrategyManager.Companion.PermeateResult.FetchStickerInfoFail, this.LIZLLL, c1427460n8n.LIZIZ, 0L);
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) throws JSONException {
                            List<Effect> effect_list;
                            Effect effect;
                            EffectListResponse effectListResponse2 = effectListResponse;
                            if (effectListResponse2 != null && (effect_list = effectListResponse2.getEffect_list()) != null && (effect = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) effect_list)) != null) {
                                this.LIZIZ(c1427460n8n, new Effect(effect));
                                return;
                            }
                            c1427460n8n.LIZ.LIZJ();
                            C1436050nMe.LJIIJJI(1001, c1427460n8n.LIZIZ, this.LIZLLL);
                            PermeateStickerStrategyManager.LIZLLL(PermeateStickerStrategyManager.Companion.PermeateResult.FetchStickerInfoFail, this.LIZLLL, c1427460n8n.LIZIZ, 0L);
                        }
                    });
                    return;
                } else {
                    if (this.LJ) {
                        return;
                    }
                    this.LJ = true;
                    List<String> list2 = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffect(String.valueOf(c1427460n8n.LIZLLL), new IFetchEffectListener() { // from class: X.0n8m
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect) throws JSONException {
                            Effect effect2 = effect;
                            if (effect2 == null) {
                                C1436050nMe.LJIIJJI(1001, c1427460n8n.LIZIZ, this.LIZLLL);
                                PermeateStickerStrategyManager.LIZLLL(PermeateStickerStrategyManager.Companion.PermeateResult.FetchStickerInfoFail, this.LIZLLL, c1427460n8n.LIZIZ, 0L);
                                return;
                            }
                            this.LIZIZ(c1427460n8n, effect2);
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect, ExceptionResult e) throws JSONException {
                            Intrinsics.checkNotNullParameter(e, "e");
                            c1427460n8n.LIZ.LIZJ();
                            C1436050nMe.LJIIJJI(1001, c1427460n8n.LIZIZ, this.LIZLLL);
                            PermeateStickerStrategyManager.LIZLLL(PermeateStickerStrategyManager.Companion.PermeateResult.FetchStickerInfoFail, this.LIZLLL, c1427460n8n.LIZIZ, 0L);
                        }
                    });
                    return;
                }
            }
        }
    }

    public final void LIZJ(boolean z) {
        Long lLIZ;
        SettingKey<Boolean> settingKey = LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE;
        if (settingKey.getValue().booleanValue() && !LiveEffectSettings.LIVE_ANCHOR_ENABLE_MOCK_EFFECT_PERMEATE.getValue().booleanValue()) {
            String str = this.LIZLLL;
            if (Intrinsics.areEqual(str, "live_take_page")) {
                lLIZ = InterfaceC1432320nGd.LJJIIZI.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT);
            } else if (Intrinsics.areEqual(str, "live_take_detail")) {
                lLIZ = InterfaceC1432320nGd.LJJIJ.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT);
            } else {
                lLIZ = 0L;
            }
            if (lLIZ == null || lLIZ.longValue() != 0) {
                Intrinsics.checkNotNull(lLIZ);
                Date date = new Date(lLIZ.longValue());
                Date date2 = new Date(System.currentTimeMillis());
                if (date.getYear() == date2.getYear() && date.getMonth() == date2.getMonth() && date.getDay() == date2.getDay()) {
                    return;
                }
            }
        }
        this.LJFF = System.currentTimeMillis();
        if (settingKey.getValue().booleanValue()) {
            List<String> list = LiveEffectContext.LJII;
            InterfaceC1432230nGU interfaceC1432230nGULJIIJ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ();
            String str2 = C1431860nFt.LIZJ;
            int iLIZLLL = LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue().LIZLLL();
            Boolean value = LiveEffectSettings.LIVE_ANCHOR_ENABLE_EFFECT_SECONDARY_CLASSIFICATION_FOR_ANCHOR.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            interfaceC1432230nGULJIIJ.LJ(iLIZLLL, 0, null, str2, "", false, z, value.booleanValue());
        }
        for (C1427460n8n c1427460n8n : (List) this.LJIIIZ.getValue()) {
            c1427460n8n.LIZ.LJFF(new C1427430n8k(c1427460n8n, this));
        }
    }

    public final void LIZIZ(C1427460n8n c1427460n8n, Effect effect) {
        this.LIZJ.LIZIZ(new InsertStickerInfo(c1427460n8n.LIZ.LJI(), C1434660nKP.LIZIZ(effect), effect, c1427460n8n.LIZ.LIZLLL(), c1427460n8n.LIZ.LIZ(), false, false, (String) null, 448), new PermeateStickerStrategyManager$insertSticker$1(c1427460n8n, this));
    }

    public static void LIZLLL(Companion.PermeateResult permeateResult, String str, PermeateEffectType permeateEffectType, long j) {
        C1432260nGX.LJI("livesdk_live_permeate_effect", str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", String.valueOf(permeateResult.ordinal())), TuplesKt.to("type", permeateEffectType.getTypeName()), TuplesKt.to("duration", String.valueOf(j))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PermeateStickerStrategyManager(List<? extends PermeateEffectType> permeateStrategyList, CompositeDisposable compositeDisposable, InterfaceC1427510n8s permeateStickerListener, String page) {
        Intrinsics.checkNotNullParameter(permeateStrategyList, "permeateStrategyList");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(permeateStickerListener, "permeateStickerListener");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = permeateStrategyList;
        this.LIZIZ = compositeDisposable;
        this.LIZJ = permeateStickerListener;
        this.LIZLLL = page;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(275));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(43));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    }
}
