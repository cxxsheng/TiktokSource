package X;

import X.C19405810pJ;
import Y.ACListenerS36S0300000_38;
import Y.ACListenerS41S0200000_29;
import Y.ACListenerS50S0200000_38;
import Y.ACListenerS73S0100000_36;
import Y.ACListenerS75S0100000_38;
import Y.AContinuationS96S1100000_36;
import Y.AObjectS129S0000000_38;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ImLightInteractionButtonEnhanceExperiment;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;

/* renamed from: X.10pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19405810pJ extends AbstractC19405910pK {
    public final LifecycleOwner a;
    public IMUser b;
    public User c;
    public final InterfaceC19299710Vs d;
    public final InterfaceC398340Fcr e;
    public AvatarImageWithVerify f;
    public TextView g;
    public TextView h;
    public ImageView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f3953m;
    public FollowUserBtn n;
    public ImageView o;
    public DmtTextView p;
    public final String q;
    public final String r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<View> f3954t;
    public final C19442610vF u;
    public InterfaceC1082820eAv v;
    public EntryLightInteractionConf w;
    public Set<String> x;
    public InterfaceC1861020yQ5 y;

    public final void m2() {
        k2("click");
        if (this.w != null && this.c != null) {
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(this.w);
            c1735060v8v.LJIILIIL(this.c.getUid());
            c1735060v8v.LJI(new C1734970v8m("friends_list", (String) null, (LightInteractiveReplyParams) null));
            c1735060v8v.LIZIZ(new C1737590vD0(this.k, this.f));
            c1735060v8v.LJII(new C1382170lxk(true, (String) null));
            C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
            Lazy lazy = IMSendMessageLinkUtils.LIZ;
            IMSendMessageLinkUtils.LIZ(this.k, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
            IMProxy.get().getInteractionService().LIZJ(c1735050v8uLIZ);
            return;
        }
        IExternalConversationService conversationService = IMProxy.get().getConversationService();
        Context context = this.itemView.getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = this.c.getUid();
        c0lkr.LJI = this.r;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", this.q);
        eventMapBuilderNewBuilder.appendParam("is_online", String.valueOf(this.s));
        c0lkr.LIZIZ(eventMapBuilderNewBuilder.builder());
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
    }

    @Override // X.AbstractC19405910pK
    public final void h2(Set<String> set) {
        this.x = set;
    }

    public final void k2(String str) {
        int i;
        if (TextUtils.equals(str, "show")) {
            i = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i = 1;
        }
        Task.delay(i).continueWith(new AContinuationS96S1100000_36(this, str, 0));
    }

    public static boolean l2(UserVerify userVerify) {
        String customVerify;
        int iIntValue;
        if (userVerify == null) {
            return false;
        }
        if (TextUtils.isEmpty(userVerify.getCustomVerify())) {
            customVerify = userVerify.getWeiboVerify();
        } else {
            customVerify = userVerify.getCustomVerify();
        }
        if (userVerify.getVerificationType() == null) {
            iIntValue = -1;
        } else {
            iIntValue = userVerify.getVerificationType().intValue();
        }
        if ((userVerify.getUserCertInfo() == null || AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromCertInfo(userVerify.getUserCertInfo(), new AObjectS129S0000000_38(2)) == null) && TextUtils.isEmpty(userVerify.getCustomVerify()) && TextUtils.isEmpty(userVerify.getEnterpriseVerifyReason()) && iIntValue != 2 && iIntValue != 3 && TextUtils.isEmpty(customVerify)) {
            return false;
        }
        return true;
    }

    public final void j2(final boolean z, boolean z2) {
        User user;
        if (this.n != null && (user = this.c) != null && z) {
            this.u.LJ(user);
            if (z2) {
                Iterator<View> it = this.f3954t.iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(0);
                }
                this.f3954t.clear();
                this.n.setVisibility(8);
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.right);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup)) {
                return;
            }
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (i < viewGroup.getChildCount()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != this.n) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                        this.f3954t.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                    i++;
                } else {
                    this.n.setVisibility(0);
                    this.u.e = new InterfaceC19443510vO() { // from class: X.10pI
                        @Override // X.InterfaceC19443510vO
                        public final void LIZ(FollowStatus followStatus) {
                            boolean z3;
                            C19405810pJ c19405810pJ = this.LIZ;
                            boolean z4 = z;
                            c19405810pJ.getClass();
                            if (TextUtils.equals(followStatus.getUserId(), c19405810pJ.c.getUid())) {
                                c19405810pJ.b.setFollowStatus(followStatus.getFollowStatus());
                                c19405810pJ.c.setFollowStatus(followStatus.getFollowStatus());
                                if (c19405810pJ.c.isFamiliar() || (c19405810pJ.c.getFollowStatus() != 0 && c19405810pJ.c.getFollowStatus() != 4)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                c19405810pJ.j2(z4, z3);
                            }
                        }
                    };
                    return;
                }
            }
        }
    }

    @Override // X.AbstractC19405910pK
    public final void i2(IMUser iMUser, String str) {
        String strConvertPinyinToChinese;
        boolean z;
        boolean z2;
        TextView textView;
        iMUser.setRemarkPinyin(IMProxy.get().getContactService().convertChineseToPinyin(iMUser.getRemarkName()).toLowerCase(Locale.ENGLISH));
        this.b = iMUser;
        final User user = IMUser.toUser(iMUser);
        this.c = user;
        if (user.getFollowStatus() == 2) {
            user.setFollowerStatus(1);
        }
        this.w = IMProxy.get().getInteractionService().LJIIIIZZ("friend_list", iMUser.getSecUid());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS36S0300000_38(user, iMUser, this, 4));
        View view = this.k;
        if (view != null) {
            Lazy lazy = IMSendMessageLinkUtils.LIZ;
            IMSendMessageLinkUtils.LIZIZ(view, iMUser.getUid());
            if (this.w != null) {
                CharSequence charSequenceLJIIIZ = IMProxy.get().getInteractionService().LJIIIZ(this.w, ((TextView) this.k).getLineHeight());
                if (!TextUtils.isEmpty(charSequenceLJIIIZ)) {
                    ((TextView) this.k).setText(charSequenceLJIIIZ);
                    C1362860lSb.LIZJ(this.k);
                }
            }
            this.k.setVisibility(0);
            this.i.setVisibility(8);
            this.k.setBackgroundResource(R.drawable.__res_0x7f0820de);
            ((TextView) this.k).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextPrimary));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS75S0100000_38(this, 16));
        }
        View view2 = this.f3953m;
        if (view2 != null) {
            view2.setVisibility(0);
            this.j.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f3953m, new ACListenerS50S0200000_38(this, user, 8));
            C563590Lwo.LIZ(this.f3953m, UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(26.0d), UnitUtils.dp2px(26.0d));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS41S0200000_29(this, user, 16));
        if (IMProxy.get().isImReduction()) {
            View view3 = this.k;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            ImageView imageView = this.i;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
        final UserVerify userVerify = new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct());
        this.f.setUserData(userVerify);
        TextView textView2 = this.g;
        if (TextUtils.isEmpty(str)) {
            textView2.setText(UserNameUtils.LIZ(iMUser));
        } else {
            if (iMUser.getSearchType() == 5) {
                strConvertPinyinToChinese = IMProxy.get().getContactService().convertPinyinToChinese(UserNameUtils.LIZLLL(iMUser), iMUser.getRemarkPinyin(), iMUser.getRemarkInitial(), str);
            } else if (iMUser.getSearchType() == 3) {
                strConvertPinyinToChinese = IMProxy.get().getContactService().convertPinyinToChinese(iMUser.getNickName(), iMUser.getNickNamePinyin(), iMUser.getNickNameInitial(), str);
            } else {
                strConvertPinyinToChinese = str;
            }
            C19406010pL.LLLLZLL(0, textView2, UserNameUtils.LIZ(iMUser), strConvertPinyinToChinese);
        }
        TextView textView3 = this.h;
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(iMUser.getSignature())) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(iMUser.getSignature());
                textView3.setVisibility(0);
            }
        } else if (iMUser.getSearchType() == 5) {
            if (TextUtils.isEmpty(iMUser.getSignature())) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(iMUser.getSignature());
                textView3.setVisibility(0);
            }
        } else if (iMUser.getSearchType() == 3) {
            if (TextUtils.isEmpty(UserNameUtils.LIZLLL(iMUser))) {
                if (TextUtils.isEmpty(iMUser.getSignature())) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(iMUser.getSignature());
                    textView3.setVisibility(0);
                }
            } else {
                C19406010pL.LLLLZLL(3, textView3, AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1131d6, iMUser.getNickName()), IMProxy.get().getContactService().convertPinyinToChinese(iMUser.getNickName(), iMUser.getNickNamePinyin(), iMUser.getNickNameInitial(), str));
                textView3.setVisibility(0);
            }
        } else if (iMUser.getSearchType() == 0) {
            String phoneNumber = iMUser.getPhoneNumber();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116ffc));
            sb.append(phoneNumber);
            C19406010pL.LLLLZLL(4, textView3, StringBuilderCache.release(sb), phoneNumber);
            textView3.setVisibility(0);
        } else if (iMUser.getSearchType() == 1) {
            String displayId = iMUser.getDisplayId();
            String strConvertPinyinToChinese2 = IMProxy.get().getContactService().convertPinyinToChinese(displayId, IMProxy.get().getContactService().convertChineseToPinyin(displayId).toLowerCase(Locale.getDefault()), IMProxy.get().getContactService().convertChineseToPinyinInitial(displayId), str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f113a77));
            sb2.append(displayId);
            C19406010pL.LLLLZLL(4, textView3, StringBuilderCache.release(sb2), strConvertPinyinToChinese2);
            textView3.setVisibility(0);
        } else if (iMUser.getSearchType() == 2) {
            C19406010pL.LLLLZLL(6, textView3, AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f113d86, iMUser.getContactName()), IMProxy.get().getContactService().convertPinyinToChinese(iMUser.getContactName(), iMUser.getContactNamePinyin(), iMUser.getContactNameInitial(), str));
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        if (!TextUtils.equals(this.r, "familiar_search_result") && !TextUtils.equals(this.r, "personal_homepage_search_result") && !TextUtils.equals(this.r, "homepage_icon_friends_search_result")) {
            z = false;
        } else {
            z = true;
        }
        if (user.isFamiliar() || (user.getFollowStatus() != 0 && user.getFollowStatus() != 4)) {
            z2 = true;
        } else {
            z2 = false;
        }
        j2(z, z2);
        if (!z || z2) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.r);
            eventMapBuilderNewBuilder.appendParam("previous_page", this.q);
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            eventMapBuilderNewBuilder.appendParam("index", getAdapterPosition() + 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FriendsSearchAdapter", "com.ss.android.ugc.aweme.following.FriendsSearchAdapter$ViewHolder", "updateUI", "(Lcom/ss/android/ugc/aweme/im/service/model/IMUser;Ljava/lang/String;)V", "0");
        }
        if (this.k.getVisibility() == 0) {
            k2("show");
        }
        if (this.v == null && (textView = this.h) != null && (textView.getContext() instanceof FragmentActivity) && ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService() != null) {
            this.v = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService().LJ(this.o, UserActiveFetchScene.FOLLOWING_LIST_PULL, this.h.getContext());
        }
        InterfaceC1082820eAv interfaceC1082820eAv = this.v;
        if (interfaceC1082820eAv != null) {
            interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.0yF6
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair pair) {
                    ImageView imageView2;
                    C19405810pJ c19405810pJ = this.LIZ;
                    UserVerify userVerify2 = userVerify;
                    User user2 = user;
                    c19405810pJ.getClass();
                    if (C19405810pJ.l2(userVerify2) && c19405810pJ.o != null && user2.getFollowStatus() != 2) {
                        c19405810pJ.o.setVisibility(8);
                    }
                    c19405810pJ.s = ((Boolean) pair.getFirst()).booleanValue() ? 1 : 0;
                    if (c19405810pJ.k != null) {
                        Lazy lazy2 = ImLightInteractionButtonEnhanceExperiment.LIZ;
                        EntryLightInteractionConf entryLightInteractionConf = c19405810pJ.w;
                        if (ImLightInteractionButtonEnhanceExperiment.LIZ() && entryLightInteractionConf != null && ((Boolean) pair.getFirst()).booleanValue() && (imageView2 = c19405810pJ.o) != null && (imageView2.getVisibility() == 0 || C19405810pJ.l2(userVerify2))) {
                            c19405810pJ.k.setBackgroundResource(R.drawable.__res_0x7f0820e0);
                            ((TextView) c19405810pJ.k).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c19405810pJ.itemView.getContext().getResources(), R.color.__res_0x7f060c5d));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19405810pJ.k, new ACListenerS73S0100000_36(c19405810pJ, 14));
                        } else {
                            c19405810pJ.k.setBackgroundResource(R.drawable.__res_0x7f0820de);
                            ((TextView) c19405810pJ.k).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c19405810pJ.itemView.getContext().getResources(), R.color.TextPrimary));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19405810pJ.k, new ACListenerS73S0100000_36(c19405810pJ, 15));
                        }
                    }
                }
            });
        }
        this.p.setVisibility(8);
        String strLIZJ = C1754620veT.LIZJ(this.b.getUid());
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.y;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        if (!strLIZJ.isEmpty()) {
            if (this.y == null) {
                this.y = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup)) {
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZJ, "friend_list", false, StreakUIConfigParams.newBuilder().LIZ, (WeakReference<InterfaceC1082350eAA>) null);
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.y;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.setViewVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    this.y.LIZ(c15ny);
                }
            }
        }
    }

    public C19405810pJ(final View view, Bundle bundle, LifecycleOwner lifecycleOwner) {
        super(view);
        this.f3954t = new ArrayList<>(4);
        this.y = null;
        new Unbinder(this, view) { // from class: com.ss.android.ugc.aweme.following.FriendsSearchAdapter$ViewHolder_ViewBinding
            public C19405810pJ LIZ;

            @Override // butterknife.Unbinder
            public final void unbind() {
                C19405810pJ c19405810pJ = this.LIZ;
                if (c19405810pJ != null) {
                    this.LIZ = null;
                    c19405810pJ.f = null;
                    c19405810pJ.g = null;
                    c19405810pJ.h = null;
                    c19405810pJ.i = null;
                    c19405810pJ.j = null;
                    c19405810pJ.k = null;
                    c19405810pJ.f3953m = null;
                    c19405810pJ.n = null;
                    c19405810pJ.o = null;
                    c19405810pJ.p = null;
                    return;
                }
                throw new IllegalStateException("Bindings already cleared.");
            }

            {
                this.LIZ = this;
                this.f = (AvatarImageWithVerify) Utils.findRequiredViewAsType(view, R.id.iv_avatar, "field 'ivAvatar'", AvatarImageWithVerify.class);
                this.g = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_name, "field 'txtUserName'", TextView.class);
                this.h = (TextView) Utils.findRequiredViewAsType(view, R.id._2___res_0x7f0abe12, "field 'txtDesc'", TextView.class);
                this.i = (ImageView) Utils.findRequiredViewAsType(view, R.id.nh7, "field 'sendMsgImageView'", ImageView.class);
                this.j = Utils.findRequiredView(view, R.id.nae, "field 'remarkNameView'");
                this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnv);
                this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vza);
                this.f3953m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3t);
                this.n = (FollowUserBtn) Utils.findOptionalViewAsType(view, R.id._3o9_res_0x7f0ac0c0, "field 'txtFollow'", FollowUserBtn.class);
                this.o = (ImageView) Utils.findOptionalViewAsType(view, R.id._4l4_res_0x7f0ac68f, "field 'activeView'", ImageView.class);
                this.p = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.dfx, "field 'chatIconTV'", DmtTextView.class);
            }
        };
        if (bundle != null) {
            this.q = bundle.getString("previous_page", "");
            this.r = bundle.getString("enter_from", "");
        } else {
            this.q = "";
            this.r = "";
        }
        if (lifecycleOwner != null) {
            this.a = lifecycleOwner;
            Fragment fragment = (Fragment) lifecycleOwner;
            this.d = C19512111Fk.LIZIZ.getProfileMoreItemViewModel(fragment);
            this.e = C19391710n2.LIZIZ.LJIIJ(ViewModelProviders.of(fragment));
        }
        this.u = new C19442610vF((InterfaceC1382030lxW) this.n, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10p4
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 14;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int getChannelId() {
                return 236;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return this.LIZ.r;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                if ("personal_homepage_search_result".equals(this.LIZ.r)) {
                    return 31;
                }
                return 24;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LJFF() {
                IMUser iMUser;
                if (AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().canBeSearchedByPhoneNumberEnable() && (iMUser = this.LIZ.b) != null && iMUser.isRedPhoneNumber()) {
                    return 1427;
                }
                return 0;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str;
                String str2;
                String str3;
                String str4;
                if (i == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                C19405810pJ c19405810pJ = this.LIZ;
                followUserEvent.LJJJJZI = c19405810pJ.q;
                followUserEvent.LIZJ = c19405810pJ.r;
                followUserEvent.LJJLI = "follow_button";
                if (user.getFollowStatus() == 0) {
                    str2 = "1007";
                } else {
                    str2 = "1036";
                }
                followUserEvent.LJJJJZ = str2;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJLI = C192241102q.LIZIZ(user);
                if (AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().canBeSearchedByPhoneNumberEnable() && user.getUid() != null && this.LIZ.b != null && user.getUid().equals(this.LIZ.b.getUid())) {
                    followUserEvent.LLIIIILZ = Integer.valueOf(this.LIZ.b.isRedPhoneNumber() ? 1 : 0);
                }
                if (i == 0) {
                    if (user.getFollowStatus() == 2) {
                        str4 = "be_followed";
                    } else {
                        str4 = "unfollow";
                    }
                    followUserEvent.LJJZ = str4;
                } else {
                    if (user.getFollowerStatus() == 1) {
                        str3 = "mutual";
                    } else {
                        str3 = "single";
                    }
                    followUserEvent.LJJZ = str3;
                }
                followUserEvent.post();
            }
        }, false);
    }
}
