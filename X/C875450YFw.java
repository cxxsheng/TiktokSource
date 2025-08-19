package X;

import Y.ACListenerS34S0200000_21;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C875450YFw extends SearchBaseLiveViewHolder implements InterfaceC877010YLw, InterfaceC872890Y6a {
    public static final /* synthetic */ int x = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> f2569m;
    public final InterfaceC872300Y3t n;
    public final Lazy o;
    public final TextView p;
    public AwemeRawAd q;
    public SearchAggregateCommodity r;
    public List<SearchCommodityAdGoodsInfo> s;

    /* renamed from: t, reason: collision with root package name */
    public final C0YC1 f2570t;
    public final Lazy u;
    public final Function2<SearchCommodityAdGoodsInfo, Integer, Unit> v;
    public final C875330YFk w;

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

    public InterfaceC872300Y3t z2() {
        return this.n;
    }

    public final void D2(boolean z) {
        String str;
        UrlModel trackUrlList;
        AwemeRawAd awemeRawAd = this.q;
        if (awemeRawAd != null) {
            ISendTrackService.LIZ.getClass();
            ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
            if (z) {
                str = "click";
                trackUrlList = awemeRawAd.getClickTrackUrlList();
            } else {
                str = "show";
                trackUrlList = awemeRawAd.getTrackUrlList();
            }
            iSendTrackServiceLIZ.LIZ(str, trackUrlList, awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        A2(0, "show", UGCMonitor.TYPE_VIDEO, true);
        A2(0, "othershow", "title_tag", false);
        D2(false);
        List<SearchCommodityAdGoodsInfo> list = this.s;
        if (list != null && !list.isEmpty()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = getContext();
            AwemeRawAd awemeRawAd = this.q;
            String logExtra = null;
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            AwemeRawAd awemeRawAd2 = this.q;
            if (awemeRawAd2 != null) {
                logExtra = awemeRawAd2.getLogExtra();
            }
            iFeedRawAdLogServiceLJLLI.LJJJJL(context, creativeIdStr, "product_detail", logExtra);
        }
    }

    public final void x2(String str) {
        String aid;
        Integer numValueOf;
        Aweme aweme;
        IRoom liveRoom;
        long j;
        User author;
        Aweme aweme2;
        User author2;
        AwemeRawAd awemeRawAd;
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
        AwemeRawAd awemeRawAd3 = this.q;
        if (awemeRawAd3 != null && awemeRawAd3.getCreativeIdStr() != null && (awemeRawAd2 = this.q) != null && awemeRawAd2.getLogExtra() != null) {
            AwemeRawAd awemeRawAd4 = this.q;
            String str2 = "";
            if (awemeRawAd4 == null || (creativeIdStr = awemeRawAd4.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            map.put("value", creativeIdStr);
            map.put("enter_from_merge", "ad_link_search");
            AwemeRawAd awemeRawAd5 = this.q;
            if (awemeRawAd5 != null && (logExtra = awemeRawAd5.getLogExtra()) != null) {
                str2 = logExtra;
            }
            map.put("log_extra", str2);
            map.put("is_other_channel", "effective_ad");
        }
        bundle.putSerializable("live_effect_ad_log_extra_map", map);
        bundle.putBoolean("enter_from_effect_ad", true);
        AwemeRawAd awemeRawAd6 = this.q;
        if (awemeRawAd6 != null) {
            numValueOf = Integer.valueOf(awemeRawAd6.getLiveAdType());
        } else {
            numValueOf = null;
        }
        bundle.putString("live_ad_type", String.valueOf(numValueOf));
        bundle.putLong("anchor_id", C0YG4.LJ(this.k));
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Bundle bundle2 = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("product_id", str);
            jSONObject.put("pop_goods_detail", 0);
            jSONObject.put("should_not_show_panel", 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ecom_group_type", "live");
            jSONObject2.put("ecom_entrance_form", "search_live_card");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("outer_and_entrance_info_params", jSONObject2);
            jSONObject.put("tracker_params", jSONObject3);
            bundle2.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            bundle2.putString("pop_type", "ecom_list_panel");
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        }
        C19GM c19gm = C928880aAd.LIZ;
        long roomId = 0;
        if (c19gm.LIZIZ() != null) {
            AwemeRawAd awemeRawAd7 = this.q;
            if (awemeRawAd7 != null) {
                liveActionExtra = awemeRawAd7.getLiveActionExtra();
            }
            Aweme aweme4 = this.k;
            if (aweme4 != null && aweme4.getAuthor() != null && (aweme2 = this.k) != null && (author2 = aweme2.getAuthor()) != null && author2.isLive() && !TextUtils.isEmpty(liveActionExtra) && (awemeRawAd = this.q) != null) {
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
        SearchAggregateCommodity searchAggregateCommodity = this.r;
        if (searchAggregateCommodity != null && (aweme = searchAggregateCommodity.getAweme()) != null && (liveRoom = aweme.getLiveRoom()) != null) {
            roomId = liveRoom.getRoomId();
        }
        C923160a1P c923160a1P = new C923160a1P(context, roomId);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "search_result";
        abstractC922680a0d.LJFF = "live_cell";
        abstractC922680a0d.LJI = C1176270gbe.LJIILL;
        abstractC922680a0d.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
    }

    @Override // X.InterfaceC877010YLw
    public final void LJLZ(String type, int i, SearchAggregateCommodity searchAggregateCommodity) {
        boolean z;
        AwemeRawAd awemeRawAd;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        this.r = searchAggregateCommodity;
        this.q = AwemeRawAdExtensions.LIZIZ(searchAggregateCommodity.getAweme());
        SearchLiveView searchLiveViewV2 = v2();
        ViewGroup.LayoutParams layoutParams = searchLiveViewV2.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int screenWidth = (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 48.0f));
            marginLayoutParams.width = screenWidth;
            marginLayoutParams.height = (screenWidth * 436) / 327;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchLiveViewV2, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS41S0100000_3(this, 307));
        List<SearchCommodityAdGoodsInfo> adGoodsList = searchAggregateCommodity.getAdGoodsList();
        this.s = adGoodsList;
        if (adGoodsList != null && !adGoodsList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object value = this.u.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(8);
        } else {
            Object value2 = this.u.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(0);
            setData(this.s);
            Object value3 = this.u.getValue();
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
        w2().getLiveCore().setMute(C3245017o.LIZ(LJJJIL().LJII, true));
        SearchAggregateCommodity searchAggregateCommodity2 = this.r;
        if (searchAggregateCommodity2 != null && (awemeRawAd = searchAggregateCommodity2.getAwemeRawAd()) != null) {
            this.p.setText(awemeRawAd.getSubTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, new ACListenerS34S0200000_21(awemeRawAd, this, 21));
        }
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            this.f2570t.LIZ(aweme2);
        }
    }

    public final void A2(int i, String str, String str2, boolean z) {
        AwemeRawAd awemeRawAd = this.q;
        if (awemeRawAd != null) {
            String string = null;
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, str, null);
            if (z) {
                c19818112ZcLJ.LIZJ(C0YG4.LIZLLL(this.k), "anchor_id");
                Long lLJFF = C0YG4.LJFF(this.k);
                if (lLJFF != null) {
                    string = lLJFF.toString();
                }
                c19818112ZcLJ.LIZJ(string, "room_id");
            }
            if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                c19818112ZcLJ.LIZLLL(str2, "refer");
            }
            if (i > 0) {
                c19818112ZcLJ.LIZJ(Integer.valueOf(i), "index");
            }
            c19818112ZcLJ.LJIIIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0YFk] */
    public C875450YFw(View itemView, Function2 function2, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var) {
        new C875440YFv(playVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        super(itemView, provider, playVideoObserver, a0Var);
        this.f2569m = function2;
        this.n = provider;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 401));
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_w_res_0x7f0abe04);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.p = textView;
        this.f2570t = new C0YC1(itemView);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 231));
        this.v = new ALambdaS958S0100000_21(this, 7);
        this.w = new BaseAdapter<SearchCommodityAdGoodsInfo>() { // from class: X.0YFk
            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C875290YFg c875290YFg;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                boolean z = viewHolder instanceof C875290YFg;
                if (z) {
                    C875290YFg c875290YFg2 = (C875290YFg) viewHolder;
                    if (c875290YFg2 != null) {
                        c875290YFg2.t2(getItemCount());
                    }
                    if (z && (c875290YFg = (C875290YFg) viewHolder) != null) {
                        Object obj = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        c875290YFg.s2((SearchCommodityAdGoodsInfo) obj, i);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C875290YFg.q;
                return C875300YFh.LIZ(parent, this.x.v, 1, AFLambdaS379S0000000_21.get$arr$(18), AFLambdaS379S0000000_21.get$arr$(19));
            }
        };
        this.i = C0Y9Q.LIZ(new ALambdaS494S0200000_21(this, playVideoObserver, 9));
        C0YN2.LJIIJ(v2(), 4, true, true, false, false);
        C0YN2.LJIIJ(textView, 4, false, false, true, true);
        w2().getLiveCore();
    }
}
