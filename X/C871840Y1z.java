package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.CardBtm;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.NormalAnchorMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C871840Y1z extends C0Y1W implements C0Y1X {
    public final ItemMobParam LIZ;

    public void LIZIZ(View view, C0Y1Z<?> c0y1z) {
        throw null;
    }

    public void LJ(View view, C0Y1Z<?> c0y1z) {
        throw null;
    }

    public void LJI(View view, C0Y1Z<?> c0y1z) {
        throw null;
    }

    public C871840Y1z(ItemMobParam itemMobParam) {
        this.LIZ = itemMobParam;
    }

    @Override // X.C0Y1W
    public final String LJII(C0Y1Z<?> model) {
        Aweme aweme;
        NormalAnchorInfo normalAnchorInfo;
        String anchorCardName;
        NormalAnchorInfo doubleColumnNormalAnchorInfo;
        String anchorCardName2;
        Intrinsics.checkNotNullParameter(model, "model");
        Object data = model.getData();
        if (data instanceof Aweme) {
            aweme = (Aweme) data;
        } else {
            aweme = null;
        }
        if (aweme == null) {
            return "";
        }
        if ((model instanceof C865220Xq9) && ((C865220Xq9) model).LJI) {
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct == null || (doubleColumnNormalAnchorInfo = searchExtraStruct.getDoubleColumnNormalAnchorInfo()) == null || (anchorCardName2 = doubleColumnNormalAnchorInfo.getAnchorCardName()) == null) {
                return "";
            }
            return anchorCardName2;
        }
        SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
        if (searchExtraStruct2 == null || (normalAnchorInfo = searchExtraStruct2.getNormalAnchorInfo()) == null || (anchorCardName = normalAnchorInfo.getAnchorCardName()) == null) {
            return "";
        }
        return anchorCardName;
    }

    @Override // X.InterfaceC865230XqA
    public final void LIZJ(View view, C0Y1Z model) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC865230XqA
    public final void LJFF(final View view, final C0Y1Z model) {
        final Aweme aweme;
        final NormalAnchorInfo normalAnchorInfo;
        final String btm;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Object data = model.getData();
        if ((data instanceof Aweme) && (aweme = (Aweme) data) != null) {
            if ((model instanceof C865220Xq9) && ((C865220Xq9) model).LJI) {
                SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
                if (searchExtraStruct == null || (normalAnchorInfo = searchExtraStruct.getDoubleColumnNormalAnchorInfo()) == null) {
                    return;
                }
            } else {
                SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
                if (searchExtraStruct2 == null || (normalAnchorInfo = searchExtraStruct2.getNormalAnchorInfo()) == null) {
                    return;
                }
            }
            C1192970h2a.LIZ(view, new Runnable() { // from class: X.0Y1Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str;
                    String str2;
                    String aid;
                    String str3;
                    String str4;
                    Aweme aweme2;
                    ItemMobParam itemMobParam;
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("anchor_type", this.LJII(model));
                    C0Y1W c0y1w = this;
                    View view2 = view;
                    C0Y1Z<?> model2 = model;
                    C871840Y1z c871840Y1z = (C871840Y1z) c0y1w;
                    c871840Y1z.getClass();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(model2, "model");
                    ItemMobParam itemMobParam2 = c871840Y1z.LIZ;
                    String str5 = null;
                    if (itemMobParam2 != null) {
                        str5 = itemMobParam2.LJIIIIZZ;
                    }
                    if (!StringExtKt.isNotNullOrEmpty(str5) || (itemMobParam = c871840Y1z.LIZ) == null || (str = itemMobParam.LJIIIIZZ) == null) {
                        str = "click_search_anchor";
                    }
                    Pair[] pairArr = new Pair[4];
                    ItemMobParam itemMobParam3 = c871840Y1z.LIZ;
                    String str6 = "";
                    if (itemMobParam3 == null || (str2 = itemMobParam3.LJII) == null) {
                        str2 = "";
                    }
                    pairArr[0] = TuplesKt.to("enter_from", str2);
                    pairArr[1] = TuplesKt.to("enter_method", str);
                    pairArr[2] = TuplesKt.to("button_type", "null");
                    JSONObject jSONObject = new JSONObject();
                    Object data2 = model2.getData();
                    if (!(data2 instanceof Aweme) || (aweme2 = (Aweme) data2) == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    jSONObject.put("search_result_id", aid);
                    ItemMobParam itemMobParam4 = c871840Y1z.LIZ;
                    if (itemMobParam4 != null && (str4 = itemMobParam4.LJIIL) != null) {
                        str6 = str4;
                    }
                    jSONObject.put("search_id", str6);
                    ItemMobParam itemMobParam5 = c871840Y1z.LIZ;
                    if (itemMobParam5 == null || (str3 = itemMobParam5.LJII) == null) {
                        str3 = "general_search";
                    }
                    jSONObject.put("enter_from", str3);
                    jSONObject.put("is_fullscreen", "0");
                    jSONObject.put("search_style", LiveAudienceAvatarConfig.DEFAULT);
                    pairArr[3] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    eventMapBuilder.appendParam(MapsKt__MapsKt.mapOf(pairArr));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.base.module.anchor.BaseAnchorComponentLifecycleObserver", "com.ss.android.ugc.aweme.base.module.anchor.BaseAnchorComponentLifecycleObserver$onViewAttached$1", "run", "()V", "0");
                }
            });
            NormalAnchorInfo.TrackInfo trackInfo = normalAnchorInfo.getTrackInfo();
            if (trackInfo == null || (btm = trackInfo.getBtm()) == null) {
                btm = "";
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            final Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
            Object obj = mapCreateReportParams.get("btm");
            if (obj != null && (string = obj.toString()) != null) {
                btm = string;
            }
            C1192970h2a.LIZ(view, new Runnable() { // from class: X.0Y20
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    Integer numIsNormalTrack;
                    NormalAnchorInfo.AnchorStatus anchorStatus = normalAnchorInfo.getAnchorStatus();
                    if (anchorStatus != null && (numIsNormalTrack = anchorStatus.isNormalTrack()) != null && numIsNormalTrack.intValue() == 1) {
                        final NormalAnchorInfo.TrackInfo trackInfo2 = normalAnchorInfo.getTrackInfo();
                        if (trackInfo2 != null) {
                            trackInfo2.setBtm(btm);
                            NormalAnchorInfo.TrackEventInfo[] showEventInfo = trackInfo2.getShowEventInfo();
                            if (showEventInfo != null) {
                                final C871840Y1z c871840Y1z = this;
                                final Aweme aweme2 = aweme;
                                NormalAnchorInfo normalAnchorInfo2 = normalAnchorInfo;
                                View view2 = view;
                                String str = btm;
                                C0Y1Z<?> c0y1z = model;
                                final Map<String, Object> map = mapCreateReportParams;
                                for (final NormalAnchorInfo.TrackEventInfo trackEventInfo : showEventInfo) {
                                    final String trackName = trackEventInfo.getTrackName();
                                    if (trackName != null) {
                                        final Map mapLJIIIZ = C871840Y1z.LJIIIZ(aweme2, c871840Y1z.LIZ);
                                        if (C0Y1T.LIZJ(normalAnchorInfo2) && Intrinsics.areEqual(trackName, "show_product")) {
                                            BstItemBuilder bstItemBuilder = new BstItemBuilder(view2);
                                            bstItemBuilder.setBtm(str);
                                            bstItemBuilder.setEvent("show_product");
                                            bstItemBuilder.setRuleKey("search_shopping");
                                            bstItemBuilder.setUniqueKey(c0y1z);
                                            map = map;
                                            bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0Y22
                                                @Override // com.bytedance.android.bst.api.IBstReporter
                                                public final void report(String eventName, Map<Object, ? extends Object> params) throws JSONException {
                                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                                    Intrinsics.checkNotNullParameter(params, "params");
                                                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                                                    normalAnchorMobEvent.LJLJLLL(aweme2, c871840Y1z.LIZ, trackInfo2, trackEventInfo.getTrackDict());
                                                    NormalAnchorInfo.TrackEventInfo trackEventInfo2 = trackEventInfo;
                                                    Map<String, Object> map2 = map;
                                                    Map<String, Object> map3 = mapLJIIIZ;
                                                    HashMap<String, Object> trackDict = trackEventInfo2.getTrackDict();
                                                    if (trackDict != null) {
                                                        for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                                                            if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                                                if (Intrinsics.areEqual(entry.getKey(), "search_params")) {
                                                                    JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(entry.getValue());
                                                                    Iterator<String> itKeys = jSONObject.keys();
                                                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                                                    while (itKeys.hasNext()) {
                                                                        String next = itKeys.next();
                                                                        Intrinsics.checkNotNull(next);
                                                                        Object obj2 = jSONObject.get(next);
                                                                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                                                        map3.put(next, obj2);
                                                                    }
                                                                } else {
                                                                    normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                                                                }
                                                            } else {
                                                                normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                                                            }
                                                            normalAnchorMobEvent.appendExtraParams(C01IR.LIZ(map2));
                                                            normalAnchorMobEvent.appendExtraParams(C2122708De.LIZ(params));
                                                        }
                                                    }
                                                    normalAnchorMobEvent.LJL(mapLJIIIZ);
                                                    normalAnchorMobEvent.post();
                                                }
                                            });
                                            BstItem bstItemBuild = bstItemBuilder.build();
                                            if (bstItemBuild != null) {
                                                BstSDK.INSTANCE.autoShowTrack(bstItemBuild);
                                            } else {
                                                throw new Exception("BstItemBuilder 传参异常，请排查参数列表是否齐全");
                                            }
                                        } else {
                                            NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                                            normalAnchorMobEvent.LJLJLLL(aweme2, c871840Y1z.LIZ, trackInfo2, trackEventInfo.getTrackDict());
                                            HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                                            if (trackDict != null) {
                                                for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                                                    if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                                        if (Intrinsics.areEqual(entry.getKey(), "search_params")) {
                                                            JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(entry.getValue());
                                                            Iterator<String> itKeys = jSONObject.keys();
                                                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                                            while (itKeys.hasNext()) {
                                                                String next = itKeys.next();
                                                                Intrinsics.checkNotNull(next);
                                                                Object obj2 = jSONObject.get(next);
                                                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                                                mapLJIIIZ.put(next, obj2);
                                                            }
                                                        } else {
                                                            normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                                                        }
                                                    } else {
                                                        normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                                                    }
                                                    normalAnchorMobEvent.appendExtraParams(C01IR.LIZ(map));
                                                }
                                            }
                                            normalAnchorMobEvent.LJL(mapLJIIIZ);
                                            normalAnchorMobEvent.post();
                                        }
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.LJ(view, model);
                }
            });
        }
    }

    public static Map LJIIIZ(Aweme aweme, ItemMobParam itemMobParam) {
        String str;
        String str2;
        String str3;
        String str4;
        Pair[] pairArr = new Pair[9];
        String str5 = "general_search";
        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
            str = "general_search";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String str6 = "";
        if (itemMobParam == null || (str2 = itemMobParam.LJIIL) == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("search_id", str2);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[2] = TuplesKt.to("search_result_id", aid);
        pairArr[3] = TuplesKt.to("is_fullscreen", "0");
        if (itemMobParam != null && (str4 = itemMobParam.LJFF) != null) {
            str6 = str4;
        }
        pairArr[4] = TuplesKt.to("search_keyword", str6);
        if (itemMobParam != null && (str3 = itemMobParam.LJII) != null) {
            str5 = str3;
        }
        pairArr[5] = TuplesKt.to("search_enter_from", str5);
        pairArr[6] = TuplesKt.to("search_enter_from_second", UGCMonitor.TYPE_VIDEO);
        pairArr[7] = TuplesKt.to("search_method", "video_card");
        pairArr[8] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.InterfaceC865230XqA
    public final void LIZLLL(View view, C0Y1Z model) throws Exception {
        final Aweme aweme;
        NormalAnchorInfo normalAnchorInfo;
        String str;
        String str2;
        String aid;
        String str3;
        String str4;
        Integer numIsNormalJump;
        JSONObject jSONObject;
        CardBtm cardBtm;
        Map<String, String> bcm;
        Integer numIsNormalTrack;
        String string;
        String btm;
        Aweme aweme2;
        ItemMobParam itemMobParam;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Object data = model.getData();
        String str5 = null;
        if ((data instanceof Aweme) && (aweme = (Aweme) data) != null) {
            if ((model instanceof C865220Xq9) && ((C865220Xq9) model).LJI) {
                SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
                if (searchExtraStruct == null || (normalAnchorInfo = searchExtraStruct.getDoubleColumnNormalAnchorInfo()) == null) {
                    return;
                }
            } else {
                SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
                if (searchExtraStruct2 == null || (normalAnchorInfo = searchExtraStruct2.getNormalAnchorInfo()) == null) {
                    return;
                }
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("anchor_type", LJII(model));
            ItemMobParam itemMobParam2 = this.LIZ;
            if (itemMobParam2 != null) {
                str5 = itemMobParam2.LJIIIIZZ;
            }
            if (!StringExtKt.isNotNullOrEmpty(str5) || (itemMobParam = this.LIZ) == null || (str = itemMobParam.LJIIIIZZ) == null) {
                str = "click_search_anchor";
            }
            Pair[] pairArr = new Pair[4];
            ItemMobParam itemMobParam3 = this.LIZ;
            String str6 = "";
            if (itemMobParam3 == null || (str2 = itemMobParam3.LJII) == null) {
                str2 = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", str2);
            pairArr[1] = TuplesKt.to("enter_method", str);
            pairArr[2] = TuplesKt.to("button_type", "null");
            JSONObject jSONObject2 = new JSONObject();
            Object data2 = model.getData();
            if (!(data2 instanceof Aweme) || (aweme2 = (Aweme) data2) == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            jSONObject2.put("search_result_id", aid);
            ItemMobParam itemMobParam4 = this.LIZ;
            if (itemMobParam4 == null || (str3 = itemMobParam4.LJIIL) == null) {
                str3 = "";
            }
            jSONObject2.put("search_id", str3);
            ItemMobParam itemMobParam5 = this.LIZ;
            if (itemMobParam5 == null || (str4 = itemMobParam5.LJII) == null) {
                str4 = "general_search";
            }
            jSONObject2.put("enter_from", str4);
            jSONObject2.put("is_fullscreen", "0");
            jSONObject2.put("search_style", LiveAudienceAvatarConfig.DEFAULT);
            pairArr[3] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            eventMapBuilder.appendParam(MapsKt__MapsKt.mapOf(pairArr));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.base.module.anchor.BaseAnchorComponentLifecycleObserver", "com.ss.android.ugc.aweme.base.module.anchor.BaseAnchorComponentLifecycleObserver", "onClick", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/search/anchor/model/SearchAnchorModel;)V", "0");
            NormalAnchorInfo.TrackInfo trackInfo = normalAnchorInfo.getTrackInfo();
            if (trackInfo != null && (btm = trackInfo.getBtm()) != null) {
                str6 = btm;
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            final Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str6, pageFinderVia);
            Object obj = mapCreateReportParams.get("btm");
            if (obj != null && (string = obj.toString()) != null) {
                str6 = string;
            }
            NormalAnchorInfo.Extra extra = normalAnchorInfo.getExtra();
            if ((extra == null || !extra.getClickJumpToInner()) && normalAnchorInfo.getMiniDetailAweme() == null) {
                NormalAnchorInfo.AnchorStatus anchorStatus = normalAnchorInfo.getAnchorStatus();
                if (anchorStatus != null && (numIsNormalJump = anchorStatus.isNormalJump()) != null && numIsNormalJump.intValue() == 1) {
                    String openUrl = normalAnchorInfo.getOpenUrl();
                    if (openUrl != null && openUrl.length() != 0) {
                        SearchExtraStruct searchExtraStruct3 = aweme.getSearchExtraStruct();
                        if (searchExtraStruct3 == null || (cardBtm = searchExtraStruct3.getCardBtm()) == null || (bcm = cardBtm.getBcm()) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(bcm)) == null) {
                            jSONObject = new JSONObject();
                        }
                        Map<String, Object> mapLIZIZ = C01ZO.LIZIZ(jSONObject);
                        BcmParams bcmParams = new BcmParams();
                        bcmParams.put("search_params", jSONObject);
                        if (C0Y1T.LIZJ(normalAnchorInfo)) {
                            for (Map.Entry entry : ((HashMap) mapLIZIZ).entrySet()) {
                                bcmParams.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
                        if (searchBcmServiceLIZJ != null) {
                            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
                        }
                        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia2 = PageFinder.via(view);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        String strCreateJumpSourceBtmToken = btmSDK2.createJumpSourceBtmToken(str6, pageFinderVia2, bcmParams);
                        if (C0Y1T.LIZJ(normalAnchorInfo) && strCreateJumpSourceBtmToken != null) {
                            Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
                            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                            openUrl = builderBuildUpon.build().toString();
                        }
                        SearchRouter searchRouter = SearchRouter.LIZ;
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0YXW c0yxwLIZ = SearchRouter.LIZ(searchRouter, context, openUrl);
                        Bundle bundle = new Bundle();
                        FragmentBundleDataDelegateKt.put(bundle, "source_btm_token", strCreateJumpSourceBtmToken);
                        c0yxwLIZ.LIZIZ(bundle);
                        c0yxwLIZ.LIZ();
                    }
                } else {
                    LJI(view, model);
                }
            }
            NormalAnchorInfo.AnchorStatus anchorStatus2 = normalAnchorInfo.getAnchorStatus();
            if (anchorStatus2 != null && (numIsNormalTrack = anchorStatus2.isNormalTrack()) != null && numIsNormalTrack.intValue() == 1) {
                final NormalAnchorInfo.TrackInfo trackInfo2 = normalAnchorInfo.getTrackInfo();
                if (trackInfo2 == null) {
                    return;
                }
                trackInfo2.setBtm(str6);
                NormalAnchorInfo.TrackEventInfo[] clickEventInfo = trackInfo2.getClickEventInfo();
                if (clickEventInfo == null) {
                    return;
                }
                for (final NormalAnchorInfo.TrackEventInfo trackEventInfo : clickEventInfo) {
                    final String trackName = trackEventInfo.getTrackName();
                    if (trackName != null) {
                        final Map mapLJIIIZ = LJIIIZ(aweme, this.LIZ);
                        if (C0Y1T.LIZJ(normalAnchorInfo) && Intrinsics.areEqual(trackName, "click_product")) {
                            BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                            bstItemBuilder.setBtm(str6);
                            bstItemBuilder.setEvent("click_product");
                            bstItemBuilder.setRuleKey("search_shopping");
                            bstItemBuilder.setUniqueKey(model);
                            bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0Y21
                                @Override // com.bytedance.android.bst.api.IBstReporter
                                public final void report(String eventName, Map<Object, ? extends Object> params) throws JSONException {
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                                    normalAnchorMobEvent.LJLJLLL(aweme, this.LIZ, trackInfo2, trackEventInfo.getTrackDict());
                                    NormalAnchorInfo.TrackEventInfo trackEventInfo2 = trackEventInfo;
                                    Map<String, Object> map = mapCreateReportParams;
                                    Map<String, Object> map2 = mapLJIIIZ;
                                    HashMap<String, Object> trackDict = trackEventInfo2.getTrackDict();
                                    if (trackDict != null) {
                                        for (Map.Entry<String, Object> entry2 : trackDict.entrySet()) {
                                            if (!entry2.getValue().getClass().isPrimitive() && !(entry2.getValue() instanceof String)) {
                                                if (Intrinsics.areEqual(entry2.getKey(), "search_params")) {
                                                    JSONObject jSONObject3 = FormatExtensionKtKt.toJSONObject(entry2.getValue());
                                                    Iterator<String> itKeys = jSONObject3.keys();
                                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                                    while (itKeys.hasNext()) {
                                                        String next = itKeys.next();
                                                        Intrinsics.checkNotNull(next);
                                                        Object obj2 = jSONObject3.get(next);
                                                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                                        map2.put(next, obj2);
                                                    }
                                                } else {
                                                    normalAnchorMobEvent.LIZLLL(entry2.getKey(), FormatExtensionKtKt.toJSONString(entry2.getValue()));
                                                }
                                            } else {
                                                normalAnchorMobEvent.LIZLLL(entry2.getKey(), entry2.getValue().toString());
                                            }
                                            normalAnchorMobEvent.appendExtraParams(C01IR.LIZ(map));
                                            normalAnchorMobEvent.appendExtraParams(C2122708De.LIZ(params));
                                        }
                                    }
                                    normalAnchorMobEvent.LJL(mapLJIIIZ);
                                    normalAnchorMobEvent.post();
                                }
                            });
                            BstItem bstItemBuild = bstItemBuilder.build();
                            if (bstItemBuild != null) {
                                BstSDK.INSTANCE.clickTrack(bstItemBuild);
                            } else {
                                throw new Exception("BstItemBuilder 传参异常，请排查参数列表是否齐全");
                            }
                        } else {
                            NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                            normalAnchorMobEvent.LJLJLLL(aweme, this.LIZ, trackInfo2, trackEventInfo.getTrackDict());
                            HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                            if (trackDict != null) {
                                for (Map.Entry<String, Object> entry2 : trackDict.entrySet()) {
                                    if (!entry2.getValue().getClass().isPrimitive() && !(entry2.getValue() instanceof String)) {
                                        if (Intrinsics.areEqual(entry2.getKey(), "search_params")) {
                                            JSONObject jSONObject3 = FormatExtensionKtKt.toJSONObject(entry2.getValue());
                                            Iterator<String> itKeys = jSONObject3.keys();
                                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                Intrinsics.checkNotNull(next);
                                                Object obj2 = jSONObject3.get(next);
                                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                                mapLJIIIZ.put(next, obj2);
                                            }
                                        } else {
                                            normalAnchorMobEvent.LIZLLL(entry2.getKey(), FormatExtensionKtKt.toJSONString(entry2.getValue()));
                                        }
                                    } else {
                                        normalAnchorMobEvent.LIZLLL(entry2.getKey(), entry2.getValue().toString());
                                    }
                                    normalAnchorMobEvent.appendExtraParams(C01IR.LIZ(mapCreateReportParams));
                                }
                            }
                            normalAnchorMobEvent.LJL(mapLJIIIZ);
                            normalAnchorMobEvent.post();
                        }
                    }
                }
                return;
            }
            LIZIZ(view, model);
        }
    }
}
