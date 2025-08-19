package X;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdEcomSceneIdExperiment;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C875420YFt extends SearchBaseLiveViewHolder implements InterfaceC877010YLw, InterfaceC872890Y6a {
    public static final /* synthetic */ int x = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> f2567m;
    public final Lazy n;
    public AwemeRawAd o;
    public SearchAggregateCommodity p;
    public List<SearchCommodityAdGoodsInfo> q;
    public long r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Function2<SearchCommodityAdGoodsInfo, Integer, Unit> f2568t;
    public final Function1<Integer, Unit> u;
    public final Function1<Integer, Unit> v;
    public final C875310YFi w;

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return null;
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String string;
        C0YG3 c0yg3LLLLLZL;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C0YG4.LJIIJ(this.k, "show", "", true, 0L, null, 112);
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        itemMobParamLJJJIL.LJJLJ = btmSDK.createReportParams("c88580.d35610", pageFinderVia);
        Context context = getContext();
        ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
        AwemeRawAd awemeRawAd = this.o;
        Long lLJFF = C0YG4.LJFF(this.k);
        if (lLJFF != null) {
            string = lLJFF.toString();
        } else {
            string = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.logSearchResultShowOuter(context, itemMobParamLJJJIL2, awemeRawAd, string);
        }
        this.r = System.currentTimeMillis();
    }

    @Override // X.InterfaceC877010YLw
    public final void LJLZ(String type, int i, SearchAggregateCommodity searchAggregateCommodity) {
        boolean z;
        List<VideoTag> videoTags;
        VideoTag videoTag;
        String title;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        this.p = searchAggregateCommodity;
        this.o = AwemeRawAdExtensions.LIZIZ(searchAggregateCommodity.getAweme());
        SearchLiveView searchLiveViewV2 = v2();
        ViewGroup.LayoutParams layoutParams = searchLiveViewV2.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int screenWidth = (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 16.0f));
            marginLayoutParams.width = screenWidth;
            marginLayoutParams.height = (screenWidth * 330) / 343;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchLiveViewV2, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS58S0100000_21(this, 20));
        List<SearchCommodityAdGoodsInfo> adGoodsList = searchAggregateCommodity.getAdGoodsList();
        this.q = adGoodsList;
        if (adGoodsList != null && !adGoodsList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object value = this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(8);
        } else {
            Object value2 = this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(0);
            setData(this.q);
            Object value3 = this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((RecyclerView) value3).setAdapter(this.w);
        }
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
        Aweme aweme = searchAggregateCommodity.getAweme();
        if (aweme != null) {
            u2(aweme);
        }
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o7a);
            if (textView != null) {
                Video video = aweme2.getVideo();
                if (video != null && (videoTags = video.getVideoTags()) != null && (videoTag = (VideoTag) CollectionsKt___CollectionsKt.firstOrNull((List) videoTags)) != null && (title = videoTag.getTitle()) != null) {
                    textView.setText(getContext().getString(R.string.__res_0x7f118b63, title));
                } else {
                    textView.setText(getContext().getString(R.string.__res_0x7f117915));
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_o_res_0x7f0a6602);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 10, true, true, true, true);
            }
        }
    }

    public final void x2(int i, String str, String str2, String str3) {
        String aid;
        Integer numValueOf;
        String ecomSceneId;
        String ecomSceneId2;
        SearchData searchAdData;
        SearchData searchAdData2;
        Aweme aweme;
        IRoom liveRoom;
        long j;
        User author;
        Aweme aweme2;
        User author2;
        AwemeRawAd awemeRawAd;
        String ecomSceneId3;
        String ecomSceneId4;
        SearchData searchAdData3;
        SearchData searchAdData4;
        AwemeRawAd awemeRawAd2;
        String creativeIdStr;
        String logExtra;
        C878160YQh c878160YQhLIZ;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c878160YQhLIZ = iSearchBusinessServiceLIZIZ.LIZ()) != null) {
            c878160YQhLIZ.LIZ(LJJJIL());
        }
        Bundle bundle = new Bundle();
        Aweme aweme3 = this.k;
        String liveActionExtra = null;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        bundle.putString("live.intent.extra.ENTER_AWEME_ID", aid);
        HashMap map = new HashMap();
        AwemeRawAd awemeRawAd3 = this.o;
        if (awemeRawAd3 != null && awemeRawAd3.getCreativeIdStr() != null && (awemeRawAd2 = this.o) != null && awemeRawAd2.getLogExtra() != null) {
            AwemeRawAd awemeRawAd4 = this.o;
            String str4 = "";
            if (awemeRawAd4 == null || (creativeIdStr = awemeRawAd4.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            map.put("value", creativeIdStr);
            map.put("enter_from_merge", "ad_link_search");
            AwemeRawAd awemeRawAd5 = this.o;
            if (awemeRawAd5 != null && (logExtra = awemeRawAd5.getLogExtra()) != null) {
                str4 = logExtra;
            }
            map.put("log_extra", str4);
            map.put("is_other_channel", "effective_ad");
        }
        bundle.putString("source_btm_token", str3);
        bundle.putSerializable("live_effect_ad_log_extra_map", map);
        bundle.putBoolean("enter_from_effect_ad", true);
        AwemeRawAd awemeRawAd6 = this.o;
        if (awemeRawAd6 != null) {
            numValueOf = Integer.valueOf(awemeRawAd6.getLiveAdType());
        } else {
            numValueOf = null;
        }
        bundle.putString("live_ad_type", String.valueOf(numValueOf));
        bundle.putLong("anchor_id", C0YG4.LJ(this.k));
        bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZJ(getContext(), LJJJIL(), this.o)));
        bundle.putString("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZ(getContext(), LJJJIL(), this.o)));
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Bundle bundle2 = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("product_id", str);
            jSONObject.put("pop_goods_detail", 1);
            jSONObject.put("should_show_panel", 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ecom_group_type", "live");
            jSONObject2.put("ecom_entrance_form", "search_live_card");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("outer_and_entrance_info_params", jSONObject2);
            jSONObject.put("tracker_params", jSONObject3);
            if (SearchAdEcomSceneIdExperiment.LIZ()) {
                JSONObject jSONObject4 = new JSONObject();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.k);
                if (awemeRawAdLIZIZ != null && (searchAdData4 = awemeRawAdLIZIZ.getSearchAdData()) != null) {
                    ecomSceneId3 = searchAdData4.getEcomSceneId();
                } else {
                    ecomSceneId3 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(ecomSceneId3)) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.k);
                    if (awemeRawAdLIZIZ2 != null && (searchAdData3 = awemeRawAdLIZIZ2.getSearchAdData()) != null) {
                        ecomSceneId4 = searchAdData3.getEcomSceneId();
                    } else {
                        ecomSceneId4 = null;
                    }
                    jSONObject4.put("ecom_scene_id", ecomSceneId4);
                }
                jSONObject.put("multi_room_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
            }
            bundle2.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            bundle2.putString("pop_type", "ecom_list_panel");
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        } else if (SearchAdEcomSceneIdExperiment.LIZ()) {
            Bundle bundle3 = new Bundle();
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.k);
            if (awemeRawAdLIZIZ3 != null && (searchAdData2 = awemeRawAdLIZIZ3.getSearchAdData()) != null) {
                ecomSceneId = searchAdData2.getEcomSceneId();
            } else {
                ecomSceneId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(ecomSceneId)) {
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.k);
                if (awemeRawAdLIZIZ4 != null && (searchAdData = awemeRawAdLIZIZ4.getSearchAdData()) != null) {
                    ecomSceneId2 = searchAdData.getEcomSceneId();
                } else {
                    ecomSceneId2 = null;
                }
                jSONObject6.put("ecom_scene_id", ecomSceneId2);
            }
            jSONObject5.put("multi_room_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
            bundle3.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
        }
        C19GM c19gm = C928880aAd.LIZ;
        long roomId = 0;
        if (c19gm.LIZIZ() != null) {
            AwemeRawAd awemeRawAd7 = this.o;
            if (awemeRawAd7 != null) {
                liveActionExtra = awemeRawAd7.getLiveActionExtra();
            }
            Aweme aweme4 = this.k;
            if (aweme4 != null && aweme4.getAuthor() != null && (aweme2 = this.k) != null && (author2 = aweme2.getAuthor()) != null && author2.isLive() && !TextUtils.isEmpty(liveActionExtra) && (awemeRawAd = this.o) != null) {
                awemeRawAd.setAcitonExtra(liveActionExtra);
            }
            InterfaceC927250a80 interfaceC927250a80LIZIZ = c19gm.LIZIZ();
            if (interfaceC927250a80LIZIZ != null) {
                Aweme aweme5 = this.k;
                if (aweme5 != null && (author = aweme5.getAuthor()) != null) {
                    j = author.roomId;
                } else {
                    j = 0;
                }
                interfaceC927250a80LIZIZ.putFeedRawAdStr(j, GsonUtil.toJson(AwemeRawAdExtensions.LIZIZ(this.k)));
            }
        }
        C875480YFz.LIZ(bundle, this.k);
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        Context context = getContext();
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (aweme = searchAggregateCommodity.getAweme()) != null && (liveRoom = aweme.getLiveRoom()) != null) {
            roomId = liveRoom.getRoomId();
        }
        C923160a1P c923160a1P = new C923160a1P(context, roomId);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "ad_feedslive_search";
        abstractC922680a0d.LJFF = "live_cell";
        abstractC922680a0d.LJI = C1176270gbe.LJIILL;
        abstractC922680a0d.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
        C0YG4.LJIIIZ(this.k, "click", str2, i, System.currentTimeMillis() - this.r, 192);
        C0YG4.LJIIIZ(this.k, "live_click_source", null, i, System.currentTimeMillis() - this.r, 196);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0YFi] */
    public C875420YFt(View itemView, Function2 function2, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var) {
        new C875440YFv(playVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        super(itemView, provider, playVideoObserver, a0Var);
        this.f2567m = function2;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 400));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 221));
        this.f2568t = new ALambdaS597S0200000_21(this, itemView, 2);
        this.u = new ALambdaS905S0100000_21(this, 31);
        this.v = new ALambdaS905S0100000_21(this, 32);
        this.w = new BaseAdapter<SearchCommodityAdGoodsInfo>() { // from class: X.0YFi
            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C875290YFg c875290YFg;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if ((viewHolder instanceof C875290YFg) && (c875290YFg = (C875290YFg) viewHolder) != null) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    c875290YFg.s2((SearchCommodityAdGoodsInfo) obj, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C875290YFg.q;
                C875420YFt c875420YFt = this.x;
                C875290YFg c875290YFgLIZ = C875300YFh.LIZ(parent, c875420YFt.f2568t, 2, c875420YFt.u, c875420YFt.v);
                c875290YFgLIZ.p = this.mItems.size();
                return c875290YFgLIZ;
            }
        };
        this.i = C0Y9Q.LIZ(new ALambdaS244S0300000_21(this, provider, playVideoObserver, 0));
        C0YN2.LJIIJ(v2(), 16, true, true, true, true);
        C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 16, true, true, true, true);
        w2().getLiveCore();
    }
}
