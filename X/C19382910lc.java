package X;

import Y.ACListenerS4S0300000_2;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.closefriends.BaseCloseFriendsViewHolder;
import com.ss.android.ugc.aweme.closefriends.exp.CloseFriendsChooseMobSwitch;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19382910lc extends BaseCloseFriendsViewHolder {
    public final C19383310lg e;
    public final boolean f;
    public final Function1<String, Boolean> g;
    public final View h;
    public final View i;
    public final AvatarImageWithVerify j;
    public final DmtTextView k;
    public final RelationUserNameBlock l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f3948m;
    public final DmtTextView n;
    public InterfaceC1082820eAv o;
    public final ImageView p;
    public final Lazy q;

    public final String i2() {
        String strLLLZZIL;
        if (CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
            int i = this.e.LIZIZ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (!((Boolean) CloseFriendsChooseMobSwitch.LIZ.getValue()).booleanValue()) {
                                return "privacy_status_settings";
                            }
                            return "close_friends_choose_popup";
                        }
                        return "";
                    }
                    return "close_friends_choose_popup";
                }
                return "close_friends_guide_popup";
            }
            return "close_friends_unlock_popup";
        }
        if (this.e.LJFF) {
            return "close_friends_moment_popup";
        }
        InterfaceC19383210lf interfaceC19383210lf = this.a;
        if (interfaceC19383210lf != null && (strLLLZZIL = interfaceC19383210lf.LLLZZIL()) != null) {
            return strLLLZZIL;
        }
        return "";
    }

    public final void j2(User user) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, "aweme://user/profile/");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("enter_from", "close_friends_moment");
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click");
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.CloseFriendsItemHolder", "com.ss.android.ugc.aweme.closefriends.CloseFriendsItemHolder", "goToProfilePage", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.BaseCloseFriendsViewHolder
    public final void h2(Object data, C19383910lm friendListRange) {
        FriendList friendList;
        UrlModel avatarThumb;
        String customVerify;
        String enterpriseVerifyReason;
        Integer numValueOf;
        String weiboVerify;
        UserCertInfo accountCertInfoStruct;
        String uid;
        IImUserActiveService userActiveStatusService;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(friendListRange, "friendListRange");
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ = null;
        if ((data instanceof FriendList) && (friendList = (FriendList) data) != null) {
            User user = friendList.getUser();
            if (user != null) {
                avatarThumb = user.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            User user2 = friendList.getUser();
            if (user2 != null) {
                customVerify = user2.getCustomVerify();
            } else {
                customVerify = null;
            }
            User user3 = friendList.getUser();
            if (user3 != null) {
                enterpriseVerifyReason = user3.getEnterpriseVerifyReason();
            } else {
                enterpriseVerifyReason = null;
            }
            User user4 = friendList.getUser();
            if (user4 != null) {
                numValueOf = Integer.valueOf(user4.getVerificationType());
            } else {
                numValueOf = null;
            }
            User user5 = friendList.getUser();
            if (user5 != null) {
                weiboVerify = user5.getWeiboVerify();
            } else {
                weiboVerify = null;
            }
            User user6 = friendList.getUser();
            if (user6 != null) {
                accountCertInfoStruct = user6.getAccountCertInfoStruct();
            } else {
                accountCertInfoStruct = null;
            }
            this.j.setUserData(new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, accountCertInfoStruct));
            final User user7 = friendList.getUser();
            String str = "";
            boolean z = false;
            if (user7 != null) {
                String strLIZIZ = UserNameUtils.LIZIZ(user7, "");
                this.j.setContentDescription(strLIZIZ);
                this.itemView.setContentDescription(strLIZIZ);
                if (this.o == null) {
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                        activeStatusViewHolderHolderLJ = userActiveStatusService.LJ(this.p, UserActiveFetchScene.FOLLOWING_LIST_PULL, this.c.getContext());
                    }
                    this.o = activeStatusViewHolderHolderLJ;
                }
                InterfaceC1082820eAv interfaceC1082820eAv = this.o;
                if (interfaceC1082820eAv != null) {
                    interfaceC1082820eAv.LIZIZ(user7.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10li
                        @Override // X.InterfaceC781030Ude
                        public final void LIZ(Pair<Boolean, String> pair) {
                            User user8;
                            ImageView imageView;
                            C19382910lc c19382910lc = this.LIZ;
                            User user9 = user7;
                            c19382910lc.getClass();
                            if (((user9 != null && (AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromUser(user9, AFLambdaS391S0000000_33.get$arr$(68)) != null || !TextUtils.isEmpty(user9.getCustomVerify()) || !TextUtils.isEmpty(user9.getEnterpriseVerifyReason()) || user9.getVerificationType() == 2 || user9.getVerificationType() == 3 || !TextUtils.isEmpty(user9.getWeiboVerify()))) || (user8 = user7) == null || user8.getFollowStatus() != 2) && (imageView = this.LIZ.p) != null) {
                                imageView.setVisibility(8);
                            }
                            C19382910lc c19382910lc2 = this.LIZ;
                            pair.getFirst().booleanValue();
                            c19382910lc2.getClass();
                            C19382910lc c19382910lc3 = this.LIZ;
                            pair.getFirst();
                            c19382910lc3.getClass();
                        }
                    });
                }
                RelationUserNameBlock relationUserNameBlock = this.l;
                getAdapterPosition();
                relationUserNameBlock.LIZ(user7);
                AvatarImageWithVerify avatarImageWithVerify = this.j;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify, new ACListenerS4S0300000_2(avatarImageWithVerify, this, user7, 54));
                DmtTextView dmtTextView = this.k;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS4S0300000_2(dmtTextView, this, user7, 55));
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, this, user7, 57));
                ((InterfaceC1402490mUW) this.q.getValue()).LIZIZ(user7);
                FrameLayout frameLayout = this.f3948m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) this.n.getText());
                sb.append("，按钮");
                frameLayout.setContentDescription(StringBuilderCache.release(sb));
                FrameLayout btnWrapLayout = this.f3948m;
                Intrinsics.checkNotNullExpressionValue(btnWrapLayout, "btnWrapLayout");
                ViewExtensionFunctionsKt.onDebounceClick(500L, btnWrapLayout, new ALambdaS913S0100000_29(this, 114));
            }
            User user8 = friendList.getUser();
            if (user8 != null && (uid = user8.getUid()) != null) {
                str = uid;
            }
            boolean zBooleanValue = this.g.invoke(str).booleanValue();
            if (zBooleanValue) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("highlight uid=");
                sb2.append(str);
                C103Y.LIZ(StringBuilderCache.release(sb2));
            }
            boolean z2 = this.e.LIZ;
            int i = R.drawable.__res_0x7f0820be;
            if (z2 && !C8284035j.LIZ()) {
                if (zBooleanValue) {
                    if (getAdapterPosition() == friendListRange.LIZ) {
                        i = R.drawable.__res_0x7f0820ae;
                    } else {
                        i = R.drawable.__res_0x7f0820af;
                    }
                } else if (getAdapterPosition() != friendListRange.LIZ) {
                    i = R.drawable.__res_0x7f0820bc;
                }
                this.i.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), i));
                View divider = this.h;
                Intrinsics.checkNotNullExpressionValue(divider, "divider");
                if (getAdapterPosition() < friendListRange.LIZ) {
                    z = true;
                }
                ViewExtentionKt.LIZIZ(divider, z);
                return;
            }
            if (friendListRange.LIZ == 0) {
                z = true;
            }
            if (z && this.f) {
                View view = this.h;
                if (view != null) {
                    view.setVisibility(8);
                }
                this.i.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0820b9));
                return;
            }
            if (getAdapterPosition() == friendListRange.LIZ) {
                View view2 = this.h;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                this.i.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0820be));
                return;
            }
            if (getAdapterPosition() == 0 && this.f) {
                View divider2 = this.h;
                Intrinsics.checkNotNullExpressionValue(divider2, "divider");
                C1373670lk2.LJI(divider2);
                this.i.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0820c0));
                return;
            }
            this.i.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0820bc));
            View divider3 = this.h;
            Intrinsics.checkNotNullExpressionValue(divider3, "divider");
            C1373670lk2.LJI(divider3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19382910lc(InterfaceC19383210lf interfaceC19383210lf, LifecycleOwner lifecycleOwner, ViewGroup parent, C19383310lg displayConfig, boolean z, Function1 needHighlight) {
        ImageView imageView;
        super(interfaceC19383210lf, lifecycleOwner, parent, R.layout.__res_0x7f0d12e4);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(displayConfig, "displayConfig");
        Intrinsics.checkNotNullParameter(needHighlight, "needHighlight");
        this.e = displayConfig;
        this.f = z;
        this.g = needHighlight;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = avatarImageWithVerify;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.k = dmtTextView;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ivz);
        this.f3948m = frameLayout;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cfs);
        this.n = dmtTextView2;
        View view = this.itemView;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4l4_res_0x7f0ac68f);
        } else {
            imageView = null;
        }
        this.p = imageView;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 140));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0873b0);
        if (frameLayout != null) {
            C1044620dBJ.LJJJLL(frameLayout, MomentService.INSTANCE.LJJJJLL().LIZ(38));
        }
        if (dmtTextView2 != null) {
            ViewGroup.LayoutParams layoutParams = dmtTextView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = MomentService.INSTANCE.LJJJJLL().LIZ(28);
            }
            dmtTextView2.requestLayout();
        }
        avatarImageWithVerify.LJ();
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = lifecycleOwner;
        c19439810un.LIZ = false;
        this.l = new RelationUserNameBlock(dmtTextView, null, new C19439710um(c19439810un));
    }
}
