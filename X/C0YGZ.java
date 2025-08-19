package X;

import Y.ACListenerS51S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.widget.AvatarImageWithVerifyAndLive2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.mob.ClickStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShowStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.widget.SearchFiveStarsView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.text.Format;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YGZ, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YGZ extends C0YJO implements InterfaceC872890Y6a, View.OnClickListener {
    public static final /* synthetic */ int H = 0;
    public AwemeRawAd A;
    public final Lazy B;
    public C0YU2 C;
    public final AvatarImageWithVerifyAndLive2 D;
    public final LiveCircleView E;
    public final TextView F;
    public final Lazy G;
    public final InterfaceC872300Y3t w;
    public final String x;
    public User y;
    public SearchUser z;

    private final Aweme L2() {
        return (Aweme) this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C0YG4.LJIIJ(L2(), "othershow", "shop", true, 0L, null, 112);
        ShowStoreEntranceMobEvent showStoreEntranceMobEvent = new ShowStoreEntranceMobEvent();
        J2(showStoreEntranceMobEvent);
        showStoreEntranceMobEvent.post();
    }

    private final void J2(StoreEntranceMobEvent<?> storeEntranceMobEvent) {
        String uid;
        EcomInfo eComInfo;
        User user;
        storeEntranceMobEvent.LJJJJIZL();
        storeEntranceMobEvent.LJJJJJL("shop");
        storeEntranceMobEvent.LJJI("search_type", "search_shop");
        Intrinsics.checkNotNull(storeEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
        SearchUser searchUser = this.z;
        String shopId = null;
        if (searchUser != null && (user = searchUser.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        storeEntranceMobEvent.LJJIFFI(uid);
        SearchUser searchUser2 = this.z;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null) {
            shopId = eComInfo.getShopId();
        }
        storeEntranceMobEvent.LJJI("shop_id", shopId);
        Intrinsics.checkNotNull(storeEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0YNF.LIZLLL(getContext()));
        sb.append("_shop_card_brand_ad");
        storeEntranceMobEvent.LJJJJI(StringBuilderCache.release(sb));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        AwemeRawAd awemeRawAd;
        String creativeIdStr;
        String logExtra;
        ViewEventTracker.onViewClick(view);
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (view != null && view.getId() == R.id.iv_avatar) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(this.itemView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            itemMobParamLJJJIL.LJJLJ = btmSDK.createReportParams("c88580.d383088", pageFinderVia);
            PageFinder pageFinderVia2 = PageFinder.via(this.itemView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            Integer numValueOf = null;
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c88580.d35610", pageFinderVia2, null);
            C20645015jh c20645015jhLLL = LiveOuterService.LLLLLLIL().LLL();
            User user = this.y;
            c20645015jhLLL.getClass();
            if (Live.showLive(user)) {
                Bundle bundle = new Bundle();
                bundle.putString("source_btm_token", strCreateJumpSourceBtmToken);
                bundle.putString("search_id", LJJJIL().LJIIL);
                bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZJ(getContext(), LJJJIL(), this.A)));
                HashMap map = new HashMap();
                AwemeRawAd awemeRawAd2 = this.A;
                String str = null;
                if (awemeRawAd2 != null && awemeRawAd2.getCreativeIdStr() != null && (awemeRawAd = this.A) != null && awemeRawAd.getLogExtra() != null) {
                    AwemeRawAd awemeRawAd3 = this.A;
                    String str2 = "";
                    if (awemeRawAd3 == null || (creativeIdStr = awemeRawAd3.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    map.put("value", creativeIdStr);
                    map.put("enter_from_merge", "ad_link_search");
                    AwemeRawAd awemeRawAd4 = this.A;
                    if (awemeRawAd4 != null && (logExtra = awemeRawAd4.getLogExtra()) != null) {
                        str2 = logExtra;
                    }
                    map.put("log_extra", str2);
                    map.put("is_other_channel", "effective_ad");
                }
                bundle.putSerializable("live_effect_ad_log_extra_map", map);
                bundle.putBoolean("enter_from_effect_ad", true);
                AwemeRawAd awemeRawAd5 = this.A;
                if (awemeRawAd5 != null) {
                    numValueOf = Integer.valueOf(awemeRawAd5.getLiveAdType());
                }
                bundle.putString("live_ad_type", String.valueOf(numValueOf));
                bundle.putString("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZ(getContext(), LJJJIL(), this.A)));
                C861610XkK.LIZ(bundle, this.A);
                C0YGW.LIZ(view.getContext(), this.y, "ad_feedslive_search", bundle);
                C0YG4.LJIIJ(L2(), "click", UGCMonitor.TYPE_PHOTO, true, 0L, null, 112);
                C0YG4.LJIIJ(L2(), "live_click_source", null, true, 0L, null, 116);
                Context context = getContext();
                ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
                AwemeRawAd awemeRawAd6 = this.A;
                User user2 = this.y;
                if (user2 != null) {
                    str = user2.roomIdStr;
                }
                C0YG4.LJIIJJI(context, itemMobParamLJJJIL2, awemeRawAd6, "click_photo", str);
                return;
            }
            K2(UGCMonitor.TYPE_PHOTO, strCreateJumpSourceBtmToken);
            return;
        }
        ItemMobParam itemMobParamLJJJIL3 = LJJJIL();
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        PageFinder pageFinderVia3 = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
        itemMobParamLJJJIL3.LJJLJ = btmSDK2.createReportParams("c88580.d868791", pageFinderVia3);
        PageFinder pageFinderVia4 = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia4, "via(...)");
        K2("shop", btmSDK2.createJumpSourceBtmToken("c88580.d868791", pageFinderVia4, null));
    }

    public final void K2(String str, String str2) {
        String str3;
        EcomInfo eComInfo;
        String schema;
        JSONObject jSONObjectConstructShopEntranceInfoParams;
        String uid;
        String logExtra;
        User user;
        C0YG3 c0yg3LLLLLZL;
        String str4 = str2;
        SearchUser searchUser = this.z;
        String str5 = null;
        if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && (schema = eComInfo.getSchema()) != null) {
            Uri uri = Uri.parse(schema);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0YNF.LIZLLL(getContext()));
            sb.append("_shop_card_brand_ad");
            String strValueOf = String.valueOf(UriUtilKt.LJ(uri, "entrance_location", StringBuilderCache.release(sb)));
            Context context = this.itemView.getContext();
            C1B0H c1b0h = new C1B0H(strValueOf);
            c1b0h.LIZIZ("previous_page", C0YNF.LJIIJJI(this.itemView.getContext()));
            c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZJ(getContext(), LJJJIL(), this.A)));
            JSONObject jSONObject = new JSONObject();
            Context context2 = getContext();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            AwemeRawAd awemeRawAd = this.A;
            Intrinsics.checkNotNullParameter(context2, "context");
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
                jSONObjectConstructShopEntranceInfoParams = c0yg3LLLLLZL.constructShopEntranceInfoParams(context2, itemMobParamLJJJIL, awemeRawAd);
            } else {
                jSONObjectConstructShopEntranceInfoParams = null;
            }
            Intrinsics.checkNotNull(jSONObjectConstructShopEntranceInfoParams);
            jSONObject.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectConstructShopEntranceInfoParams));
            c1b0h.LIZIZ("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (str4 == null) {
                str4 = "";
            }
            c1b0h.LIZIZ("source_btm_token", str4);
            c1b0h.LIZIZ("store_source_page", this.x);
            SearchUser searchUser2 = this.z;
            if (searchUser2 != null && (user = searchUser2.getUser()) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            c1b0h.LIZIZ("uid", uid);
            JSONObject jSONObject2 = new JSONObject();
            AwemeRawAd awemeRawAd2 = this.A;
            if (awemeRawAd2 != null) {
                logExtra = awemeRawAd2.getLogExtra();
            } else {
                logExtra = null;
            }
            jSONObject2.put("log_extra", logExtra);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C0YNF.LIZLLL(getContext()));
            sb2.append("_shop_card_brand_ad");
            jSONObject2.put("entrance_location", StringBuilderCache.release(sb2));
            c1b0h.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            c1b0h.LIZ(1, "is_from_ad");
            c1b0h.LIZ(1, "enable_common_ad_track");
            SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
        }
        C0YG4.LJIIJ(L2(), "click", str, true, 0L, null, 112);
        ClickStoreEntranceMobEvent clickStoreEntranceMobEvent = new ClickStoreEntranceMobEvent();
        J2(clickStoreEntranceMobEvent);
        clickStoreEntranceMobEvent.post();
        Context context3 = getContext();
        ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
        AwemeRawAd awemeRawAd3 = this.A;
        if (Intrinsics.areEqual(str, "shop_button")) {
            str3 = "click_into_shop";
        } else {
            str3 = "click_name";
        }
        User user2 = this.y;
        if (user2 != null) {
            str5 = user2.roomIdStr;
        }
        C0YG4.LJIIJJI(context3, itemMobParamLJJJIL2, awemeRawAd3, str3, str5);
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        User user;
        SearchUser searchUser;
        SpannableString spannableStringLIZLLL;
        UserVerify userVerify;
        String backgroundColor;
        Float score;
        String recommendInfo;
        String btnBackgroundColor;
        String btnColor;
        EcomInfo eComInfo;
        EcomInfo eComInfo2;
        EcomInfo eComInfo3;
        EcomInfo eComInfo4;
        String recommendInfo2;
        EcomInfo eComInfo5;
        EcomInfo eComInfo6;
        EcomInfo eComInfo7;
        FrameLayout frameLayout;
        UrlModel shopLogo;
        EcomInfo eComInfo8;
        List<Position> position;
        List<Position> remarkPosition;
        SearchUser searchUser2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.A = searchAggregateCommodity.getAwemeRawAd();
        AwemeRawAdExtensions.LJIJI(L2(), this.A);
        Aweme awemeL2 = L2();
        List<SearchUser> users = searchAggregateCommodity.getUsers();
        String enterText = null;
        if (users != null && (searchUser2 = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0)) != null) {
            user = searchUser2.getUser();
        } else {
            user = null;
        }
        awemeL2.setAuthor(user);
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
        List<SearchUser> users2 = searchAggregateCommodity.getUsers();
        if (users2 != null && (searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users2, 0)) != null && searchUser.getUser() != null) {
            this.z = searchUser;
            User user2 = searchUser.getUser();
            this.y = user2;
            TextView textView = this.F;
            if (user2 != null) {
                if (!TextUtils.isEmpty(UserNameUtils.LIZLLL(user2))) {
                    Context context = this.D.getContext();
                    String strLIZLLL = UserNameUtils.LIZLLL(user2);
                    SearchUser searchUser3 = this.z;
                    if (searchUser3 != null) {
                        remarkPosition = searchUser3.getRemarkPosition();
                    } else {
                        remarkPosition = null;
                    }
                    spannableStringLIZLLL = C1345890l1E.LIZLLL(context, 0, remarkPosition, strLIZLLL);
                } else {
                    Context context2 = this.D.getContext();
                    String nickname = user2.getNickname();
                    SearchUser searchUser4 = this.z;
                    if (searchUser4 != null) {
                        position = searchUser4.getPosition();
                    } else {
                        position = null;
                    }
                    spannableStringLIZLLL = C1345890l1E.LIZLLL(context2, 0, position, nickname);
                }
            } else {
                spannableStringLIZLLL = null;
            }
            textView.setText(spannableStringLIZLLL);
            if (this.y != null) {
                SearchUser searchUser5 = this.z;
                if (searchUser5 != null && (eComInfo8 = searchUser5.getEComInfo()) != null) {
                    shopLogo = eComInfo8.getShopLogo();
                } else {
                    shopLogo = null;
                }
                User user3 = this.y;
                Intrinsics.checkNotNull(user3);
                String customVerify = user3.getCustomVerify();
                User user4 = this.y;
                Intrinsics.checkNotNull(user4);
                Integer numValueOf = Integer.valueOf(user4.getVerificationType());
                User user5 = this.y;
                Intrinsics.checkNotNull(user5);
                String weiboVerify = user5.getWeiboVerify();
                User user6 = this.y;
                Intrinsics.checkNotNull(user6);
                userVerify = new UserVerify(shopLogo, customVerify, null, numValueOf, weiboVerify, user6.getAccountCertInfoStruct());
            } else {
                userVerify = null;
            }
            this.D.setUserData(userVerify);
            User user7 = this.y;
            if (this.C == null) {
                FrameLayout animationWrapperView = this.D.getAnimationWrapperView();
                if (animationWrapperView == null) {
                    frameLayout = this.D;
                    animationWrapperView = this.D;
                } else {
                    frameLayout = animationWrapperView;
                }
                this.C = new C0YU2(true, frameLayout, animationWrapperView, this.E);
            }
            if (user7 != null) {
                C0YU2 c0yu2 = this.C;
                if (c0yu2 != null) {
                    c0yu2.LIZ(user7, null, null);
                }
                LiveOuterService.LLLLLLIL().LLL().getClass();
                if (Live.showLive(user7)) {
                    if (C860360XiJ.LIZ) {
                        LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user7);
                        liveLogParamLJI.LIZJ("enter_from", LJJJIL().LJII);
                        liveLogParamLJI.LIZ = C0YNF.LIZLLL(getContext());
                        liveLogParamLJI.LIZIZ = "others_photo";
                        liveLogParamLJI.LIZJ("anchor_id", user7.getUid());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(user7.roomId);
                        sb.append("");
                        liveLogParamLJI.LIZJ("room_id", StringBuilderCache.release(sb));
                        liveLogParamLJI.LIZJ("search_keyword", LJJJIL().LJFF);
                        liveLogParamLJI.LIZJ("account_type", "click");
                        liveLogParamLJI.LJ = "click";
                        liveLogParamLJI.LIZJ("search_id", LJJJIL().LJIIL);
                        liveLogParamLJI.LIZJ("search_type", LJJJIL().LIZLLL);
                        liveLogParamLJI.LIZJ("request_id", user7.getRequestId());
                        liveLogParamLJI.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZJ(getContext(), LJJJIL(), this.A)));
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy.LIZ.LIZJ(liveLogParamLJI);
                    } else {
                        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
                        livesdkLiveShowMobEvent.LJJIJIIJI(LJJJIL().LJII);
                        livesdkLiveShowMobEvent.LJLJLJ(C0YNF.LIZLLL(getContext()));
                        livesdkLiveShowMobEvent.LJJJLZIJ("others_photo");
                        livesdkLiveShowMobEvent.LJJJJIZL(user7.getUid());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(user7.roomId);
                        sb2.append("");
                        livesdkLiveShowMobEvent.LJLJLLL(StringBuilderCache.release(sb2));
                        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
                        livesdkLiveShowMobEvent.LJLJL();
                        livesdkLiveShowMobEvent.LJJJJI("click");
                        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
                        livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
                        livesdkLiveShowMobEvent.LJJJI(user7.getRequestId());
                        livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZJ(getContext(), LJJJIL(), this.A)));
                        livesdkLiveShowMobEvent.post();
                    }
                    this.D.LJII(true);
                } else {
                    this.E.setVisibility(8);
                    this.D.LJII(false);
                }
            }
            C0YG4.LJI(this.A, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wsh));
            View view = this.itemView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_o_res_0x7f0ac44c);
            SearchUser searchUser6 = this.z;
            if (searchUser6 != null && (eComInfo7 = searchUser6.getEComInfo()) != null) {
                backgroundColor = eComInfo7.getBackgroundColor();
            } else {
                backgroundColor = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
            SearchUser searchUser7 = this.z;
            if (searchUser7 != null && (eComInfo6 = searchUser7.getEComInfo()) != null) {
                score = eComInfo6.getScore();
            } else {
                score = null;
            }
            ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ah_res_0x7f0abe6d)).setFontType("boldItalic");
            if (score != null && score.floatValue() > 0.0f) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ah_res_0x7f0abe6d).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w84).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_d_res_0x7f0a78af).setVisibility(8);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ah_res_0x7f0abe6d);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(((Format) this.G.getValue()).format(score));
                sb3.append(' ');
                textView2.setText(StringBuilderCache.release(sb3));
                ((SearchFiveStarsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w84)).LIZ((int) (score.floatValue() / 0.5f));
                SearchUser searchUser8 = this.z;
                if (searchUser8 != null && (eComInfo5 = searchUser8.getEComInfo()) != null) {
                    recommendInfo2 = eComInfo5.getRecommendInfo();
                } else {
                    recommendInfo2 = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(recommendInfo2)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5g0_res_0x7f0acf0a).setVisibility(0);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ah_res_0x7f0abe6d).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w84).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_d_res_0x7f0a78af).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1q__res_0x7f0ab478).setVisibility(8);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1q__res_0x7f0ab478);
            SearchUser searchUser9 = this.z;
            if (searchUser9 != null && (eComInfo4 = searchUser9.getEComInfo()) != null) {
                recommendInfo = eComInfo4.getRecommendInfo();
            } else {
                recommendInfo = null;
            }
            textView3.setText(recommendInfo);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chm);
            SearchUser searchUser10 = this.z;
            if (searchUser10 != null && (eComInfo3 = searchUser10.getEComInfo()) != null) {
                btnBackgroundColor = eComInfo3.getBtnBackgroundColor();
            } else {
                btnBackgroundColor = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnBackgroundColor));
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chm);
            SearchUser searchUser11 = this.z;
            if (searchUser11 != null && (eComInfo2 = searchUser11.getEComInfo()) != null) {
                btnColor = eComInfo2.getBtnColor();
            } else {
                btnColor = null;
            }
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnColor));
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chm);
            SearchUser searchUser12 = this.z;
            if (searchUser12 != null && (eComInfo = searchUser12.getEComInfo()) != null) {
                enterText = eComInfo.getEnterText();
            }
            textView5.setText(enterText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chm), new ACListenerS51S0100000_14(this, 40));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YGZ(View itemView, InterfaceC872300Y3t provider, String searchEnterFrom) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        this.w = provider;
        this.x = searchEnterFrom;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 209));
        AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive2 = (AvatarImageWithVerifyAndLive2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.D = avatarImageWithVerifyAndLive2;
        this.E = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_q_res_0x7f0a5322);
        this.F = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3i7_res_0x7f0abfc9);
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(192));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        C0YN2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_o_res_0x7f0ac44c), 16, true, true, true, true);
        C0YN2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.chm), 100, true, true, true, true);
        avatarImageWithVerifyAndLive2.setRequestImgSize(C10K4.LIZ(101));
        avatarImageWithVerifyAndLive2.setVerifyIconSize((int) UIUtils.dip2Px(getContext(), 20.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerifyAndLive2, this);
        avatarImageWithVerifyAndLive2.LJIIIIZZ(C938603ev.LIZ(38), C938603ev.LIZ(38));
    }
}
