package X;

import Y.ACListenerS58S0100000_21;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchCommodityLiveViewHolder;
import com.ss.android.ugc.aweme.discover.model.CommodityJumpParams;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.EcomSearchContentClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MuteIconShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875110YEo extends BaseSearchCommodityLiveViewHolder {
    public static final /* synthetic */ int A = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> n;
    public final String o;
    public SearchAggregateCommodity p;
    public SearchUser q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2562t;
    public View u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public C875170YEu y;
    public final LinearLayout z;

    public C875110YEo() {
        throw null;
    }

    public final ImageView C2() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final String A2() throws JSONException {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme liveInfo;
        String strInvoke;
        Aweme liveInfo2;
        Aweme liveInfo3;
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        String groupId = null;
        if (searchAggregateCommodity != null) {
            awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd != null) {
            strInvoke = itemMobParamLJJJIL.LJJLIIIJJIZ;
        } else {
            SearchUser searchUser = this.q;
            if (searchUser != null && (liveInfo2 = searchUser.getLiveInfo()) != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveInfo2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            if (awemeRawAdLIZIZ != null) {
                strInvoke = itemMobParamLJJJIL.LJJLIIIJJIZ;
            } else {
                Function1<? super Aweme, String> function1 = itemMobParamLJJJIL.LJIL;
                SearchUser searchUser2 = this.q;
                if (searchUser2 != null) {
                    liveInfo = searchUser2.getLiveInfo();
                } else {
                    liveInfo = null;
                }
                strInvoke = function1.invoke(liveInfo);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("search_id", itemMobParamLJJJIL.LJIIL);
            jSONObject.putOpt("search_result_id", strInvoke);
            SearchUser searchUser3 = this.q;
            if (searchUser3 != null && (liveInfo3 = searchUser3.getLiveInfo()) != null) {
                groupId = liveInfo3.getGroupId();
            }
            jSONObject.putOpt("list_item_id", groupId);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.com.l.sea434", "gecseacon2seap", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final SearchResultClickMobEvent D2(String str) {
        String str2 = null;
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
        C875170YEu c875170YEu = this.y;
        if (c875170YEu != null) {
            str2 = c875170YEu.LIZ;
        }
        if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
            searchResultClickMobEvent.LJJI("aladdin_button_type", str);
        } else {
            searchResultClickMobEvent.LJZI(str);
        }
        x2(searchResultClickMobEvent);
        return searchResultClickMobEvent;
    }

    public final void G2(boolean z) {
        SearchUser searchUser;
        Aweme liveInfo;
        if (z && (searchUser = this.q) != null && (liveInfo = searchUser.getLiveInfo()) != null && liveInfo.getMuteSwitch() == 2) {
            Object value = this.x.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(0);
            if (w2().getLiveCore().getMute()) {
                C2().setImageResource(R.drawable.__res_0x7f0856f2);
            } else {
                C2().setImageResource(R.drawable.__res_0x7f0856f1);
            }
            MuteIconShowMobEvent muteIconShowMobEvent = new MuteIconShowMobEvent();
            x2(muteIconShowMobEvent);
            muteIconShowMobEvent.post();
            return;
        }
        Object value2 = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
    }

    public final void x2(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
        String string;
        String groupId;
        SearchUser searchUser;
        String str;
        Aweme liveInfo;
        String strInvoke;
        Aweme liveInfo2;
        String str2;
        Aweme liveInfo3;
        SearchUser searchUser2 = this.q;
        Aweme liveInfo4 = null;
        if (searchUser2 != null && (liveInfo3 = searchUser2.getLiveInfo()) != null) {
            groupId = liveInfo3.getGroupId();
            Room roomLIZ = AwemeUtilsKt.LIZ(liveInfo3);
            if (roomLIZ != null) {
                string = Long.valueOf(roomLIZ.getId()).toString();
            } else {
                string = null;
            }
        } else {
            string = null;
            groupId = null;
        }
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if ((searchAggregateCommodity != null && searchAggregateCommodity.getAwemeRawAd() != null) || ((searchUser = this.q) != null && (liveInfo = searchUser.getLiveInfo()) != null && AwemeRawAdExtensions.LIZIZ(liveInfo) != null)) {
            str = "live_ad";
        } else {
            str = "live";
        }
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null && searchAggregateCommodity2.getAwemeRawAd() != null) {
            strInvoke = itemMobParamLJJJIL.LJJLIIIJJIZ;
        } else {
            SearchUser searchUser3 = this.q;
            if (searchUser3 != null && (liveInfo2 = searchUser3.getLiveInfo()) != null && AwemeRawAdExtensions.LIZIZ(liveInfo2) != null) {
                strInvoke = itemMobParamLJJJIL.LJJLIIIJJIZ;
            } else {
                Function1<? super Aweme, String> function1 = itemMobParamLJJJIL.LJIL;
                SearchUser searchUser4 = this.q;
                if (searchUser4 != null) {
                    liveInfo4 = searchUser4.getLiveInfo();
                }
                strInvoke = function1.invoke(liveInfo4);
            }
        }
        Integer num = itemMobParamLJJJIL.LJJLIIIJLLLLLLLZ;
        if (num != null && num.intValue() == 290) {
            baseSearchResultMobEvent.LIZLLL("from_engine", ProfileManager.VERSION);
        }
        baseSearchResultMobEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        baseSearchResultMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
        baseSearchResultMobEvent.LJLI(strInvoke);
        baseSearchResultMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
        baseSearchResultMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
        this.itemView.getContext();
        baseSearchResultMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
        C875170YEu c875170YEu = this.y;
        if (c875170YEu != null && (str2 = c875170YEu.LIZ) != null) {
            baseSearchResultMobEvent.LJLLI(str2);
        }
        baseSearchResultMobEvent.LJZ(itemMobParamLJJJIL.LJJIIZI);
        baseSearchResultMobEvent.LJLLJ(str);
        baseSearchResultMobEvent.LJLLILLLL(groupId);
        baseSearchResultMobEvent.LJJLIIIJJIZ(string);
        baseSearchResultMobEvent.LJLL(ProfileManager.VERSION);
        baseSearchResultMobEvent.LJZ(itemMobParamLJJJIL.LJJIIZI);
        baseSearchResultMobEvent.LJLZ(itemMobParamLJJJIL.LJJLIIIIJ);
        baseSearchResultMobEvent.LJLILLLLZI(itemMobParamLJJJIL.LJJLIIIJL);
        baseSearchResultMobEvent.LJLIIL(itemMobParamLJJJIL.LJJLIIIJJIZ);
    }

    public final void z2(int i, SearchCommodityAwemeExtra searchCommodityAwemeExtra) {
        PageFinder pageFinderVia;
        String productId;
        PageFinder pageFinderVia2;
        Set<Map.Entry<String, Object>> setEntrySet;
        Set<Map.Entry<String, Object>> setEntrySet2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c3265.d90895_i");
        sb.append(LJJJIL().LJIIZILJ + 1);
        sb.append("_i");
        sb.append(i + 1);
        String strRelease = StringBuilderCache.release(sb);
        F2("shop_window_live_commodity_card", searchCommodityAwemeExtra, strRelease);
        SearchResultClickMobEvent searchResultClickMobEventD2 = D2("click_live_goods");
        searchResultClickMobEventD2.LJJI("click_goods_rank", String.valueOf(i));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(this.o)) {
            pageFinderVia = PageFinder.via(this.o);
        } else {
            pageFinderVia = PageFinder.via(this.itemView);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(strRelease, pageFinderVia);
        if (mapCreateReportParams != null && (setEntrySet2 = mapCreateReportParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchResultClickMobEventD2.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        searchResultClickMobEventD2.post();
        EcomSearchContentClickMobEvent ecomSearchContentClickMobEvent = new EcomSearchContentClickMobEvent();
        ecomSearchContentClickMobEvent.LJJI("EVENT_ORIGIN_FEATURE", "TEMAI");
        this.itemView.getContext();
        ItemMobParam itemMobParam = LJJJIL();
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        ecomSearchContentClickMobEvent.LJJIJIIJI(itemMobParam.LJII);
        if (searchCommodityAwemeExtra != null) {
            productId = searchCommodityAwemeExtra.getProductId();
        } else {
            productId = null;
        }
        ecomSearchContentClickMobEvent.LJJI("commodity_id", productId);
        ecomSearchContentClickMobEvent.LJJI("ecom_entrance_form", "shop_live_product");
        ecomSearchContentClickMobEvent.LJJI("source_method", "shop_live_product");
        ecomSearchContentClickMobEvent.LJJZZIII(A2());
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        if (StringExtKt.isNotNullOrEmpty(this.o)) {
            pageFinderVia2 = PageFinder.via(this.o);
        } else {
            pageFinderVia2 = PageFinder.via(this.itemView);
        }
        Intrinsics.checkNotNull(pageFinderVia2);
        Map<String, Object> mapCreateReportParams2 = btmSDK2.createReportParams(strRelease, pageFinderVia2);
        if (mapCreateReportParams2 != null && (setEntrySet = mapCreateReportParams2.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                ecomSearchContentClickMobEvent.LJJI((String) entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        ecomSearchContentClickMobEvent.post();
    }

    public final void F2(String str, SearchCommodityAwemeExtra searchCommodityAwemeExtra, String str2) {
        String str3;
        EcomInfo eComInfo;
        SearchUser searchUser;
        EcomInfo eComInfo2;
        Aweme liveInfo;
        String productId;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        String productId2 = null;
        if (searchAggregateCommodity != null) {
            searchAggregateCommodity.setButtonType(str);
            CommodityJumpParams commodityJumpParams = new CommodityJumpParams();
            LJJJIL();
            SearchUser searchUser2 = this.q;
            if (searchUser2 != null) {
                liveInfo = searchUser2.getLiveInfo();
            } else {
                liveInfo = null;
            }
            commodityJumpParams.LJFF(liveInfo);
            if (searchCommodityAwemeExtra != null) {
                productId = searchCommodityAwemeExtra.getProductId();
            } else {
                productId = null;
            }
            commodityJumpParams.LJII(productId);
            commodityJumpParams.LJI(str2);
            searchAggregateCommodity.setCommodityJumpParams(commodityJumpParams);
            Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.n;
            if (function2 != null) {
                function2.invoke(searchAggregateCommodity, this);
            }
        }
        String str4 = "live";
        Pair[] pairArr = new Pair[1];
        SearchUser searchUser3 = this.q;
        if (searchUser3 != null && (eComInfo = searchUser3.getEComInfo()) != null && eComInfo.getShopType() == 4 && (searchUser = this.q) != null && (eComInfo2 = searchUser.getEComInfo()) != null && eComInfo2.getUserIdentity() == 1) {
            str3 = "shop_card";
        } else {
            str3 = "window_card";
        }
        pairArr[0] = TuplesKt.to("doc_type_nature", str3);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (Intrinsics.areEqual(str, "shop_window_live_commodity_card")) {
            if (searchCommodityAwemeExtra != null) {
                productId2 = searchCommodityAwemeExtra.getProductId();
            }
            mapHashMapOf.put("product_id", String.valueOf(productId2));
            str4 = "button";
        } else {
            C0YG4.LJIIJ(this.k, "live_click_source", "live", true, 0L, mapHashMapOf, 80);
        }
        C0YG4.LJIIJ(this.k, "click", str4, true, 0L, mapHashMapOf, 80);
    }

    public C875110YEo(View itemView, Function2 function2, InterfaceC872300Y3t provider, final C0Y11 playVideoObserver, a0 a0Var, float f, String str) {
        new C0Y11(playVideoObserver) { // from class: X.0YEp
            public final C0Y11 a;

            @Override // X.C0Y11
            public final void jb() {
                this.a.jb();
            }

            @Override // X.C0Y11
            public final void IU(Aweme aweme) {
                this.a.IU(aweme);
            }

            {
                Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
                this.a = playVideoObserver;
            }
        };
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        super(itemView, provider, playVideoObserver, a0Var, Boolean.FALSE);
        this.n = function2;
        this.o = str;
        this.f2562t = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 32));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 33));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 404));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 285));
        this.x = lazy;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4jm_res_0x7f0ac62d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.z = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        w2().getLiveCore();
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YEV
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                SearchMediaCenter.LIZ.LJIILJJIL(this.a.w2().getLiveCore());
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                AwemeRawAd awemeRawAdLIZIZ;
                String uid;
                Aweme liveInfo;
                User author;
                Aweme liveInfo2;
                User author2;
                Aweme liveInfo3;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchMediaCenter.LIZ.LJIJ(this.a.w2().getLiveCore());
                C875110YEo c875110YEo = this.a;
                if (c875110YEo.r) {
                    c875110YEo.r = false;
                    IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                    SearchUser searchUser = this.a.q;
                    Long lValueOf = null;
                    if (searchUser != null && (liveInfo3 = searchUser.getLiveInfo()) != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveInfo3);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "break", null);
                    c19818112ZcLJ.LIZLLL("live", "refer");
                    SearchUser searchUser2 = this.a.q;
                    if (searchUser2 != null && (liveInfo2 = searchUser2.getLiveInfo()) != null && (author2 = liveInfo2.getAuthor()) != null) {
                        uid = author2.getUid();
                    } else {
                        uid = null;
                    }
                    c19818112ZcLJ.LIZJ(uid, "anchor_id");
                    SearchUser searchUser3 = this.a.q;
                    if (searchUser3 != null && (liveInfo = searchUser3.getLiveInfo()) != null && (author = liveInfo.getAuthor()) != null) {
                        lValueOf = Long.valueOf(author.roomId);
                    }
                    c19818112ZcLJ.LIZJ(lValueOf, "room_id");
                    c19818112ZcLJ.LIZJ(Long.valueOf(System.currentTimeMillis() - this.a.s), "duration");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        });
        if (f > 0.0f) {
            itemView.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f)));
            itemView.setClipToOutline(true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS58S0100000_21(this, 24));
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS58S0100000_21(this, 25));
    }
}
