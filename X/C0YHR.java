package X;

import Y.ACListenerS58S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob;
import com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserViewHolder;
import com.ss.android.ugc.aweme.discover.ui.live.user.reserve.LiveReserveModel;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.settings.FansCountWhiteListSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YHR, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YHR {
    public static final /* synthetic */ int LJIIL = 0;
    public final View LIZ;
    public SearchLiveUserStruct LIZIZ;
    public final ViewGroup LIZJ;
    public final FollowUserBtn LIZLLL;
    public final TextView LJ;
    public final TextView LJFF;
    public final C0YGL LJI;
    public final Lazy LJII;
    public ItemMobParam LJIIIIZZ;
    public SearchLiveUserMob LJIIIZ;
    public boolean LJIIJ;
    public final RunnableC2265431Df0 LJIIJJI;

    public final void LIZIZ(User user) {
        String string;
        String[] strArr;
        C0YGL c0ygl = this.LJI;
        c0ygl.LJFF = false;
        c0ygl.LIZ(user);
        TextView textView = this.LJFF;
        if (textView != null) {
            if (FansCountWhiteListSettings.LIZJ && user != null && user.getUid() != null && user.getFollowerCount() > 99990000 && (strArr = FansCountWhiteListSettings.LIZLLL) != null && ArraysKt___ArraysKt.contains(strArr, user.getUid())) {
                string = this.LIZ.getContext().getString(R.string.__res_0x7f112f04, "9999万+");
            } else {
                string = this.LIZ.getContext().getString(R.string.__res_0x7f112f04, C865630Xqo.LIZ(user.getFollowerCount()));
            }
            textView.setText(string);
        }
    }

    public final void LIZJ(boolean z) {
        if (z) {
            this.LJ.setBackgroundResource(R.drawable.__res_0x7f08565a);
            this.LJ.setText(R.string.__res_0x7f11790e);
            this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getContext().getResources(), R.color.__res_0x7f061220));
        } else {
            this.LJ.setBackgroundResource(R.drawable.__res_0x7f08565b);
            this.LJ.setText(R.string.__res_0x7f11790d);
            this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getContext().getResources(), R.color.__res_0x7f061221));
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.1Df0] */
    public C0YHR(View itemView, SearchLiveUserViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = itemView;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jcp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jbq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (FollowUserBtn) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jgg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h_j_res_0x7f0a394f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJFF = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        C0YGL c0ygl = new C0YGL((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        c0ygl.LIZJ(R.id.avatar);
        c0ygl.LIZIZ(R.id.llx);
        this.LJI = c0ygl;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 739));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS58S0100000_21(this, 58));
        this.LJIIJJI = new Runnable() { // from class: X.1Df0
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r1v5, types: [X.1Df2, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZ.getContext() instanceof Activity) {
                    final C0YHR c0yhr = this.a;
                    Context context = c0yhr.LIZ.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    c0yhr.getClass();
                    if (!Keva.getRepo("search_live_user_card").getBoolean("forcast_guide_has_show", false)) {
                        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                        String string = c0yhr.LIZ.getContext().getString(R.string.__res_0x7f1179dc);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        builder.setBubbleText(string);
                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.1Df3
                            @Override // X.InterfaceC1036180cxh
                            public final void bubbleShow() {
                                Keva.getRepo("search_live_user_card").storeBoolean("forcast_guide_has_show", true);
                            }
                        };
                        builder.getClass();
                        builder.LJIJJLI = interfaceC1036180cxh;
                        final DuxPopover duxPopoverBuild = builder.build();
                        final int measuredWidth = c0yhr.LIZJ.getMeasuredWidth();
                        duxPopoverBuild.show(c0yhr.LIZJ, 80, true, ((measuredWidth * 1.0f) / 2) + ((int) C850710XIs.LIZIZ(4)), -((measuredWidth / 2) + ((int) C850710XIs.LIZIZ(4))), (int) C850710XIs.LIZIZ(2));
                        final ?? r1 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Df2
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                duxPopoverBuild.update(c0yhr.LIZJ, (-measuredWidth) - ((int) C850710XIs.LIZIZ(16)), (int) c0yhr.LIZJ.getY(), -1, -1);
                            }
                        };
                        duxPopoverBuild.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1Df1
                            @Override // android.widget.PopupWindow.OnDismissListener
                            public final void onDismiss() {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c0yhr.LIZJ.getViewTreeObserver(), r1);
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c0yhr.LIZJ.getViewTreeObserver(), r1);
                    }
                }
            }
        };
    }

    public final void LIZ(SearchLiveUserStruct searchLiveUserStruct, boolean z, ItemMobParam itemMobParam, SearchLiveUserMob searchLiveUserMob, boolean z2, boolean z3) {
        String nickname;
        String uid;
        Intrinsics.checkNotNullParameter(searchLiveUserStruct, "searchLiveUserStruct");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(searchLiveUserMob, "searchLiveUserMob");
        this.LJIIIIZZ = itemMobParam;
        this.LJIIIZ = searchLiveUserMob;
        this.LIZIZ = searchLiveUserStruct;
        final User userInfo = searchLiveUserStruct.getUserInfo();
        if (userInfo != null) {
            LIZIZ(userInfo);
            if (z2 && !z) {
                this.LIZLLL.setVisibility(8);
                this.LJ.setVisibility(0);
                LIZJ(z3);
                ((LiveReserveModel) this.LJII.getValue()).LIZ(this.LJ, z3, this.LIZIZ, this.LJIIIZ, new ALambdaS905S0100000_21(this, 115));
            } else {
                this.LIZLLL.setVisibility(0);
                this.LJ.setVisibility(8);
                C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) this.LIZLLL, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0YHT
                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int LIZ() {
                        return 14;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final String getEnterFrom() {
                        return "search_result_live";
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final String getEnterMethod() {
                        return "click_follow";
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final void LJ(int i, User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        this.LIZ.getClass();
                    }
                }, false);
                c19442610vF.h = new C0BEF() { // from class: X.0YHN
                    @Override // X.C0BEF
                    public final void onClick(View v) {
                        String str;
                        String str2;
                        Integer numValueOf;
                        String str3;
                        String str4;
                        Integer numValueOf2;
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.LIZ.LJIIJ = true;
                        String str5 = null;
                        if (userInfo.getFollowStatus() == 0) {
                            FollowUserEvent followUserEvent = new FollowUserEvent("follow");
                            followUserEvent.LIZJ = "search_result_live";
                            ItemMobParam itemMobParam2 = this.LIZ.LJIIIIZZ;
                            if (itemMobParam2 != null) {
                                str3 = itemMobParam2.LJIIL;
                            } else {
                                str3 = null;
                            }
                            followUserEvent.LJJIL = str3;
                            String uid2 = userInfo.getUid();
                            followUserEvent.LJJJLL = uid2;
                            followUserEvent.LLFII = uid2;
                            ItemMobParam itemMobParam3 = this.LIZ.LJIIIIZZ;
                            if (itemMobParam3 != null) {
                                str4 = itemMobParam3.LJFF;
                            } else {
                                str4 = null;
                            }
                            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                            followUserEvent.LJ("search_keyword", str4, c8398039t);
                            ItemMobParam itemMobParam4 = this.LIZ.LJIIIIZZ;
                            if (itemMobParam4 != null) {
                                numValueOf2 = Integer.valueOf(itemMobParam4.LJIIZILJ);
                            } else {
                                numValueOf2 = null;
                            }
                            followUserEvent.LJ("rank", String.valueOf(numValueOf2), c8398039t);
                            ItemMobParam itemMobParam5 = this.LIZ.LJIIIIZZ;
                            if (itemMobParam5 != null) {
                                str5 = itemMobParam5.LJIILLIIL;
                            }
                            followUserEvent.LJ("log_pb", str5, c8398039t);
                            followUserEvent.LJ("search_result_id", userInfo.getUid(), c8398039t);
                            followUserEvent.post();
                            return;
                        }
                        FollowUserEvent followUserEvent2 = new FollowUserEvent("follow_cancel");
                        followUserEvent2.LIZJ = "search_result_live";
                        ItemMobParam itemMobParam6 = this.LIZ.LJIIIIZZ;
                        if (itemMobParam6 != null) {
                            str = itemMobParam6.LJIIL;
                        } else {
                            str = null;
                        }
                        followUserEvent2.LJJIL = str;
                        String uid3 = userInfo.getUid();
                        followUserEvent2.LJJJLL = uid3;
                        followUserEvent2.LLFII = uid3;
                        ItemMobParam itemMobParam7 = this.LIZ.LJIIIIZZ;
                        if (itemMobParam7 != null) {
                            str2 = itemMobParam7.LJFF;
                        } else {
                            str2 = null;
                        }
                        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
                        followUserEvent2.LJ("search_keyword", str2, c8398039t2);
                        ItemMobParam itemMobParam8 = this.LIZ.LJIIIIZZ;
                        if (itemMobParam8 != null) {
                            numValueOf = Integer.valueOf(itemMobParam8.LJIIZILJ);
                        } else {
                            numValueOf = null;
                        }
                        followUserEvent2.LJ("rank", String.valueOf(numValueOf), c8398039t2);
                        ItemMobParam itemMobParam9 = this.LIZ.LJIIIIZZ;
                        if (itemMobParam9 != null) {
                            str5 = itemMobParam9.LJIILLIIL;
                        }
                        followUserEvent2.LJ("log_pb", str5, c8398039t2);
                        followUserEvent2.LJ("search_result_id", userInfo.getUid(), c8398039t2);
                        followUserEvent2.post();
                    }
                };
                c19442610vF.k = new InterfaceC19443610vP() { // from class: X.0YHV
                    @Override // X.InterfaceC19443610vP
                    public final boolean LIZ(int i) {
                        return false;
                    }
                };
                c19442610vF.e = new InterfaceC19443510vO() { // from class: X.0YHS
                    @Override // X.InterfaceC19443510vO
                    public final void LIZ(FollowStatus followStatus) {
                        C0YHR c0yhr = this.LIZ;
                        if (c0yhr.LJIIJ) {
                            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                            Context context = c0yhr.LIZ.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c19512111Fk.showRemindUserCompleteProfileDialogAfterFollow(context, "search_result_live", "follow", userInfo, followStatus.getFollowStatus());
                            if (followStatus.getFollowStatus() == 0) {
                                userInfo.setFollowerCount(r1.getFollowerCount() - 1);
                            } else {
                                User user = userInfo;
                                user.setFollowerCount(user.getFollowerCount() + 1);
                            }
                            this.LIZ.LIZIZ(userInfo);
                            this.LIZ.LJIIJ = false;
                        }
                    }
                };
                c19442610vF.g = new InterfaceC880290YYm() { // from class: X.0YHQ
                    @Override // X.InterfaceC880290YYm
                    public final void LIZ() {
                        String str;
                        SearchLiveUserMob searchLiveUserMob2 = this.LIZ.LJIIIZ;
                        if (searchLiveUserMob2 != null) {
                            if (userInfo.getFollowStatus() == 0) {
                                str = "click_follow";
                            } else {
                                str = "click_follow_cancel";
                            }
                            searchLiveUserMob2.LIZJ(str).post();
                        }
                    }
                };
                c19442610vF.LJ(userInfo);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.osw);
        if (userInfo != null) {
            nickname = userInfo.getNickname();
        } else {
            nickname = null;
        }
        textView.setText(nickname);
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJIIJJI);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
        if (userInfo != null) {
            uid = userInfo.getUid();
        } else {
            uid = null;
        }
        boolean zIsMe = iAccountUserServiceUserService.isMe(uid);
        if (!z2 && userInfo != null && userInfo.getFollowStatus() == 0 && !zIsMe) {
            TimonTransmit.android_view_View_post(this.LIZ, this.LJIIJJI);
        }
        SearchLiveUserMob searchLiveUserMob2 = this.LJIIIZ;
        if (searchLiveUserMob2 != null) {
            SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(null);
            searchLiveUserMob2.LIZ(searchResultShowMobEvent);
            searchResultShowMobEvent.post();
        }
    }
}
