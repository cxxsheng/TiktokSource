package X;

import com.bytedance.android.live.browser.jsbridge.base.LiveOpenLiveEffectSelectPanelResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerSelectPanelEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412990mlS extends AbstractC1412190mkA<C1413000mlT, LiveOpenLiveEffectSelectPanelResultModel> {
    public final List<String> a = CollectionsKt__CollectionsJVMKt.listOf("zongyiyouxi");

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0nKf] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1413000mlT params = (C1413000mlT) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZIZ() != null && CollectionsKt___CollectionsKt.contains(this.a, params.LIZIZ())) {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            String strLIZIZ = params.LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZ = params.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            String strLIZJ = params.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            rxBusLIZJ.LIZ(new OpenStickerSelectPanelEvent(strLIZIZ, strLIZ, str, new InterfaceC1418720muh() { // from class: X.0nKf
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [X.0nKg] */
                @Override // X.InterfaceC1418720muh
                public final void LIZ(Sticker sticker, Map<String, String> extra) {
                    String effectId;
                    String name;
                    Long value;
                    String str2;
                    Boolean boolValueOf;
                    String strLIZ2;
                    C1484910odS icon;
                    List<String> listLIZIZ;
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    LiveOpenLiveEffectSelectPanelResultModel liveOpenLiveEffectSelectPanelResultModel = new LiveOpenLiveEffectSelectPanelResultModel();
                    liveOpenLiveEffectSelectPanelResultModel.LIZIZ(LiveOpenLiveEffectSelectPanelResultModel.Code.Success);
                    ?? r1 = new Object() { // from class: X.0nKg

                        @SerializedName("effectID")
                        public String LIZ;

                        @SerializedName("effectName")
                        public String LIZIZ;

                        @SerializedName("effectIconUrl")
                        public String LIZJ;

                        @SerializedName("effectEnableCustomizeDuration")
                        public Boolean LIZLLL;

                        @SerializedName("effectDefaultDuration")
                        public Number LJ;

                        @SerializedName("effectMaxDuration")
                        public Number LJFF;

                        @SerializedName("firstLevelEffectCategory")
                        public String LJI;

                        @SerializedName("secondLevelEffectCategory")
                        public String LJII;

                        public final String LIZ() {
                            return this.LIZ;
                        }

                        public final String LIZIZ() {
                            return this.LIZIZ;
                        }

                        public final void LIZJ(Number number) {
                            this.LJ = number;
                        }

                        public final void LIZLLL(Boolean bool) {
                            this.LIZLLL = bool;
                        }

                        public final void LJ(String str3) {
                            this.LIZ = str3;
                        }

                        public final void LJFF(String str3) {
                            this.LIZJ = str3;
                        }

                        public final void LJI(Number number) {
                            this.LJFF = number;
                        }

                        public final void LJII(String str3) {
                            this.LIZIZ = str3;
                        }

                        public final void LJIIIIZZ(String str3) {
                            this.LJI = str3;
                        }

                        public final void LJIIIZ(String str3) {
                            this.LJII = str3;
                        }
                    };
                    String strLIZIZ2 = null;
                    if (sticker != null) {
                        effectId = sticker.getEffectId();
                    } else {
                        effectId = null;
                    }
                    r1.LJ(effectId);
                    if (sticker != null) {
                        name = sticker.getName();
                    } else {
                        name = null;
                    }
                    r1.LJII(name);
                    if (sticker != null) {
                        value = Long.valueOf(sticker.getDefaultDuration());
                    } else {
                        value = LiveEffectSettings.LIVE_EFFECT_GIFT_MENU_STICKER_MAX_DURATION.getValue();
                    }
                    r1.LIZJ(value);
                    String str3 = "";
                    if (sticker == null || (icon = sticker.getIcon()) == null || (listLIZIZ = icon.LIZIZ()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) == null) {
                        str2 = "";
                    }
                    r1.LJFF(str2);
                    r1.LJI(LiveEffectSettings.LIVE_EFFECT_GIFT_MENU_STICKER_MAX_DURATION.getValue());
                    if (sticker != null) {
                        boolValueOf = Boolean.valueOf(sticker.enableCustomizeDuration());
                    } else {
                        boolValueOf = Boolean.TRUE;
                    }
                    r1.LIZLLL(boolValueOf);
                    String str4 = extra.get("effect_type");
                    if (str4 == null) {
                        str4 = "";
                    }
                    r1.LJIIIIZZ(str4);
                    String str5 = extra.get("sub_effect_type");
                    if (str5 != null) {
                        str3 = str5;
                    }
                    r1.LJIIIZ(str3);
                    liveOpenLiveEffectSelectPanelResultModel.LIZJ(r1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result: effectID: ");
                    C1434830nKg c1434830nKgLIZ = liveOpenLiveEffectSelectPanelResultModel.LIZ();
                    if (c1434830nKgLIZ != null) {
                        strLIZ2 = c1434830nKgLIZ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    sb.append(strLIZ2);
                    sb.append(", effectName: ");
                    C1434830nKg c1434830nKgLIZ2 = liveOpenLiveEffectSelectPanelResultModel.LIZ();
                    if (c1434830nKgLIZ2 != null) {
                        strLIZIZ2 = c1434830nKgLIZ2.LIZIZ();
                    }
                    sb.append(strLIZIZ2);
                    ALogger.d("live.openLiveEffectSelectPanel", StringBuilderCache.release(sb));
                    this.LIZ.finishWithResult(liveOpenLiveEffectSelectPanelResultModel);
                }
            }));
            return;
        }
        finishWithFailure();
    }
}
