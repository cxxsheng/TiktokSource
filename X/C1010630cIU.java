package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedMultiPoiDetailCardConfigExperiment;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.MultiCardRecorder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010630cIU {
    public static final C1010630cIU LIZ = new C1010630cIU();

    public static void LIZ(Context context, Aweme aweme) {
        String aid = aweme.getAid();
        if (aid != null && aid.length() > 0) {
            Keva keva = C1003920c7f.LIZ;
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LJ(), 30);
            Keva keva2 = C1003920c7f.LIZ;
            synchronized (keva2) {
                C1003610c7A.LIZIZ(keva2, "key_feed_multi_poi_detail_card_dislike_times", iCoerceAtLeast, true);
            }
        }
        EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_fresh", "MultiPoiDetailCardModulePresenter.handleDislike"));
        DmtToast.makeNeutralToast(context, C817760Vvn.LJFF(R.string.__res_0x7f1161b9)).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(NearbyLifeCardStruct nearbyLifeCardStruct, String str) {
        Object obj;
        String cardJson;
        Object objCreateFailure;
        if (nearbyLifeCardStruct != null) {
            NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
            int length = nearbyLifeCardTypeArrValues.length;
            int i = 0;
            while (true) {
                obj = null;
                if (i >= length) {
                    break;
                }
                NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                    if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = nearbyLifeCardStruct.getCardJson()) != null && cardJson.length() != 0) {
                        Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                        if (obj2 != null) {
                            if (obj2 instanceof NearbyMultiPoiDetailCard) {
                                obj = obj2;
                            }
                            obj = (NearbyMultiPoiDetailCard) obj;
                        } else {
                            try {
                                objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyMultiPoiDetailCard.class);
                                if (objCreateFailure != null) {
                                    nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.mod.nea44", "mcardis8", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj = objCreateFailure;
                            }
                            obj = (Serializable) obj;
                        }
                    }
                } else {
                    i++;
                }
            }
            NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
            if (nearbyMultiPoiDetailCard != null) {
                HashMap map = new HashMap();
                map.put("enter_from", "homepage_fresh");
                map.put("enter_method", "long_press");
                map.put("content_type", "multi_poi_card");
                map.put(MiPushCommandMessage.KEY_REASON, str);
                StringBuilder sb = StringBuilderCache.get();
                String firstTitle = nearbyMultiPoiDetailCard.getFirstTitle();
                String str2 = "";
                if (firstTitle == null) {
                    firstTitle = "";
                }
                sb.append(firstTitle);
                String secondTitle = nearbyMultiPoiDetailCard.getSecondTitle();
                if (secondTitle == null) {
                    secondTitle = "";
                }
                sb.append(secondTitle);
                map.put("card_main_title", StringBuilderCache.release(sb));
                String subtitle = nearbyMultiPoiDetailCard.getSubtitle();
                if (subtitle == null) {
                    subtitle = "";
                }
                map.put("card_sub_title", subtitle);
                String poiCardId = nearbyMultiPoiDetailCard.getPoiCardId();
                if (poiCardId == null) {
                    poiCardId = "";
                }
                map.put("poi_card_id", poiCardId);
                String reqId = nearbyLifeCardStruct.getReqId();
                if (reqId != null) {
                    str2 = reqId;
                }
                map.put("life_card_channel_req_id", str2);
                Map<String, Boolean> map2 = NearbyMultiPoiDetailCardModulePresenter.P0;
                C0G4G.LIZ(nearbyLifeCardStruct.getReports(), map);
                C1002310c54.LIZJ("dislike", map);
            }
            MultiCardRecorder.LIZJ.LIZIZ(nearbyLifeCardStruct);
        }
    }

    public static void LIZLLL(final Context context, final Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(aweme);
        builder.LJII("homepage_fresh");
        LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
        PoiMallCardDislikeDialog.Companion.getClass();
        PoiMallCardDislikeDialog poiMallCardDislikeDialogLIZ = C836110WkI.LIZ(context, longPressDialogConfig);
        LIZ.getClass();
        String string = context.getString(R.string.__res_0x7f1161b7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C823780WDd c823780WDd = new C823780WDd(R.drawable.__res_0x7f082a06, string, 0, new InterfaceC823770WDc() { // from class: X.0cIc
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1010630cIU c1010630cIU = C1010630cIU.LIZ;
                NearbyLifeCardStruct nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct();
                c1010630cIU.getClass();
                C1010630cIU.LIZJ(nearbyLifeCardStruct, "location");
                C1010630cIU.LIZ(context, aweme);
            }
        });
        String string2 = context.getString(R.string.__res_0x7f1161b8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C823780WDd c823780WDd2 = new C823780WDd(R.drawable.__res_0x7f082a07, string2, 1, new InterfaceC823770WDc() { // from class: X.0cId
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1010630cIU c1010630cIU = C1010630cIU.LIZ;
                NearbyLifeCardStruct nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct();
                c1010630cIU.getClass();
                C1010630cIU.LIZJ(nearbyLifeCardStruct, "card_type");
                C1010630cIU.LIZ(context, aweme);
            }
        });
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1161ba);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1161bb);
        Intrinsics.checkNotNull(strLJFF);
        InterfaceC823770WDc interfaceC823770WDc = new InterfaceC823770WDc() { // from class: X.0cIf
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        };
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(strLJFF2);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "valueOf(...)");
        poiMallCardDislikeDialogLIZ.setData(CollectionsKt__CollectionsKt.mutableListOf(c823780WDd, c823780WDd2, new C823780WDd(R.drawable.__res_0x7f082a08, strLJFF, 2, interfaceC823770WDc, new C0WOS(spannableStringBuilderValueOf, strLJFF))));
        poiMallCardDislikeDialogLIZ.setDismissListener(new InterfaceC836150WkM() { // from class: X.0cIg
            @Override // X.InterfaceC836150WkM
            public final void dismiss() {
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(poiMallCardDislikeDialogLIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Context context, SimplePoiInfoStruct poiInfo, NearbyLifeCardStruct struct) throws JSONException {
        Object obj;
        String cardJson;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
        Intrinsics.checkNotNullParameter(struct, "struct");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//poi/detail");
        HashMap map = new HashMap();
        NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
        int length = nearbyLifeCardTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
            if (nearbyLifeCardType.getType() == struct.getCardType()) {
                if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = struct.getCardJson()) == null || cardJson.length() == 0) {
                    break;
                }
                Object obj2 = (Serializable) struct.getCardDataMap().get(nearbyLifeCardType);
                if (obj2 != null) {
                    if (!(obj2 instanceof NearbyMultiPoiDetailCard)) {
                        obj2 = null;
                    }
                    obj = (NearbyMultiPoiDetailCard) obj2;
                } else {
                    try {
                        objCreateFailure = (Serializable) C09E0.LIZ().fromJson(struct.getCardJson(), NearbyMultiPoiDetailCard.class);
                        if (objCreateFailure != null) {
                            struct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.mod.nea44", "bupoibun", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    obj = (Serializable) objCreateFailure;
                }
            } else {
                i++;
            }
        }
        obj = null;
        NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
        if (nearbyMultiPoiDetailCard != null) {
            map.put("poi_card_id", nearbyMultiPoiDetailCard.getPoiCardId());
        }
        Map<String, Boolean> map2 = NearbyMultiPoiDetailCardModulePresenter.P0;
        C0G4G.LIZ(struct.getReports(), map);
        HashMap<String, String> map3 = new HashMap<>();
        JSONObject jSONObjectLIZ = C997300bwz.LIZ(null, NearbyPageType.TAB_NEARBY);
        String reqId = struct.getReqId();
        if (reqId == null) {
            reqId = "";
        }
        jSONObjectLIZ.put("life_card_channel_req_id", reqId);
        map3.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
        C207643167a c207643167a = new C207643167a();
        c207643167a.LJII = poiInfo.getPoiId();
        c207643167a.LJIILIIL = "homepage_fresh";
        c207643167a.LJJJJIZL = "multi_poi_card";
        c207643167a.LJJLIIIJJIZ = Boolean.valueOf(C1010130cHg.LIZ(poiInfo.getCityCode()));
        c207643167a.LJJJLIIL = poiInfo.getPoiBackendType();
        c207643167a.LJJJLL = poiInfo.getCityCode();
        c207643167a.LLF = map;
        c207643167a.LJJLIIIJLJLI = map3;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(null, "homepage_fresh", "enter_poi_detail", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardHelper$buildPoiBundle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                String key = str;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(key, "key");
                Map<String, String> map4 = linkedHashMap;
                if (str3 == null) {
                    str3 = "";
                }
                map4.put(key, str3);
                return Unit.INSTANCE;
            }
        });
        c207643167a.LLFF = linkedHashMap;
        PoiBundle poiBundleLJI = c207643167a.LJI();
        Intrinsics.checkNotNullExpressionValue(poiBundleLJI, "setup(...)");
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
    }
}
