package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0201000_2;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateFeedParam;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedComponentExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedMobExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadUIExtension;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10z0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19465910z0 extends AbstractC19466110z2 {

    /* renamed from: t, reason: collision with root package name */
    public final LifecycleOwner f3967t;
    public final TextView u;
    public final TextView v;
    public final ImageView w;
    public final FrameLayout x;
    public final /* synthetic */ C19457510xe y;

    @Override // X.AbstractC19466110z2
    public final void i2() {
    }

    @Override // X.AbstractC19466110z2
    public int k2() {
        return 34;
    }

    @Override // X.AbstractC19466110z2
    public int l2() {
        return 34;
    }

    @Override // X.AbstractC19466110z2
    public String j2() {
        if (!Intrinsics.areEqual(this.b, "following") && TextUtils.isEmpty(this.y.A)) {
            return "follow_recent_update";
        }
        return "recent_update";
    }

    @Override // X.AbstractC19466110z2
    public final void q2() {
        int i;
        ImageView imageView;
        User user = this.r;
        if (user != null && (i = C19453210wx.LIZLLL(user, this.s, true).LIZ) != 2 && i != 3 && (imageView = this.g) != null) {
            imageView.setVisibility(8);
        }
    }

    public static void t2(View view) {
        C05XK.LIZ(view, UnitUtils.dp2px(26.0d), UnitUtils.dp2px(26.0d), UnitUtils.dp2px(12.0d), UnitUtils.dp2px(16.0d));
    }

    public final void u2(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user);
        liveLogParamLJI.LIZ = "homepage_follow_special";
        liveLogParamLJI.LIZIZ = "special_follow";
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLIIIJ();
            C921650Zyy.LIZ.LIZJ(liveLogParamLJI);
        }
    }

    public void w2(FollowStatus followStatus) {
        String uid;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        String userId = followStatus.getUserId();
        User user = this.r;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(userId, uid)) {
            User user2 = this.r;
            if (user2 != null) {
                user2.setFollowStatus(followStatus.getFollowStatus());
            }
            User user3 = this.r;
            if (user3 != null) {
                s2(user3);
            }
        }
    }

    @Override // X.AbstractC19466110z2
    public void o2(User user) {
        String secondaryText;
        Intrinsics.checkNotNullParameter(user, "user");
        this.f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TextView textView = this.f;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C19466210z3.LIZJ(context, textView, true);
        FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct = user.getFollowingListSecondaryInfoStruct();
        if (followingListSecondaryInfoStruct == null || (secondaryText = followingListSecondaryInfoStruct.getSecondaryText()) == null) {
            secondaryText = "";
        }
        x2(user, secondaryText);
        CharSequence text = this.f.getText();
        if (text != null && text.length() != 0) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.profile.model.User r12) {
        /*
            r11 = this;
            boolean r0 = r12.isUserCancelled()
            if (r0 != 0) goto L63
            int r1 = r12.getFollowStatus()
            r4 = 2
            r3 = 1
            r2 = 0
            r5 = 8
            if (r1 == 0) goto L79
            if (r1 == r3) goto L64
            if (r1 == r4) goto L64
            r0 = 4
            if (r1 == r0) goto L79
        L18:
            android.widget.TextView r0 = r11.v
            r0.setVisibility(r5)
            boolean r0 = r12.isUserCancelled()
            if (r0 != 0) goto L29
            int r0 = r12.getFollowStatus()
            if (r0 == r4) goto L35
        L29:
            int r0 = r12.getFollowStatus()
            if (r0 != r3) goto L63
            int r0 = r12.getFollowerStatus()
            if (r0 != r3) goto L63
        L35:
            android.widget.TextView r0 = r11.v
            r0.setVisibility(r2)
            java.util.Map<java.lang.Integer, java.lang.String> r0 = X.C19460310y6.LIZ
            java.lang.String r3 = r11.j2()
            java.lang.String r2 = "friend"
            java.lang.String r4 = "show_label"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r1.appendParam(r0, r3)
            java.lang.String r0 = "label_type"
            r1.appendParam(r0, r2)
            java.util.Map r5 = r1.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.following.FollowRelationMobHelper"
            java.lang.String r7 = "com.ss.android.ugc.aweme.following.FollowRelationMobHelper"
            java.lang.String r8 = "logFollowLabelShow"
            java.lang.String r9 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
        L63:
            return
        L64:
            android.widget.FrameLayout r0 = r11.x
            r0.setVisibility(r5)
            android.widget.TextView r0 = r11.u
            r0.setVisibility(r2)
            android.widget.TextView r1 = r11.u
            java.lang.String r0 = "mVariantFollowBtn"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            t2(r1)
            goto L18
        L79:
            android.widget.TextView r0 = r11.u
            r0.setVisibility(r5)
            android.widget.FrameLayout r0 = r11.x
            r0.setVisibility(r2)
            android.widget.FrameLayout r1 = r11.x
            java.lang.String r0 = "followButtonContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            t2(r1)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19465910z0.s2(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public void v2(User item) {
        int i;
        int size;
        InterfaceC1082820eAv interfaceC1082820eAv;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        IImUserActiveService userActiveStatusService;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(item, "item");
        ((C19442610vF) this.p.getValue()).LJ(item);
        C1034290cue c1034290cue = (C1034290cue) this.n.getValue();
        getAdapterPosition();
        c1034290cue.LIZ(item);
        this.h.setPlaceHolder(R.drawable.__res_0x7f081861);
        RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) this.o.getValue();
        getAdapterPosition();
        relationUserNameBlock.LIZ(item);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS16S0200000_2(item, this, 578));
        this.r = item;
        boolean z = false;
        String uid = null;
        if (this.q == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                ImageView imageView = this.g;
                UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.FOLLOWING_LIST_PULL;
                LifecycleOwner lifecycleOwner = this.a;
                if (lifecycleOwner instanceof Fragment) {
                    fragment = (Fragment) lifecycleOwner;
                } else {
                    fragment = null;
                }
                activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ(imageView, userActiveFetchScene, fragment);
            } else {
                activeStatusViewHolderHolderLIZIZ = null;
            }
            this.q = activeStatusViewHolderHolderLIZIZ;
        }
        User user = this.r;
        if (user != null && (interfaceC1082820eAv = this.q) != null) {
            interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10z5
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) {
                    AbstractC19466110z2 abstractC19466110z2 = this;
                    abstractC19466110z2.s = pair;
                    abstractC19466110z2.q2();
                    AbstractC19466110z2 abstractC19466110z22 = this;
                    User user2 = abstractC19466110z22.r;
                    if (user2 != null && !user2.isUserCancelled()) {
                        abstractC19466110z22.o2(user2);
                    }
                }
            });
        }
        q2();
        o2(item);
        this.itemView.getContext();
        C1830110xcE.LIZ(this.l, item, false);
        FollowUserButton followUserButton = this.e;
        User user2 = this.r;
        if (user2 != null) {
            uid = user2.getUid();
        }
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            i = 8;
        } else {
            i = 0;
        }
        followUserButton.setVisibility(i);
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJIJI(item, j2(), this.b, this.s, false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("second_page", m2())));
        C140Q c140q = C140Q.b;
        String uid2 = item.getUid();
        if (uid2 == null) {
            uid2 = "";
        }
        Set<C19470910zo<String>> setQuery = c140q.query(uid2);
        if (setQuery != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setQuery) {
                if (((C19470910zo) obj).LIZJ) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS1S0201000_2(size, this, item, 27));
        s2(item);
        A2(size, item);
        if (item.isUserCancelled()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf).setVisibility(8);
            this.v.setVisibility(8);
            this.g.setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf).setVisibility(0);
        }
        Map<Integer, String> map2 = C19460310y6.LIZ;
        boolean zIsUserCancelled = item.isUserCancelled();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf).getVisibility() == 0) {
            z = true;
        }
        C19460310y6.LJJIII(zIsUserCancelled, z);
    }

    @Override // X.AbstractC19466110z2
    public void p2(View view, User user) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        r2(view, user);
    }

    public void A2(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (C218000lz.LIZ) {
            C2(i, user);
            return;
        }
        TextView mVariantFollowBtn = this.u;
        Intrinsics.checkNotNullExpressionValue(mVariantFollowBtn, "mVariantFollowBtn");
        z2(R.drawable.__res_0x7f085025, R.string.__res_0x7f11328a, mVariantFollowBtn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS16S0200000_2(this, user, 573));
    }

    public final void C2(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (i > 0) {
            ViewGroup.LayoutParams layoutParams = this.u.getLayoutParams();
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams);
            TextView mVariantFollowBtn = this.u;
            Intrinsics.checkNotNullExpressionValue(mVariantFollowBtn, "mVariantFollowBtn");
            z2(R.drawable.__res_0x7f085025, R.string.__res_0x7f11328a, mVariantFollowBtn);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS16S0200000_2(this, user, 574));
            return;
        }
        TextView mVariantFollowBtn2 = this.u;
        Intrinsics.checkNotNullExpressionValue(mVariantFollowBtn2, "mVariantFollowBtn");
        z2(0, R.string.__res_0x7f113275, mVariantFollowBtn2);
        ViewGroup.LayoutParams layoutParams2 = this.u.getLayoutParams();
        layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS16S0200000_2(this, user, 575));
    }

    @Override // X.AbstractC19466110z2
    public final void r2(View view, User item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        String uid = item.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        String secUid = item.getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", j2());
        smartRouteBuildRoute.withParam("uid", uid);
        smartRouteBuildRoute.withParam("sec_user_id", str);
        smartRouteBuildRoute.withParam("from_pre", l2());
        smartRouteBuildRoute.withParam("following_list_sort_type", !TextUtils.isEmpty(this.y.A) ? 1 : 0);
        smartRouteBuildRoute.withParam("profile_enterprise_type", item.getCommerceUserLevel());
        smartRouteBuildRoute.open();
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJI(item, j2(), this.b, this.y.B, 24);
    }

    public final void x2(User user, String secondInfoText) {
        int size;
        String strValueOf;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(secondInfoText, "secondInfoText");
        List<Long> notSeenItemIdList = user.getNotSeenItemIdList();
        if (notSeenItemIdList != null && !notSeenItemIdList.isEmpty()) {
            C140Q c140q = C140Q.b;
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            Set<C19470910zo<String>> setQuery = c140q.query(uid);
            if (setQuery != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : setQuery) {
                    if (((C19470910zo) obj).LIZJ) {
                        arrayList.add(obj);
                    }
                }
                size = arrayList.size();
                if (size > 10) {
                    strValueOf = "10+";
                }
                this.f.setText(this.d.getContext().getString(R.string.__res_0x7f113288, strValueOf));
                return;
            }
            size = 0;
            strValueOf = String.valueOf(size);
            if (size <= 0) {
                this.f.setText("");
                return;
            }
            this.f.setText(this.d.getContext().getString(R.string.__res_0x7f113288, strValueOf));
            return;
        }
        this.f.setText(secondInfoText);
    }

    public static void z2(int i, int i2, TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setText(ResUtilKt.getString(i2));
        view.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
        int iDp2px = 0;
        view.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
        if (i != 0) {
            iDp2px = UnitUtils.dp2px(4.0d);
        }
        view.setCompoundDrawablePadding(iDp2px);
        view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f084edf));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19465910z0(C19457510xe c19457510xe, View view, FragmentActivity lifecycle, String previousPage) {
        super(view, lifecycle, previousPage);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.y = c19457510xe;
        this.f3967t = lifecycle;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_f_res_0x7f0ac46b);
        this.u = textView;
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jco);
        ImageView mMoreOptionImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3t);
        this.w = mMoreOptionImageView;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jbr);
        Intrinsics.checkNotNull(frameLayout);
        t2(frameLayout);
        this.x = frameLayout;
        Intrinsics.checkNotNullExpressionValue(mMoreOptionImageView, "mMoreOptionImageView");
        mMoreOptionImageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.rightMargin = 0;
        layoutParams2.setMarginEnd(0);
        t2(mMoreOptionImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mMoreOptionImageView, new ACListenerS37S0200000_24(c19457510xe, this, 44));
        textView.setVisibility(0);
        t2(textView);
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 358)), new AObjectS175S0100000_38(this, 39));
    }

    public void D2(View view, User user, boolean z, boolean z2) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJIILLIIL(user, j2(), this.b, "");
        DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(RecentUpdateUnreadDataExtension.class, this.y.y.getPayload());
        detailFeedRouterBuildRoute.uiExtension(RecentUpdateUnreadUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(RecentUpdateUnreadFeedComponentExtension.class);
        detailFeedRouterBuildRoute.mobExtension(RecentUpdateUnreadFeedMobExtension.class);
        RecentUpdateFeedParam recentUpdateFeedParam = new RecentUpdateFeedParam();
        C19457510xe c19457510xe = this.y;
        if (Intrinsics.areEqual(this.b, "following")) {
            i = 2;
        } else {
            i = 1;
        }
        recentUpdateFeedParam.setFromScene(i);
        recentUpdateFeedParam.setInitialIndex(getAdapterPosition());
        recentUpdateFeedParam.setFrom("following_recent_update");
        HashMap<String, String> extra = recentUpdateFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        if (c19457510xe.y.Wl0() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extra.put("is_single_user", str);
        recentUpdateFeedParam.setEnterFrom(j2());
        recentUpdateFeedParam.setPreviousPage(this.b);
        recentUpdateFeedParam.setUid(c19457510xe.y.getParam().LIZ);
        recentUpdateFeedParam.setSecUid(c19457510xe.y.getParam().LIZIZ);
        recentUpdateFeedParam.setIgnoreUnfollowed(z);
        recentUpdateFeedParam.setSkipAllUpdateWatchedAuthor(z2);
        detailFeedRouterBuildRoute.feedParam(recentUpdateFeedParam);
        KeyEventDispatcher.Component component = this.y.x;
        Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener");
        detailFeedRouterBuildRoute.listener((IDetailFeedListener) component, this.y.x);
        detailFeedRouterBuildRoute.open();
    }
}
