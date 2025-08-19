package X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.widget.AvatarImageWithVerifyAndLive2;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YGP, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YGP extends C0YJO implements InterfaceC872890Y6a, View.OnClickListener {
    public static final /* synthetic */ int K = 0;
    public AwemeRawAd A;
    public boolean B;
    public C0YU2 C;
    public final C19442610vF D;
    public final AvatarImageWithVerifyAndLive2 E;
    public final LiveCircleView F;
    public final FollowUserBtn G;
    public final TextView H;
    public final TextView I;

    /* renamed from: J, reason: collision with root package name */
    public final FrameLayout f2573J;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> w;
    public final InterfaceC872300Y3t x;
    public User y;
    public SearchUser z;

    private final boolean M2() {
        AwemeRawAd awemeRawAd = this.A;
        if (awemeRawAd == null || awemeRawAd.getAdStyleType() != 15) {
            return false;
        }
        return true;
    }

    public final String L2() {
        LJJJIL();
        if (LJJJIL().LIZ) {
            return "general_search";
        }
        return "search_result";
    }

    private final String J2() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", LJJJIL().LJIIL);
            User user = this.y;
            Intrinsics.checkNotNull(user);
            jSONObject.put("search_result_id", user.getUid());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.com1.sea225", "buseap", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        iLocalTestService.stopAutoSnapShotMonitor(itemView);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        String creativeIdStr2;
        String logExtra;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        String logExtra2 = null;
        if (M2()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = getContext();
            AwemeRawAd awemeRawAd = this.A;
            if (awemeRawAd != null) {
                creativeIdStr2 = awemeRawAd.getCreativeIdStr();
            } else {
                creativeIdStr2 = null;
            }
            AwemeRawAd awemeRawAd2 = this.A;
            if (awemeRawAd2 != null) {
                logExtra = awemeRawAd2.getLogExtra();
            } else {
                logExtra = null;
            }
            iFeedRawAdLogServiceLJLLI.LJJJJL(context, creativeIdStr2, "card", logExtra);
        }
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        AwemeRawAd awemeRawAd3 = this.A;
        if (awemeRawAd3 == null || (creativeIdStr = awemeRawAd3.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        AwemeRawAd awemeRawAd4 = this.A;
        if (awemeRawAd4 != null) {
            logExtra2 = awemeRawAd4.getLogExtra();
        }
        iLocalTestService.startAutoSnapShotMonitor(itemView, creativeIdStr, logExtra2, "result_ad", "", "");
    }

    public final void K2(User user) {
        String str;
        String str2;
        String creativeIdStr;
        String logExtra;
        String strLIZLLL = C0YNF.LIZLLL(getContext());
        MobClick mobClickObtain = MobClick.obtain();
        String str3 = "follow";
        if (user.getFollowStatus() == 0) {
            str = "follow";
        } else {
            str = "follow_cancel";
        }
        mobClickObtain.setEventName(str);
        mobClickObtain.setLabelName(strLIZLLL);
        mobClickObtain.setValue(user.getUid());
        MobClickHelper.onEvent(mobClickObtain);
        if (user.getFollowStatus() == 0) {
            str2 = "follow";
        } else {
            str2 = "follow_cancel";
        }
        FollowUserEvent followUserEvent = new FollowUserEvent(str2);
        followUserEvent.LIZJ = strLIZLLL;
        followUserEvent.LJJLI = "follow_button";
        followUserEvent.LJJJLIIL = "follow_button";
        followUserEvent.LJJJJZI = strLIZLLL;
        String uid = user.getUid();
        followUserEvent.LJJJLL = uid;
        followUserEvent.LLFII = uid;
        followUserEvent.LJJJLZIJ = user.getRequestId();
        followUserEvent.post();
        if (M2()) {
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            if (user.getFollowStatus() != 0) {
                str3 = "follow_cancel";
            }
            AwemeRawAd awemeRawAd = this.A;
            String str4 = "";
            if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            AwemeRawAd awemeRawAd2 = this.A;
            if (awemeRawAd2 != null && (logExtra = awemeRawAd2.getLogExtra()) != null) {
                str4 = logExtra;
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("result_ad", str3, creativeIdStr, str4, null, null);
            c19818112ZcLIZ.LIZLLL("follow_button", "refer");
            c19818112ZcLIZ.LJIIIZ();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        String str;
        Integer numValueOf;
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
            C20645015jh c20645015jhLLL = LiveOuterService.LLLLLLIL().LLL();
            User user = this.y;
            c20645015jhLLL.getClass();
            if (Live.showLive(user)) {
                Bundle bundle = new Bundle();
                bundle.putString("search_id", LJJJIL().LJIIL);
                bundle.putString("search_params", J2());
                String str2 = "";
                if (TextUtils.equals("general_search", L2())) {
                    str = "general";
                } else if (!TextUtils.equals("search_result", L2())) {
                    str = "";
                } else {
                    str = "user";
                }
                bundle.putString("search_type", str);
                HashMap map = new HashMap();
                AwemeRawAd awemeRawAd2 = this.A;
                if (awemeRawAd2 != null && awemeRawAd2.getCreativeIdStr() != null && (awemeRawAd = this.A) != null && awemeRawAd.getLogExtra() != null) {
                    AwemeRawAd awemeRawAd3 = this.A;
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
                } else {
                    numValueOf = null;
                }
                bundle.putString("live_ad_type", String.valueOf(numValueOf));
                C0YGW.LIZ(view.getContext(), this.y, L2(), bundle);
                C2("click_into_live", null);
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.A, "otherclick", null);
                c19818112ZcLJ.LIZLLL(UGCMonitor.TYPE_PHOTO, "refer");
                c19818112ZcLJ.LJIIIZ();
                return;
            }
        }
        if (M2()) {
            FeedRawAdLogServiceImpl.LJLLI().LJIIZILJ(getContext(), this.A, "card");
        }
        User user2 = this.y;
        if (user2 == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(i2(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", user2.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user2.getSecUid());
        smartRouteBuildRoute.withParam("enter_from", "search_result");
        smartRouteBuildRoute.withParam("profile_enterprise_type", user2.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
        smartRouteBuildRoute.open();
        C2("click_info", null);
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        SearchUser searchUser;
        String mainTitle;
        SpannableString spannableStringLIZLLL;
        List<Position> position;
        List<Position> remarkPosition;
        String subTitle;
        UserVerify userVerify;
        FrameLayout frameLayout;
        String mainTitle2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
        this.A = searchAggregateCommodity.getAwemeRawAd();
        List<SearchUser> users = searchAggregateCommodity.getUsers();
        Room room = null;
        if (users != null && (searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0)) != null && searchUser.getUser() != null) {
            this.z = searchUser;
            this.y = searchUser.getUser();
            AwemeRawAd awemeRawAd = this.A;
            if (awemeRawAd != null) {
                mainTitle = awemeRawAd.getMainTitle();
            } else {
                mainTitle = null;
            }
            if (mainTitle != null && mainTitle.length() != 0) {
                TextView textView = this.H;
                AwemeRawAd awemeRawAd2 = this.A;
                if (awemeRawAd2 != null) {
                    mainTitle2 = awemeRawAd2.getMainTitle();
                } else {
                    mainTitle2 = null;
                }
                textView.setText(mainTitle2);
            } else {
                TextView textView2 = this.H;
                User user = this.y;
                if (user != null) {
                    if (!TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
                        Context context = this.E.getContext();
                        String strLIZLLL = UserNameUtils.LIZLLL(user);
                        SearchUser searchUser2 = this.z;
                        if (searchUser2 != null) {
                            remarkPosition = searchUser2.getRemarkPosition();
                        } else {
                            remarkPosition = null;
                        }
                        spannableStringLIZLLL = C1345890l1E.LIZLLL(context, 0, remarkPosition, strLIZLLL);
                    } else {
                        Context context2 = this.E.getContext();
                        String nickname = user.getNickname();
                        SearchUser searchUser3 = this.z;
                        if (searchUser3 != null) {
                            position = searchUser3.getPosition();
                        } else {
                            position = null;
                        }
                        spannableStringLIZLLL = C1345890l1E.LIZLLL(context2, 0, position, nickname);
                    }
                } else {
                    spannableStringLIZLLL = null;
                }
                textView2.setText(spannableStringLIZLLL);
            }
            TextView textView3 = this.I;
            AwemeRawAd awemeRawAd3 = this.A;
            if (awemeRawAd3 != null) {
                subTitle = awemeRawAd3.getSubTitle();
            } else {
                subTitle = null;
            }
            textView3.setText(subTitle);
            User user2 = this.y;
            if (user2 != null) {
                Intrinsics.checkNotNull(user2);
                UrlModel avatarThumb = user2.getAvatarThumb();
                User user3 = this.y;
                Intrinsics.checkNotNull(user3);
                String customVerify = user3.getCustomVerify();
                User user4 = this.y;
                Intrinsics.checkNotNull(user4);
                String enterpriseVerifyReason = user4.getEnterpriseVerifyReason();
                User user5 = this.y;
                Intrinsics.checkNotNull(user5);
                Integer numValueOf = Integer.valueOf(user5.getVerificationType());
                User user6 = this.y;
                Intrinsics.checkNotNull(user6);
                String weiboVerify = user6.getWeiboVerify();
                User user7 = this.y;
                Intrinsics.checkNotNull(user7);
                userVerify = new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, user7.getAccountCertInfoStruct());
            } else {
                userVerify = null;
            }
            this.E.setUserData(userVerify);
            User user8 = this.y;
            if (this.C == null) {
                FrameLayout animationWrapperView = this.E.getAnimationWrapperView();
                if (animationWrapperView == null) {
                    frameLayout = this.E;
                    animationWrapperView = this.E;
                } else {
                    frameLayout = animationWrapperView;
                }
                this.C = new C0YU2(true, frameLayout, animationWrapperView, this.F);
            }
            if (user8 != null) {
                C0YU2 c0yu2 = this.C;
                if (c0yu2 != null) {
                    c0yu2.LIZ(user8, null, null);
                }
                LiveOuterService.LLLLLLIL().LLL().getClass();
                if (Live.showLive(user8)) {
                    if (C860360XiJ.LIZ) {
                        LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user8);
                        liveLogParamLJI.LIZJ("enter_from", LJJJIL().LJII);
                        liveLogParamLJI.LIZ = L2();
                        liveLogParamLJI.LIZIZ = "others_photo";
                        liveLogParamLJI.LIZJ("anchor_id", user8.getUid());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(user8.roomId);
                        sb.append("");
                        liveLogParamLJI.LIZJ("room_id", StringBuilderCache.release(sb));
                        liveLogParamLJI.LIZJ("search_keyword", LJJJIL().LJFF);
                        liveLogParamLJI.LIZJ("account_type", "click");
                        liveLogParamLJI.LJ = "click";
                        liveLogParamLJI.LIZJ("search_id", LJJJIL().LJIIL);
                        liveLogParamLJI.LIZJ("search_type", LJJJIL().LIZLLL);
                        liveLogParamLJI.LIZJ("request_id", user8.getRequestId());
                        liveLogParamLJI.LIZJ("search_params", J2());
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy.LIZ.LIZJ(liveLogParamLJI);
                    } else {
                        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
                        livesdkLiveShowMobEvent.LJJIJIIJI(LJJJIL().LJII);
                        livesdkLiveShowMobEvent.LJLJLJ(L2());
                        livesdkLiveShowMobEvent.LJJJLZIJ("others_photo");
                        livesdkLiveShowMobEvent.LJJJJIZL(user8.getUid());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(user8.roomId);
                        sb2.append("");
                        livesdkLiveShowMobEvent.LJLJLLL(StringBuilderCache.release(sb2));
                        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
                        livesdkLiveShowMobEvent.LJLJL();
                        livesdkLiveShowMobEvent.LJJJJI("click");
                        IRoom room2 = user8.getRoom();
                        if (room2 != null) {
                            room = AwemeUtilsKt.toRoom(room2);
                        }
                        livesdkLiveShowMobEvent.LJLL(room);
                        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
                        livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
                        livesdkLiveShowMobEvent.LJJJI(user8.getRequestId());
                        livesdkLiveShowMobEvent.LJJZZIII(J2());
                        livesdkLiveShowMobEvent.post();
                    }
                    this.E.LJII(true);
                } else {
                    this.F.setVisibility(8);
                    this.E.LJII(false);
                }
            }
            if (C10W6.LJIIIZ()) {
                this.G.setVisibility(8);
            } else {
                this.D.LJ(this.y);
            }
        }
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        C875470YFy.LIZIZ(itemView2, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YGP(final View itemView, Function2 function2, InterfaceC872300Y3t provider, String searchEnterFrom) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        this.w = function2;
        this.x = provider;
        AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive2 = (AvatarImageWithVerifyAndLive2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.E = avatarImageWithVerifyAndLive2;
        this.F = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_q_res_0x7f0a5322);
        FollowUserBtn followUserBtn = (FollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ch8);
        this.G = followUserBtn;
        this.H = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3i7_res_0x7f0abfc9);
        this.I = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_desc);
        this.f2573J = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iu2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        avatarImageWithVerifyAndLive2.setRequestImgSize(C10K4.LIZ(101));
        avatarImageWithVerifyAndLive2.setVerifyIconSize((int) UIUtils.dip2Px(getContext(), 20.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerifyAndLive2, this);
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followUserBtn, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0YGT
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 14;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "search_result";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                return "click_follow";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                this.LIZ.K2(user);
            }
        }, false);
        this.D = c19442610vF;
        c19442610vF.h = new C0BEF() { // from class: X.0YGU
            @Override // X.C0BEF
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LIZ.B = true;
            }
        };
        c19442610vF.k = new InterfaceC19443610vP() { // from class: X.0YGV
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i) {
                return false;
            }
        };
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.0YGR
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                C0YGP c0ygp = this.LIZ;
                if (c0ygp.B) {
                    User user = c0ygp.y;
                    if (user != null) {
                        View view = itemView;
                        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c19512111Fk.showRemindUserCompleteProfileDialogAfterFollow(context, c0ygp.L2(), "follow", user, followStatus.getFollowStatus());
                    }
                    this.LIZ.B = false;
                }
            }
        };
        c19442610vF.g = new InterfaceC880290YYm() { // from class: X.0YGS
            @Override // X.InterfaceC880290YYm
            public final void LIZ() {
                String str;
                User user = this.LIZ.y;
                if (user != null && user.getFollowStatus() == 0) {
                    str = "click_follow_button";
                } else {
                    str = "click_cancel_follow";
                }
                this.LIZ.C2(str, null);
            }
        };
    }
}
