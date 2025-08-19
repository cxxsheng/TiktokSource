package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.super_brand.widget.AvatarImageWithVerifyAndLiveAd;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0YGG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YGG extends C0Y6Z implements View.OnClickListener {
    public static final /* synthetic */ int q = 0;
    public final String d;
    public User e;
    public SearchUser f;
    public AwemeRawAd g;
    public boolean h;
    public C0YU2 i;
    public final C19442610vF j;
    public final AvatarImageWithVerifyAndLiveAd k;
    public final LiveCircleView l;

    /* renamed from: m, reason: collision with root package name */
    public final FollowUserBtn f2572m;
    public final TextView n;
    public final TextView o;
    public final FrameLayout p;

    public final boolean k2() {
        AwemeRawAd awemeRawAd = this.g;
        if (awemeRawAd == null || awemeRawAd.getAdStyleType() != 15) {
            return false;
        }
        return true;
    }

    public final String j2() {
        LJJJIL();
        if (LJJJIL().LIZ) {
            return "general_search";
        }
        return "search_result";
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            i2(this, view);
        } else {
            OperateMonitor.onClick(view, C0YGG.class.getName());
            i2(this, view);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        Intrinsics.checkNotNullParameter(v, "v");
        if (k2()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = getContext();
            AwemeRawAd awemeRawAd = this.g;
            String logExtra = null;
            if (awemeRawAd != null) {
                creativeIdStr = awemeRawAd.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            AwemeRawAd awemeRawAd2 = this.g;
            if (awemeRawAd2 != null) {
                logExtra = awemeRawAd2.getLogExtra();
            }
            iFeedRawAdLogServiceLJLLI.LJJJJL(context, creativeIdStr, "card", logExtra);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YGG(final View itemView, String searchEnterFrom) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        this.d = searchEnterFrom;
        AvatarImageWithVerifyAndLiveAd avatarImageWithVerifyAndLiveAd = (AvatarImageWithVerifyAndLiveAd) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.k = avatarImageWithVerifyAndLiveAd;
        this.l = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_q_res_0x7f0a5322);
        FollowUserBtn followUserBtn = (FollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ch8);
        this.f2572m = followUserBtn;
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3i7_res_0x7f0abfc9);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_desc);
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iu2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        avatarImageWithVerifyAndLiveAd.setRequestImgSize(C10K4.LIZ(101));
        avatarImageWithVerifyAndLiveAd.setVerifyIconSize((int) UIUtils.dip2Px(getContext(), 20.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerifyAndLiveAd, this);
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followUserBtn, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0YGQ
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
                String str;
                String str2;
                String creativeIdStr;
                String logExtra;
                Intrinsics.checkNotNullParameter(user, "user");
                C0YGG c0ygg = this.LIZ;
                String str3 = c0ygg.d;
                MobClick mobClickObtain = MobClick.obtain();
                String str4 = "follow";
                if (user.getFollowStatus() == 0) {
                    str = "follow";
                } else {
                    str = "follow_cancel";
                }
                mobClickObtain.setEventName(str);
                mobClickObtain.setLabelName(str3);
                mobClickObtain.setValue(user.getUid());
                MobClickHelper.onEvent(mobClickObtain);
                if (user.getFollowStatus() == 0) {
                    str2 = "follow";
                } else {
                    str2 = "follow_cancel";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str2);
                followUserEvent.LIZJ = str3;
                followUserEvent.LJJLI = "follow_button";
                followUserEvent.LJJJLIIL = "follow_button";
                followUserEvent.LJJJJZI = str3;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJJJLZIJ = user.getRequestId();
                followUserEvent.post();
                if (c0ygg.k2()) {
                    IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                    if (user.getFollowStatus() != 0) {
                        str4 = "follow_cancel";
                    }
                    AwemeRawAd awemeRawAd = c0ygg.g;
                    String str5 = "";
                    if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    AwemeRawAd awemeRawAd2 = c0ygg.g;
                    if (awemeRawAd2 != null && (logExtra = awemeRawAd2.getLogExtra()) != null) {
                        str5 = logExtra;
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("result_ad", str4, creativeIdStr, str5, null, null);
                    c19818112ZcLIZ.LIZLLL("follow_button", "refer");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        }, false);
        this.j = c19442610vF;
        c19442610vF.h = new C0BEF() { // from class: X.0YGI
            @Override // X.C0BEF
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LIZ.h = true;
            }
        };
        c19442610vF.k = new InterfaceC19443610vP() { // from class: X.0YGK
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i) {
                return false;
            }
        };
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.0YGN
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                C0YGG c0ygg = this.LIZ;
                if (c0ygg.h) {
                    User user = c0ygg.e;
                    if (user != null) {
                        View view = itemView;
                        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c19512111Fk.showRemindUserCompleteProfileDialogAfterFollow(context, c0ygg.j2(), "follow", user, followStatus.getFollowStatus());
                    }
                    this.LIZ.h = false;
                }
            }
        };
        c19442610vF.g = new InterfaceC880290YYm() { // from class: X.0YGH
            @Override // X.InterfaceC880290YYm
            public final void LIZ() {
                User user = this.LIZ.e;
                if (user != null) {
                    user.getFollowStatus();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i2(X.C0YGG r10, android.view.View r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YGG.i2(X.0YGG, android.view.View):void");
    }

    @Override // X.C0Y6Z
    public final void h2(SearchAggregateCommodity searchAggregateCommodity, int i) {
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
        this.g = searchAggregateCommodity.getAwemeRawAd();
        List<SearchUser> users = searchAggregateCommodity.getUsers();
        if (users != null && (searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0)) != null && searchUser.getUser() != null) {
            this.f = searchUser;
            this.e = searchUser.getUser();
            AwemeRawAd awemeRawAd = this.g;
            if (awemeRawAd != null) {
                mainTitle = awemeRawAd.getMainTitle();
            } else {
                mainTitle = null;
            }
            if (mainTitle != null && mainTitle.length() != 0) {
                TextView textView = this.n;
                AwemeRawAd awemeRawAd2 = this.g;
                if (awemeRawAd2 != null) {
                    mainTitle2 = awemeRawAd2.getMainTitle();
                } else {
                    mainTitle2 = null;
                }
                textView.setText(mainTitle2);
            } else {
                TextView textView2 = this.n;
                User user = this.e;
                if (user != null) {
                    if (!TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
                        Context context = this.k.getContext();
                        String strLIZLLL = UserNameUtils.LIZLLL(user);
                        SearchUser searchUser2 = this.f;
                        if (searchUser2 != null) {
                            remarkPosition = searchUser2.getRemarkPosition();
                        } else {
                            remarkPosition = null;
                        }
                        spannableStringLIZLLL = C1345890l1E.LIZLLL(context, 0, remarkPosition, strLIZLLL);
                    } else {
                        Context context2 = this.k.getContext();
                        String nickname = user.getNickname();
                        SearchUser searchUser3 = this.f;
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
            TextView textView3 = this.o;
            AwemeRawAd awemeRawAd3 = this.g;
            if (awemeRawAd3 != null) {
                subTitle = awemeRawAd3.getSubTitle();
            } else {
                subTitle = null;
            }
            textView3.setText(subTitle);
            User user2 = this.e;
            if (user2 != null) {
                Intrinsics.checkNotNull(user2);
                UrlModel avatarThumb = user2.getAvatarThumb();
                User user3 = this.e;
                Intrinsics.checkNotNull(user3);
                String customVerify = user3.getCustomVerify();
                User user4 = this.e;
                Intrinsics.checkNotNull(user4);
                String enterpriseVerifyReason = user4.getEnterpriseVerifyReason();
                User user5 = this.e;
                Intrinsics.checkNotNull(user5);
                Integer numValueOf = Integer.valueOf(user5.getVerificationType());
                User user6 = this.e;
                Intrinsics.checkNotNull(user6);
                String weiboVerify = user6.getWeiboVerify();
                User user7 = this.e;
                Intrinsics.checkNotNull(user7);
                userVerify = new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, user7.getAccountCertInfoStruct());
            } else {
                userVerify = null;
            }
            this.k.setUserData(userVerify);
            User user8 = this.e;
            if (this.i == null) {
                FrameLayout animationWrapperView = this.k.getAnimationWrapperView();
                if (animationWrapperView == null) {
                    frameLayout = this.k;
                    animationWrapperView = this.k;
                } else {
                    frameLayout = animationWrapperView;
                }
                this.i = new C0YU2(true, frameLayout, animationWrapperView, this.l);
            }
            if (user8 != null) {
                C0YU2 c0yu2 = this.i;
                if (c0yu2 != null) {
                    c0yu2.LIZ(user8, null, null);
                }
                LiveOuterService.LLLLLLIL().LLL().getClass();
                if (Live.showLive(user8)) {
                    this.k.LJII(true);
                } else {
                    this.l.setVisibility(8);
                    this.k.LJII(false);
                }
            }
            if (C10W6.LJIIIZ()) {
                this.f2572m.setVisibility(8);
            } else {
                this.j.LJ(this.e);
            }
        }
    }
}
