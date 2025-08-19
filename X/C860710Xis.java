package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.AnchorEntranceClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.AnchorEntranceShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.LifeAnchorEntranceClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.LifeAnchorEntranceShowMobEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Xis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860710Xis {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, AbstractFeedTagLayout> LIZ = new LinkedHashMap();

    public final AbstractFeedTagLayout LIZ(final View itemView, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!C0Y1E.LIZ(aweme)) {
            return null;
        }
        AbstractFeedTagLayout abstractFeedTagLayout = (AbstractFeedTagLayout) ((LinkedHashMap) this.LIZ).get("PoiWeakStyleFeedTagLayout");
        if (abstractFeedTagLayout == null) {
            if (!C0Y1E.LIZ(aweme)) {
                return null;
            }
            AbstractC871630Y1e abstractC871630Y1e = new AbstractC871630Y1e(itemView) { // from class: X.0Y1d
                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                public final void LJFF() {
                    int i;
                    String str;
                    String id;
                    String imprId;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String poiBackendType;
                    Integer poiDeviceSamecity;
                    String id2;
                    String imprId2;
                    String poiId;
                    SearchAnchorStruct searchAnchorStruct;
                    SearchAnchorInfo anchorInfo;
                    LogPbBean logPbBean;
                    String str7;
                    SearchAnchorStruct searchAnchorStruct2;
                    SearchAnchorInfo anchorInfo2;
                    SearchAnchorStruct searchAnchorStruct3;
                    SearchAnchorInfo anchorInfo3;
                    LogPbBean logPbBean2;
                    SearchAnchorStruct searchAnchorStruct4;
                    SearchAnchorInfo anchorInfo4;
                    Aweme aweme2 = this.LIZIZ;
                    if (aweme2 != null) {
                        ItemMobParam itemMobParam = this.LIZJ;
                        SearchExtraStruct searchExtraStruct = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct != null && (searchAnchorStruct4 = searchExtraStruct.getSearchAnchorStruct()) != null && (anchorInfo4 = searchAnchorStruct4.getAnchorInfo()) != null && anchorInfo4.getHasDeliveryProduct()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        AnchorEntranceClickMobEvent anchorEntranceClickMobEvent = new AnchorEntranceClickMobEvent();
                        anchorEntranceClickMobEvent.LJLJL("poi");
                        String str8 = "general_search";
                        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
                            str = "general_search";
                        }
                        anchorEntranceClickMobEvent.LJJIJIIJI(str);
                        AnchorInfo anchorInfo5 = aweme2.getAnchorInfo();
                        if (anchorInfo5 != null) {
                            id = anchorInfo5.getId();
                        } else {
                            id = null;
                        }
                        anchorEntranceClickMobEvent.LJLJLJ(id);
                        anchorEntranceClickMobEvent.LJJIJIL(aweme2.getAid());
                        anchorEntranceClickMobEvent.LJJIFFI(aweme2.getAuthorUid());
                        if (itemMobParam != null && (logPbBean2 = itemMobParam.LJIILL) != null) {
                            imprId = logPbBean2.getImprId();
                        } else {
                            imprId = null;
                        }
                        anchorEntranceClickMobEvent.LJJLIIIJ(imprId);
                        anchorEntranceClickMobEvent.LJJJLZIJ("click_search_anchor");
                        Pair[] pairArr = new Pair[6];
                        pairArr[0] = TuplesKt.to("has_delivery", String.valueOf(i));
                        if (itemMobParam == null || (str2 = itemMobParam.LJIIL) == null) {
                            str2 = "";
                        }
                        pairArr[1] = TuplesKt.to("search_id", str2);
                        String aid = aweme2.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        pairArr[2] = TuplesKt.to("search_result_id", aid);
                        pairArr[3] = TuplesKt.to("is_fullscreen", "0");
                        pairArr[4] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
                        if (itemMobParam == null || (str3 = itemMobParam.LJII) == null) {
                            str3 = "general_search";
                        }
                        pairArr[5] = TuplesKt.to("enter_from", str3);
                        anchorEntranceClickMobEvent.LJL(MapsKt__MapsKt.mutableMapOf(pairArr));
                        anchorEntranceClickMobEvent.post();
                        ItemMobParam itemMobParam2 = this.LIZJ;
                        Pair[] pairArr2 = new Pair[7];
                        if (itemMobParam2 == null || (str4 = itemMobParam2.LJIIL) == null) {
                            str4 = "";
                        }
                        pairArr2[0] = TuplesKt.to("search_id", str4);
                        String aid2 = aweme2.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        pairArr2[1] = TuplesKt.to("search_result_id", aid2);
                        String aid3 = aweme2.getAid();
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        pairArr2[2] = TuplesKt.to("list_item_id", aid3);
                        pairArr2[3] = TuplesKt.to("is_fullscreen", "0");
                        if (itemMobParam2 == null || (str5 = itemMobParam2.LJFF) == null) {
                            str5 = "";
                        }
                        pairArr2[4] = TuplesKt.to("search_keyword", str5);
                        pairArr2[5] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
                        if (itemMobParam2 == null || (str6 = itemMobParam2.LJII) == null) {
                            str6 = "general_search";
                        }
                        pairArr2[6] = TuplesKt.to("enter_from", str6);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                        SearchExtraStruct searchExtraStruct2 = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct2 != null && (searchAnchorStruct3 = searchExtraStruct2.getSearchAnchorStruct()) != null && (anchorInfo3 = searchAnchorStruct3.getAnchorInfo()) != null) {
                            poiBackendType = anchorInfo3.getPoiBackendType();
                        } else {
                            poiBackendType = null;
                        }
                        SearchExtraStruct searchExtraStruct3 = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct3 != null && (searchAnchorStruct2 = searchExtraStruct3.getSearchAnchorStruct()) != null && (anchorInfo2 = searchAnchorStruct2.getAnchorInfo()) != null) {
                            poiDeviceSamecity = anchorInfo2.getPoiDeviceSamecity();
                        } else {
                            poiDeviceSamecity = null;
                        }
                        LifeAnchorEntranceClickMobEvent lifeAnchorEntranceClickMobEvent = new LifeAnchorEntranceClickMobEvent();
                        if (itemMobParam2 != null && (str7 = itemMobParam2.LJII) != null) {
                            str8 = str7;
                        }
                        lifeAnchorEntranceClickMobEvent.LJJIJIIJI(str8);
                        AnchorInfo anchorInfo6 = aweme2.getAnchorInfo();
                        if (anchorInfo6 != null) {
                            id2 = anchorInfo6.getId();
                        } else {
                            id2 = null;
                        }
                        lifeAnchorEntranceClickMobEvent.LJLJLJ(id2);
                        lifeAnchorEntranceClickMobEvent.LJJIJIL(aweme2.getAid());
                        lifeAnchorEntranceClickMobEvent.LJJIFFI(aweme2.getAuthorUid());
                        if (itemMobParam2 != null && (logPbBean = itemMobParam2.LJIILL) != null) {
                            imprId2 = logPbBean.getImprId();
                        } else {
                            imprId2 = null;
                        }
                        lifeAnchorEntranceClickMobEvent.LJJLIIIJ(imprId2);
                        lifeAnchorEntranceClickMobEvent.LJJI("life_anchor_type", "poi");
                        lifeAnchorEntranceClickMobEvent.LJL(mapMutableMapOf);
                        lifeAnchorEntranceClickMobEvent.LJJI("poi_backend_type", poiBackendType);
                        lifeAnchorEntranceClickMobEvent.LJJI("poi_device_samecity", String.valueOf(poiDeviceSamecity));
                        SearchExtraStruct searchExtraStruct4 = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct4 != null && (searchAnchorStruct = searchExtraStruct4.getSearchAnchorStruct()) != null && (anchorInfo = searchAnchorStruct.getAnchorInfo()) != null) {
                            poiId = anchorInfo.getPoiId();
                        } else {
                            poiId = null;
                        }
                        lifeAnchorEntranceClickMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                        lifeAnchorEntranceClickMobEvent.LJJJLZIJ("click_search_anchor");
                        lifeAnchorEntranceClickMobEvent.post();
                    }
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                public final void LJI() {
                    int i;
                    String str;
                    String id;
                    String imprId;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String poiBackendType;
                    Integer poiDeviceSamecity;
                    String id2;
                    String imprId2;
                    String poiId;
                    SearchAnchorStruct searchAnchorStruct;
                    SearchAnchorInfo anchorInfo;
                    LogPbBean logPbBean;
                    String str7;
                    SearchAnchorStruct searchAnchorStruct2;
                    SearchAnchorInfo anchorInfo2;
                    SearchAnchorStruct searchAnchorStruct3;
                    SearchAnchorInfo anchorInfo3;
                    LogPbBean logPbBean2;
                    SearchAnchorStruct searchAnchorStruct4;
                    SearchAnchorInfo anchorInfo4;
                    Aweme aweme2 = this.LIZIZ;
                    if (aweme2 != null) {
                        ItemMobParam itemMobParam = this.LIZJ;
                        SearchExtraStruct searchExtraStruct = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct != null && (searchAnchorStruct4 = searchExtraStruct.getSearchAnchorStruct()) != null && (anchorInfo4 = searchAnchorStruct4.getAnchorInfo()) != null && anchorInfo4.getHasDeliveryProduct()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        AnchorEntranceShowMobEvent anchorEntranceShowMobEvent = new AnchorEntranceShowMobEvent();
                        anchorEntranceShowMobEvent.LJLJL("poi");
                        String str8 = "general_search";
                        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
                            str = "general_search";
                        }
                        anchorEntranceShowMobEvent.LJJIJIIJI(str);
                        AnchorInfo anchorInfo5 = aweme2.getAnchorInfo();
                        if (anchorInfo5 != null) {
                            id = anchorInfo5.getId();
                        } else {
                            id = null;
                        }
                        anchorEntranceShowMobEvent.LJLJLJ(id);
                        anchorEntranceShowMobEvent.LJJIJIL(aweme2.getAid());
                        anchorEntranceShowMobEvent.LJJIFFI(aweme2.getAuthorUid());
                        if (itemMobParam != null && (logPbBean2 = itemMobParam.LJIILL) != null) {
                            imprId = logPbBean2.getImprId();
                        } else {
                            imprId = null;
                        }
                        anchorEntranceShowMobEvent.LJJLIIIJ(imprId);
                        anchorEntranceShowMobEvent.LJJJLZIJ("click_search_anchor");
                        Pair[] pairArr = new Pair[6];
                        pairArr[0] = TuplesKt.to("has_delivery", String.valueOf(i));
                        if (itemMobParam == null || (str2 = itemMobParam.LJIIL) == null) {
                            str2 = "";
                        }
                        pairArr[1] = TuplesKt.to("search_id", str2);
                        String aid = aweme2.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        pairArr[2] = TuplesKt.to("search_result_id", aid);
                        pairArr[3] = TuplesKt.to("is_fullscreen", "0");
                        pairArr[4] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
                        if (itemMobParam == null || (str3 = itemMobParam.LJII) == null) {
                            str3 = "general_search";
                        }
                        pairArr[5] = TuplesKt.to("enter_from", str3);
                        anchorEntranceShowMobEvent.LJL(MapsKt__MapsKt.mutableMapOf(pairArr));
                        anchorEntranceShowMobEvent.post();
                        ItemMobParam itemMobParam2 = this.LIZJ;
                        Pair[] pairArr2 = new Pair[7];
                        if (itemMobParam2 == null || (str4 = itemMobParam2.LJIIL) == null) {
                            str4 = "";
                        }
                        pairArr2[0] = TuplesKt.to("search_id", str4);
                        String aid2 = aweme2.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        pairArr2[1] = TuplesKt.to("search_result_id", aid2);
                        String aid3 = aweme2.getAid();
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        pairArr2[2] = TuplesKt.to("list_item_id", aid3);
                        pairArr2[3] = TuplesKt.to("is_fullscreen", "0");
                        if (itemMobParam2 == null || (str5 = itemMobParam2.LJFF) == null) {
                            str5 = "";
                        }
                        pairArr2[4] = TuplesKt.to("search_keyword", str5);
                        pairArr2[5] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
                        if (itemMobParam2 == null || (str6 = itemMobParam2.LJII) == null) {
                            str6 = "general_search";
                        }
                        pairArr2[6] = TuplesKt.to("enter_from", str6);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                        SearchExtraStruct searchExtraStruct2 = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct2 != null && (searchAnchorStruct3 = searchExtraStruct2.getSearchAnchorStruct()) != null && (anchorInfo3 = searchAnchorStruct3.getAnchorInfo()) != null) {
                            poiBackendType = anchorInfo3.getPoiBackendType();
                        } else {
                            poiBackendType = null;
                        }
                        SearchExtraStruct searchExtraStruct3 = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct3 != null && (searchAnchorStruct2 = searchExtraStruct3.getSearchAnchorStruct()) != null && (anchorInfo2 = searchAnchorStruct2.getAnchorInfo()) != null) {
                            poiDeviceSamecity = anchorInfo2.getPoiDeviceSamecity();
                        } else {
                            poiDeviceSamecity = null;
                        }
                        LifeAnchorEntranceShowMobEvent lifeAnchorEntranceShowMobEvent = new LifeAnchorEntranceShowMobEvent();
                        if (itemMobParam2 != null && (str7 = itemMobParam2.LJII) != null) {
                            str8 = str7;
                        }
                        lifeAnchorEntranceShowMobEvent.LJJIJIIJI(str8);
                        AnchorInfo anchorInfo6 = aweme2.getAnchorInfo();
                        if (anchorInfo6 != null) {
                            id2 = anchorInfo6.getId();
                        } else {
                            id2 = null;
                        }
                        lifeAnchorEntranceShowMobEvent.LJLJLJ(id2);
                        lifeAnchorEntranceShowMobEvent.LJJIJIL(aweme2.getAid());
                        lifeAnchorEntranceShowMobEvent.LJJIFFI(aweme2.getAuthorUid());
                        lifeAnchorEntranceShowMobEvent.LJJI("life_anchor_type", "poi");
                        if (itemMobParam2 != null && (logPbBean = itemMobParam2.LJIILL) != null) {
                            imprId2 = logPbBean.getImprId();
                        } else {
                            imprId2 = null;
                        }
                        lifeAnchorEntranceShowMobEvent.LJJLIIIJ(imprId2);
                        lifeAnchorEntranceShowMobEvent.LJL(mapMutableMapOf);
                        lifeAnchorEntranceShowMobEvent.LJJI("poi_backend_type", poiBackendType);
                        lifeAnchorEntranceShowMobEvent.LJJI("poi_device_samecity", String.valueOf(poiDeviceSamecity));
                        SearchExtraStruct searchExtraStruct4 = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct4 != null && (searchAnchorStruct = searchExtraStruct4.getSearchAnchorStruct()) != null && (anchorInfo = searchAnchorStruct.getAnchorInfo()) != null) {
                            poiId = anchorInfo.getPoiId();
                        } else {
                            poiId = null;
                        }
                        lifeAnchorEntranceShowMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                        lifeAnchorEntranceShowMobEvent.LJJJLZIJ("click_search_anchor");
                        lifeAnchorEntranceShowMobEvent.post();
                    }
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                public final void LJII() throws JSONException {
                    SearchAnchorStruct searchAnchorStruct;
                    SearchAnchorInfo anchorInfo;
                    String str;
                    String strRelease;
                    Context context;
                    String aid;
                    User author;
                    String uid;
                    String str2;
                    SearchAnchorStruct searchAnchorStruct2;
                    SearchAnchorInfo anchorInfo2;
                    String strInvoke;
                    String str3;
                    String str4;
                    int i;
                    SearchAnchorStruct searchAnchorStruct3;
                    SearchAnchorInfo anchorInfo3;
                    Function1<? super Aweme, String> function1;
                    LJFF();
                    Aweme aweme2 = this.LIZIZ;
                    if (aweme2 != null) {
                        String str5 = "general_search";
                        String str6 = "";
                        SearchExtraStruct searchExtraStruct = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null && (anchorInfo = searchAnchorStruct.getAnchorInfo()) != null) {
                            ItemMobParam itemMobParam = this.LIZJ;
                            if (itemMobParam != null) {
                                itemMobParam.LJIL = new ALambdaS893S0100000_9(aweme2, 139);
                            }
                            JSONObject jSONObject = new JSONObject();
                            String aid2 = null;
                            if (itemMobParam != null) {
                                try {
                                    str = itemMobParam.LJIIL;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.com3.poi129", "con6poiseap", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            } else {
                                str = null;
                            }
                            jSONObject.put("search_id", str);
                            if (itemMobParam == null || (function1 = itemMobParam.LJIL) == null || (strInvoke = function1.invoke(aweme2)) == null) {
                                strInvoke = "";
                            }
                            jSONObject.put("search_result_id", strInvoke);
                            jSONObject.put("enter_method", "click_search_anchor");
                            if (itemMobParam == null || (str3 = itemMobParam.LJII) == null) {
                                str3 = "general_search";
                            }
                            jSONObject.put("enter_from", str3);
                            if (itemMobParam != null) {
                                str4 = itemMobParam.LJFF;
                            } else {
                                str4 = null;
                            }
                            jSONObject.put("search_keyword", str4);
                            jSONObject.put("search_style", LiveAudienceAvatarConfig.DEFAULT);
                            jSONObject.put("is_fullscreen", "0");
                            SearchExtraStruct searchExtraStruct2 = aweme2.getSearchExtraStruct();
                            if (searchExtraStruct2 != null && (searchAnchorStruct3 = searchExtraStruct2.getSearchAnchorStruct()) != null && (anchorInfo3 = searchAnchorStruct3.getAnchorInfo()) != null && anchorInfo3.getHasDeliveryProduct()) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            jSONObject.put("has_delivery", i);
                            String poiId = anchorInfo.getPoiId();
                            SearchExtraStruct searchExtraStruct3 = aweme2.getSearchExtraStruct();
                            if (searchExtraStruct3 != null && (searchAnchorStruct2 = searchExtraStruct3.getSearchAnchorStruct()) != null && (anchorInfo2 = searchAnchorStruct2.getAnchorInfo()) != null) {
                                strRelease = anchorInfo2.getPoiUrl();
                            } else {
                                strRelease = null;
                            }
                            if (TextUtils.isEmpty(strRelease)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("//poi/detail/");
                                sb.append(poiId);
                                strRelease = StringBuilderCache.release(sb);
                            }
                            View view = this.LJFF;
                            if (view != null) {
                                context = view.getContext();
                            } else {
                                context = null;
                            }
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, strRelease);
                            smartRouteBuildRoute.withParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            ItemMobParam itemMobParam2 = this.LIZJ;
                            if (itemMobParam2 != null && (str2 = itemMobParam2.LJII) != null) {
                                str5 = str2;
                            }
                            smartRouteBuildRoute.withParam("enter_from", str5);
                            smartRouteBuildRoute.withParam("enter_method", "click_label");
                            Aweme aweme3 = this.LIZIZ;
                            if (aweme3 != null && (author = aweme3.getAuthor()) != null && (uid = author.getUid()) != null) {
                                str6 = uid;
                            }
                            smartRouteBuildRoute.withParam("author_id", str6);
                            Aweme aweme4 = this.LIZIZ;
                            if (aweme4 != null) {
                                aid = aweme4.getAid();
                            } else {
                                aid = null;
                            }
                            smartRouteBuildRoute.withParam("group_id", aid);
                            Aweme aweme5 = this.LIZIZ;
                            if (aweme5 != null) {
                                aid2 = aweme5.getAid();
                            }
                            smartRouteBuildRoute.withParam("item_id", aid2);
                            smartRouteBuildRoute.withParam("id", poiId);
                            smartRouteBuildRoute.withParam("track_enter_detail", 1);
                            smartRouteBuildRoute.open();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    new AbstractFeedTagLayout(itemView) { // from class: X.0Y1e
                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                        public final void LIZJ() {
                        }

                        @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                        public final void LIZLLL() {
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(itemView);
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                        }
                    };
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                public final void LIZIZ(Aweme aweme2) {
                    String poiName;
                    SearchAnchorStruct searchAnchorStruct;
                    SearchAnchorInfo anchorInfo;
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f085602);
                    lightenImageRequestBuilderLoad.callerId("PoiWeakStyleFeedTagLayout");
                    lightenImageRequestBuilderLoad.into(this.LJ);
                    lightenImageRequestBuilderLoad.display();
                    DmtTextView dmtTextView = this.LIZLLL;
                    if (dmtTextView != null) {
                        SearchExtraStruct searchExtraStruct = aweme2.getSearchExtraStruct();
                        if (searchExtraStruct != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null && (anchorInfo = searchAnchorStruct.getAnchorInfo()) != null) {
                            poiName = anchorInfo.getPoiName();
                        } else {
                            poiName = null;
                        }
                        dmtTextView.setText(poiName);
                    }
                }

                @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout
                public final boolean LJ(Aweme aweme2) {
                    String anchorType;
                    SearchExtraStruct searchExtraStruct;
                    SearchAnchorStruct searchAnchorStruct;
                    SearchAnchorInfo anchorInfo;
                    SearchAnchorStruct searchAnchorStruct2;
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    SearchExtraStruct searchExtraStruct2 = aweme2.getSearchExtraStruct();
                    if (searchExtraStruct2 != null && (searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct()) != null) {
                        anchorType = searchAnchorStruct2.getAnchorType();
                    } else {
                        anchorType = null;
                    }
                    if (!Intrinsics.areEqual(anchorType, "aweme_poi_anchor") || (searchExtraStruct = aweme2.getSearchExtraStruct()) == null || (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) == null || (anchorInfo = searchAnchorStruct.getAnchorInfo()) == null || anchorInfo.getSearchStyle() != 0 || !C0Y1D.LIZ) {
                        return false;
                    }
                    return true;
                }
            };
            this.LIZ.put("PoiWeakStyleFeedTagLayout", abstractC871630Y1e);
            return abstractC871630Y1e;
        }
        return abstractFeedTagLayout;
    }
}
