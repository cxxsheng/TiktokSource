package X;

import com.bytedance.android.live.browser.jsbridge.base.LiveGetLiveEffectInfoResultModel;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423320n27 extends AbstractC1412020mjt<C1423330n28, LiveGetLiveEffectInfoResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1423330n28 params = (C1423330n28) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listLIZ = params.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffectList2(params.LIZ(), null, new IFetchEffectListByIdsListener() { // from class: X.0nRd
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    this.LIZ.finishWithFailure();
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    ArrayList arrayList;
                    List<Effect> effect_list;
                    String str;
                    List<String> listLIZIZ;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    LiveGetLiveEffectInfoResultModel liveGetLiveEffectInfoResultModel = new LiveGetLiveEffectInfoResultModel();
                    liveGetLiveEffectInfoResultModel.LIZ(LiveGetLiveEffectInfoResultModel.Code.Success);
                    C1439170nRg c1439170nRg = new C1439170nRg();
                    if (effectListResponse2 != null && (effect_list = effectListResponse2.getEffect_list()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effect_list, 10));
                        for (Effect effect : effect_list) {
                            C1439160nRf c1439160nRf = new C1439160nRf();
                            Sticker stickerLIZIZ = C1434660nKP.LIZIZ(new Effect(effect));
                            c1439160nRf.LIZJ(stickerLIZIZ.getEffectId());
                            c1439160nRf.LJFF(stickerLIZIZ.getName());
                            c1439160nRf.LIZ(Long.valueOf(stickerLIZIZ.getDefaultDuration()));
                            C1484910odS icon = stickerLIZIZ.getIcon();
                            if (icon == null || (listLIZIZ = icon.LIZIZ()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) == null) {
                                str = "";
                            }
                            c1439160nRf.LIZLLL(str);
                            c1439160nRf.LJ(LiveEffectSettings.LIVE_EFFECT_GIFT_MENU_STICKER_MAX_DURATION.getValue());
                            c1439160nRf.LIZIZ(Boolean.valueOf(stickerLIZIZ.enableCustomizeDuration()));
                            arrayList.add(c1439160nRf);
                        }
                    } else {
                        arrayList = null;
                    }
                    c1439170nRg.LIZ(arrayList);
                    liveGetLiveEffectInfoResultModel.LIZIZ(c1439170nRg);
                    this.LIZ.finishWithResult(liveGetLiveEffectInfoResultModel);
                }
            });
            return;
        }
        List<String> listLIZIZ = params.LIZIZ();
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            List<String> list2 = LiveEffectContext.LJII;
            EffectManager effectManagerLIZLLL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL();
            List<String> listLIZIZ2 = params.LIZIZ();
            Intrinsics.checkNotNull(listLIZIZ2);
            effectManagerLIZLLL.fetchEffectList(listLIZIZ2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", params.LIZJ())), new IFetchEffectListByIdsListener() { // from class: X.0nRe
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    this.LIZ.finishWithFailure();
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    ArrayList arrayList;
                    List<Effect> effect_list;
                    String str;
                    List<String> listLIZIZ3;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    LiveGetLiveEffectInfoResultModel liveGetLiveEffectInfoResultModel = new LiveGetLiveEffectInfoResultModel();
                    liveGetLiveEffectInfoResultModel.LIZ(LiveGetLiveEffectInfoResultModel.Code.Success);
                    C1439170nRg c1439170nRg = new C1439170nRg();
                    if (effectListResponse2 != null && (effect_list = effectListResponse2.getEffect_list()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effect_list, 10));
                        for (Effect effect : effect_list) {
                            C1439160nRf c1439160nRf = new C1439160nRf();
                            Sticker stickerLIZIZ = C1434660nKP.LIZIZ(new Effect(effect));
                            c1439160nRf.LIZJ(stickerLIZIZ.getEffectId());
                            c1439160nRf.LJFF(stickerLIZIZ.getName());
                            c1439160nRf.LIZ(Long.valueOf(stickerLIZIZ.getDefaultDuration()));
                            C1484910odS icon = stickerLIZIZ.getIcon();
                            if (icon == null || (listLIZIZ3 = icon.LIZIZ()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ3)) == null) {
                                str = "";
                            }
                            c1439160nRf.LIZLLL(str);
                            c1439160nRf.LJ(LiveEffectSettings.LIVE_EFFECT_GIFT_MENU_STICKER_MAX_DURATION.getValue());
                            c1439160nRf.LIZIZ(Boolean.valueOf(stickerLIZIZ.enableCustomizeDuration()));
                            arrayList.add(c1439160nRf);
                        }
                    } else {
                        arrayList = null;
                    }
                    c1439170nRg.LIZ(arrayList);
                    liveGetLiveEffectInfoResultModel.LIZIZ(c1439170nRg);
                    this.LIZ.finishWithResult(liveGetLiveEffectInfoResultModel);
                }
            });
            return;
        }
        finishWithFailure();
    }
}
