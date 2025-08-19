package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.IMGreetUserProfileCardInfoProvider;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedFamiliarUserProfileCardView$initRecyclerView$1$1;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedFamiliarUserProfileCardView$initRecyclerView$1$2;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.HollowAvatarView;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.LargeCardRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.UserProfileCardBackgroundImageView;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.experiment.FamiliarUserProfileCardTextSetting;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.CoverAndHeadImageInfo;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserAwemeCover;
import com.ss.android.ugc.aweme.relation.view.RelationTagLayout;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1Cqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247211Cqi extends FrameLayout implements InterfaceC1477705jg, InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC2247331Cqu, InterfaceC2247341Cqv {
    public static final List<String> K = new ArrayList();
    public List<? extends Aweme> A;
    public final Lazy B;
    public ActiveStatusViewHolderHolder C;
    public C831480Wcp D;
    public EntryLightInteractionConf E;
    public FragmentActivity F;
    public C2247261Cqn G;
    public String H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f4669J;
    public final CardView a;
    public final UserProfileCardBackgroundImageView b;
    public final View c;
    public final HollowAvatarView d;
    public final ImageView e;
    public final View f;
    public final DmtTextView g;
    public final RelationTagLayout h;
    public final View i;
    public final DmtTextView j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f4670m;
    public final DmtTextView n;
    public final LargeCardRecyclerView o;
    public final ViewOnTouchListenerC2204408db p;
    public Function0<Boolean> q;
    public Function1<? super Integer, Unit> r;
    public Function1<? super Integer, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public C057X f4671t;
    public boolean u;
    public boolean v;
    public LifecycleOwner w;
    public Function0<Unit> x;
    public Function1<? super String, Unit> y;
    public User z;

    @Override // X.InterfaceC2247331Cqu
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public boolean getMPageResumed() {
        return this.u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final BaseAdapter<Aweme> getMAdapter() {
        return (BaseAdapter) this.I.getValue();
    }

    public final InterfaceC19362810iN getMTagLayoutManager() {
        return (InterfaceC19362810iN) this.f4669J.getValue();
    }

    public final int getMTagWidth() {
        return ((Number) this.B.getValue()).intValue();
    }

    private final boolean getMIsNextCard() {
        Boolean boolValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User user = this.z;
        if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
            boolValueOf = Boolean.valueOf(recLargeCardUserExtra.isNextCard());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    private final boolean getMIsOnLine() {
        String secUid;
        Boolean first;
        User user = this.z;
        if (user != null && (secUid = user.getSecUid()) != null && (first = UserActiveStatusManager.LJIILJJIL(secUid).getFirst()) != null) {
            return first.booleanValue();
        }
        return false;
    }

    public final void LJIIJJI() {
        String uid;
        String secUid;
        User user = this.z;
        if (user != null && (secUid = user.getSecUid()) != null && this.E == null) {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            this.E = C2247371Cqy.LJIIIIZZ(secUid);
        }
        EntryLightInteractionConf entryLightInteractionConf = this.E;
        if (entryLightInteractionConf != null) {
            List<String> list = K;
            User user2 = this.z;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(list, uid)) {
                this.n.setText(C0FEA.LIZ(R.string.__res_0x7f111a0e));
                return;
            }
            CharSequence charSequenceLJIIIZ = LightInteractionService.LIZIZ.LJIIIZ(entryLightInteractionConf, this.n.getLineHeight());
            DmtTextView dmtTextView = this.n;
            if (charSequenceLJIIIZ.length() == 0) {
                charSequenceLJIIIZ = C0FEA.LIZ(R.string.__res_0x7f1112cf);
            }
            dmtTextView.setText(charSequenceLJIIIZ);
        }
    }

    @Override // X.InterfaceC2247331Cqu
    public final void unbind() {
        C2247351Cqw c2247351Cqw;
        String secUid;
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider;
        this.j.setText("");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.h);
        this.h.setVisibility(4);
        this.b.setVisibility(8);
        User user = this.z;
        if (user != null) {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF = C2247371Cqy.LJFF();
            if ((absIMGreetFeedDataProviderLJFF instanceof C2247351Cqw) && (c2247351Cqw = (C2247351Cqw) absIMGreetFeedDataProviderLJFF) != null && (secUid = user.getSecUid()) != null && (iMGreetUserProfileCardInfoProvider = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) c2247351Cqw.LIZJ).get(secUid)) != null) {
                iMGreetUserProfileCardInfoProvider.LIZJ = null;
            }
        }
    }

    public final void LJIJJ() {
        String uid;
        String str;
        String uid2;
        Integer numValueOf;
        Function0<Unit> function0 = this.x;
        if (function0 != null) {
            function0.invoke();
        }
        C057X c057x = this.f4671t;
        if (c057x != null) {
            c057x.LIZ();
        }
        if (NoDoubleClickUtils.LIZ(this, 500L)) {
            return;
        }
        User user = this.z;
        if (user != null && (uid2 = user.getUid()) != null) {
            new C1854550yFe();
            User user2 = this.z;
            if (user2 != null) {
                numValueOf = Integer.valueOf(user2.getFollowStatus());
            } else {
                numValueOf = null;
            }
            C1854550yFe.LJIILLIIL(uid2, String.valueOf(numValueOf), this.H, "click_friend_homepage_card");
        }
        C1672040tVH c1672040tVH = new C1672040tVH(getContext().hashCode(), 0);
        c1672040tVH.LIZJ = "click_hello_card";
        EventBusWrapper.post(new C1404830mYI(this.H, true));
        EventBusWrapper.post(c1672040tVH);
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击卡片进入个人主页");
        User user3 = this.z;
        if (user3 != null && (uid = user3.getUid()) != null) {
            String str2 = this.H;
            if (getMIsOnLine()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C2247371Cqy.LJIJI(str2, uid, "enter_profile", str);
        }
    }

    public final void LJIJ() {
        String uid;
        String uid2;
        String uid3;
        String uid4;
        String uid5;
        C057X c057x = this.f4671t;
        if (c057x != null) {
            c057x.LIZ();
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击打招呼按钮");
        List<String> list = K;
        User user = this.z;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(list, uid);
        String str = ProfileManager.VERSION;
        if (!zContains) {
            EntryLightInteractionConf entryLightInteractionConf = this.E;
            if (entryLightInteractionConf != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMGreet 发送按钮点击  confName = ");
                sb.append(entryLightInteractionConf.a);
                sb.append(' ');
                IMLog.LIZ(StringBuilderCache.release(sb));
                User user2 = this.z;
                if (user2 != null && (uid5 = user2.getUid()) != null) {
                    LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LJFF(entryLightInteractionConf);
                    c1735060v8v.LJIILIIL(uid5);
                    c1735060v8v.LJI(new C1734970v8m("click_friend_homepage_card", this.H, 4));
                    c1735060v8v.LJII(new C1382170lxk(false, 2));
                    C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                    DmtTextView dmtTextView = this.f4670m;
                    if (dmtTextView != null) {
                        C1744080vNT.LJI(dmtTextView, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                    }
                    lightInteractionService.LIZJ(c1735050v8uLIZ);
                }
                DuxToast.showText(getContext(), C0FEA.LIZ(R.string.__res_0x7f111b21));
                User user3 = this.z;
                if (user3 != null && (uid4 = user3.getUid()) != null) {
                    ((ArrayList) list).add(uid4);
                }
                this.n.setText(C0FEA.LIZ(R.string.__res_0x7f111a0e));
            }
            User user4 = this.z;
            if (user4 != null && (uid3 = user4.getUid()) != null) {
                String str2 = this.H;
                if (!getMIsOnLine()) {
                    str = "0";
                }
                C2247371Cqy.LJIJI(str2, uid3, "click_poke", str);
                return;
            }
            return;
        }
        User user5 = this.z;
        if (user5 == null || (uid2 = user5.getUid()) == null) {
            return;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = uid2;
        c0lkr.LJI = "friend_homepage_card_quickchat";
        c0lkr.LJII = "click_friend_homepage_card";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setNeedHalfScreen(true);
        businessExtra.setEnterFromForEnterMob(this.H);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        String str3 = this.H;
        if (!getMIsOnLine()) {
            str = "0";
        }
        C2247371Cqy.LJIJI(str3, uid2, "click_chat", str);
    }

    public final void LJIIIIZZ() {
        List<? extends Aweme> arrayList;
        List<? extends Aweme> arrayList2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float fDip2Px;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        float fDip2Px2;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        float fDip2Px3;
        float fDip2Px4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        float fDip2Px5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        float fDip2Px6;
        ViewGroup.MarginLayoutParams marginLayoutParams7;
        float fDip2Px7;
        float fDip2Px8;
        FrameLayout.LayoutParams layoutParams;
        float fDip2Px9;
        float fDip2Px10;
        ViewGroup.MarginLayoutParams marginLayoutParams8;
        float fDip2Px11;
        DmtTextView mIMGreetBtn = this.f4670m;
        Intrinsics.checkNotNullExpressionValue(mIMGreetBtn, "mIMGreetBtn");
        LJII(mIMGreetBtn);
        DmtTextView mIMGreetSecondBtn = this.n;
        Intrinsics.checkNotNullExpressionValue(mIMGreetSecondBtn, "mIMGreetSecondBtn");
        LJII(mIMGreetSecondBtn);
        CardView cardView = this.a;
        ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
        C831480Wcp c831480Wcp = this.D;
        layoutParams2.height = c831480Wcp.LIZLLL;
        if (c831480Wcp.LIZIZ) {
            cardView.getLayoutParams().width = (int) (this.D.LIZLLL * 0.75d);
        }
        cardView.requestLayout();
        C2247261Cqn c2247261Cqn = this.G;
        if (c2247261Cqn == null || (arrayList = c2247261Cqn.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        ViewGroup.LayoutParams layoutParams3 = this.b.getLayoutParams();
        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            if (LJIJI(arrayList)) {
                if (this.D.LIZJ) {
                    fDip2Px11 = UIUtils.dip2Px(getContext(), 98.0f);
                } else {
                    fDip2Px11 = UIUtils.dip2Px(getContext(), 118.0f);
                }
                marginLayoutParams8.height = (int) fDip2Px11;
            } else if (this.D.LIZJ) {
                marginLayoutParams8.height = (int) UIUtils.dip2Px(getContext(), 149.0f);
            } else {
                marginLayoutParams8.height = (int) UIUtils.dip2Px(getContext(), 169.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, marginLayoutParams8);
            this.b.requestLayout();
        }
        C2247261Cqn c2247261Cqn2 = this.G;
        if (c2247261Cqn2 == null || (arrayList2 = c2247261Cqn2.LIZIZ) == null) {
            arrayList2 = new ArrayList<>();
        }
        ViewGroup.LayoutParams layoutParams4 = this.c.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            if (LJIJI(arrayList2)) {
                if (this.D.LIZJ) {
                    fDip2Px10 = UIUtils.dip2Px(getContext(), 158.0f);
                } else {
                    fDip2Px10 = UIUtils.dip2Px(getContext(), 178.0f);
                }
                layoutParams.topMargin = (int) fDip2Px10;
            } else {
                if (this.D.LIZJ) {
                    fDip2Px9 = UIUtils.dip2Px(getContext(), 249.0f);
                } else {
                    fDip2Px9 = UIUtils.dip2Px(getContext(), 269.0f);
                }
                layoutParams.topMargin = (int) fDip2Px9;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
            this.c.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams5 = this.d.getLayoutParams();
        if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            if (LJIJI(arrayList2)) {
                if (this.D.LIZJ) {
                    fDip2Px8 = UIUtils.dip2Px(getContext(), 38.0f);
                } else {
                    fDip2Px8 = UIUtils.dip2Px(getContext(), 58.0f);
                }
                marginLayoutParams7.topMargin = (int) fDip2Px8;
            } else {
                if (this.D.LIZJ) {
                    fDip2Px7 = UIUtils.dip2Px(getContext(), 49.0f);
                } else {
                    fDip2Px7 = UIUtils.dip2Px(getContext(), 69.0f);
                }
                marginLayoutParams7.topMargin = (int) fDip2Px7;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams7);
            this.d.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams6 = this.g.getLayoutParams();
        if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
            if (this.D.LIZJ) {
                fDip2Px6 = UIUtils.dip2Px(getContext(), 0.0f);
            } else {
                fDip2Px6 = UIUtils.dip2Px(getContext(), 13.0f);
            }
            marginLayoutParams6.topMargin = (int) fDip2Px6;
            this.g.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams7 = this.f.getLayoutParams();
        if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
            if (this.D.LIZJ) {
                fDip2Px5 = UIUtils.dip2Px(getContext(), 33.0f);
            } else {
                fDip2Px5 = UIUtils.dip2Px(getContext(), 88.0f);
            }
            marginLayoutParams5.height = (int) fDip2Px5;
            this.f.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams8 = this.i.getLayoutParams();
        if (layoutParams8 instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams8;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (this.D.LIZJ) {
                fDip2Px4 = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px4 = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams.topMargin = (int) fDip2Px4;
            this.i.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams9 = this.j.getLayoutParams();
        if ((layoutParams9 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
            if (this.D.LIZJ) {
                fDip2Px3 = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px3 = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams4.topMargin = (int) fDip2Px3;
            this.j.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams10 = this.k.getLayoutParams();
        if ((layoutParams10 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams10) != null) {
            if (this.D.LIZJ) {
                fDip2Px2 = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px2 = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams3.topMargin = (int) fDip2Px2;
            this.k.requestLayout();
        }
        ViewGroup.LayoutParams layoutParams11 = this.l.getLayoutParams();
        if ((layoutParams11 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams11) != null) {
            if (this.D.LIZJ) {
                fDip2Px = UIUtils.dip2Px(getContext(), 11.0f);
            } else {
                fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams2.topMargin = (int) fDip2Px;
            this.l.requestLayout();
        }
    }

    public void setMPageResumed(boolean z) {
        this.u = z;
    }

    @Override // X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    public final boolean LJIJI(List<? extends Aweme> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC2247341Cqv
    public final void LJ(Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetUserInfoFailed: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        StringBuilderCache.release(sb);
    }

    public final int LJIILJJIL(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJIJI(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 120.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 200.0f);
        }
        return (int) fDip2Px;
    }

    public final int LJIILLIIL(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJIJI(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 94.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 157.0f);
        }
        return (int) fDip2Px;
    }

    public final int LJIIZILJ(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJIJI(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 18.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
        }
        return (int) fDip2Px;
    }

    @Override // X.InterfaceC2247331Cqu
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C1682500tm9.LIZ("onConfigurationChange");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.D = new C831480Wcp(context);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Cqr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(List<? extends Aweme> list) {
        this.A = CollectionsKt___CollectionsKt.take(list, 3);
        LargeCardRecyclerView largeCardRecyclerView = this.o;
        if (LJIJI(list)) {
            getMAdapter().setData(this.A);
            largeCardRecyclerView.setVisibility(0);
        } else {
            largeCardRecyclerView.setVisibility(8);
        }
    }

    public final int LJIILL(int i) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.fee114", "gcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.fee114", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedFamiliarUserProfileCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2247331Cqu
    public final void onViewHolderSelected(int i) {
        String uid;
        String str;
        LJIIJJI();
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        User user = this.z;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C2247271Cqo.LIZ(uid);
        String str2 = this.H;
        User user2 = this.z;
        if (getMIsOnLine()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C2247371Cqy.LJIJ(str2, user2, str);
    }

    @Override // X.InterfaceC2247341Cqv
    public final void LIZLLL(C2247261Cqn c2247261Cqn) {
        Integer numValueOf;
        Boolean boolValueOf;
        List<? extends Aweme> arrayList;
        User user;
        UrgeStruct urgeDetail;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd onGetCardInfoSuccess: userUrged:");
        User user2 = this.z;
        User user3 = null;
        if (user2 != null && (urgeDetail = user2.getUrgeDetail()) != null) {
            numValueOf = Integer.valueOf(urgeDetail.getUserUrged());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" isProfileDigged:");
        User user4 = this.z;
        if (user4 != null) {
            boolValueOf = Boolean.valueOf(user4.isProfileDigged);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        this.G = c2247261Cqn;
        if (c2247261Cqn != null) {
            user3 = c2247261Cqn.LIZ;
        }
        LJIJJLI(user3);
        C2247261Cqn c2247261Cqn2 = this.G;
        if (c2247261Cqn2 == null || (arrayList = c2247261Cqn2.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        LJIIJ(arrayList);
        if (c2247261Cqn != null && (user = c2247261Cqn.LIZ) != null) {
            LJIIIZ(user, arrayList);
            LJIJJLI(user);
            LJIIL(user);
            TimonTransmit.android_view_View_post(this, new RunnableC2247221Cqj(this, user));
            LJIILIIL(user);
        }
        LJIIIIZZ();
    }

    public final void LJII(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fDip2Px;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (this.D.LIZ <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 640, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                fDip2Px = UIUtils.dip2Px(getContext(), 4.0f);
            } else {
                fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
            }
            marginLayoutParams.topMargin = (int) fDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public final void LJIILIIL(User user) {
        float fDip2Px;
        if (C1675920tbX.LIZJ(user) && C1675920tbX.LIZIZ(user)) {
            this.b.setVisibility(4);
            C1682500tm9.LIZ("??lyd bindProfileBackground 无背景图");
            return;
        }
        this.b.setVisibility(0);
        UserProfileCardBackgroundImageView userProfileCardBackgroundImageView = this.b;
        if (LJIJI(this.A)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 128.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 210.0f);
        }
        userProfileCardBackgroundImageView.setAvatarSize((int) fDip2Px);
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        UserProfileCardBackgroundImageView userProfileCardBackgroundImageView2 = this.b;
        UrlModel urlModelLIZ = C1675920tbX.LIZ(user);
        imFrescoUtils.getClass();
        ImFrescoUtils.LIZ(userProfileCardBackgroundImageView2, urlModelLIZ, "FeedFamiliarUserProfileCardView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247211Cqi(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d17d8, this);
        setImportantForAccessibility(2);
        this.a = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8m);
        this.b = (UserProfileCardBackgroundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k79);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8h);
        this.d = (HollowAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8v);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8u);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2);
        this.h = (RelationTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7x);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.os5);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8o);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.os7);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fce);
        this.f4670m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8n);
        this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8q);
        this.o = (LargeCardRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bc__res_0x7f0a0d5d);
        this.p = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        this.u = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 226));
        this.D = new C831480Wcp(context);
        this.H = "";
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 224));
        this.f4669J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 225));
    }

    public final void LJIJJLI(User user) {
        User user2;
        User user3;
        User user4;
        if (user != null) {
            UrgeStruct urgeDetail = user.getUrgeDetail();
            if (urgeDetail != null && (user4 = this.z) != null) {
                user4.setUrgeDetail(urgeDetail);
            }
            User user5 = this.z;
            if (user5 != null) {
                user5.isProfileDigged = user.isProfileDigged;
                user5.setGender(user.getGender());
            }
            User user6 = this.z;
            if (user6 != null) {
                user6.userAge = user.userAge;
                user6.setShowGenderStrategy(user.getShowGenderStrategy());
            }
            User user7 = this.z;
            if (user7 != null) {
                user7.hideCity = user.hideCity;
                user7.setIsoCountryCode(user.getIsoCountryCode());
            }
            User user8 = this.z;
            if (user8 != null) {
                user8.setCity(user.getCity());
            }
            User user9 = this.z;
            if (user9 != null) {
                user9.setCountry(user.getCountry());
            }
            User user10 = this.z;
            if (user10 != null) {
                user10.setProvince(user.getProvince());
            }
            User user11 = this.z;
            if (user11 != null) {
                user11.setCityName(user.getCityName());
            }
            User user12 = this.z;
            if (user12 != null) {
                user12.setDistrict(user.getDistrict());
            }
            User user13 = this.z;
            if (user13 != null) {
                user13.hometownFellowship = user.hometownFellowship;
                user13.schoolName = user.schoolName;
            }
            UserAwemeCover dynamicCover = user.getDynamicCover();
            if (dynamicCover != null && (user3 = this.z) != null) {
                user3.setDynamicCover(dynamicCover);
            }
            User user14 = this.z;
            if (user14 != null) {
                user14.isBlock = user.isBlock;
                user14.setBlocked(user.isBlocked());
            }
            CoverAndHeadImageInfo coverInfo = user.getCoverInfo();
            if (coverInfo != null && (user2 = this.z) != null) {
                user2.setCoverInfo(coverInfo);
            }
        }
    }

    @Override // X.InterfaceC2247331Cqu
    public final void LIZIZ(final User user) {
        C2247261Cqn c2247261Cqn;
        Integer numValueOf;
        Integer numValueOf2;
        List<? extends Aweme> arrayList;
        boolean zBooleanValue;
        String strLJIIZILJ;
        C2247351Cqw c2247351Cqw;
        String secUid;
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider;
        C2247351Cqw c2247351Cqw2;
        List<? extends Aweme> list;
        C2247351Cqw c2247351Cqw3;
        String secUid2;
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider2;
        Intrinsics.checkNotNullParameter(user, "user");
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF = C2247371Cqy.LJFF();
        User user2 = null;
        if ((absIMGreetFeedDataProviderLJFF instanceof C2247351Cqw) && (c2247351Cqw3 = (C2247351Cqw) absIMGreetFeedDataProviderLJFF) != null && (secUid2 = user.getSecUid()) != null && (iMGreetUserProfileCardInfoProvider2 = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) c2247351Cqw3.LIZJ).get(secUid2)) != null) {
            c2247261Cqn = iMGreetUserProfileCardInfoProvider2.LIZLLL;
        } else {
            c2247261Cqn = null;
        }
        this.G = c2247261Cqn;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd CardView bind Provider:");
        AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF2 = C2247371Cqy.LJFF();
        if ((absIMGreetFeedDataProviderLJFF2 instanceof C2247351Cqw) && absIMGreetFeedDataProviderLJFF2 != null) {
            numValueOf = Integer.valueOf(absIMGreetFeedDataProviderLJFF2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("user:");
        sb.append(user.getUid());
        sb.append(" mCardInfo:");
        sb.append(this.G);
        sb.append(" mCardInfo?.awemeList?.size:");
        C2247261Cqn c2247261Cqn2 = this.G;
        if (c2247261Cqn2 != null && (list = c2247261Cqn2.LIZIZ) != null) {
            numValueOf2 = Integer.valueOf(list.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(' ');
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (this.G == null) {
            AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF3 = C2247371Cqy.LJFF();
            if ((absIMGreetFeedDataProviderLJFF3 instanceof C2247351Cqw) && (c2247351Cqw2 = (C2247351Cqw) absIMGreetFeedDataProviderLJFF3) != null) {
                c2247351Cqw2.LJFF(user, this);
            }
            C1682500tm9.LIZ("??lyd CardView bind addDataListener ");
        }
        C2247261Cqn c2247261Cqn3 = this.G;
        if (c2247261Cqn3 == null || (arrayList = c2247261Cqn3.LIZIZ) == null) {
            arrayList = new ArrayList<>();
        }
        if (Intrinsics.areEqual(C2247371Cqy.LJFF().LJ(user.getSecUid()), Boolean.FALSE)) {
            AbsIMGreetFeedDataProvider absIMGreetFeedDataProviderLJFF4 = C2247371Cqy.LJFF();
            if ((absIMGreetFeedDataProviderLJFF4 instanceof C2247351Cqw) && (c2247351Cqw = (C2247351Cqw) absIMGreetFeedDataProviderLJFF4) != null && (secUid = user.getSecUid()) != null && (iMGreetUserProfileCardInfoProvider = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) c2247351Cqw.LIZJ).get(secUid)) != null) {
                iMGreetUserProfileCardInfoProvider.LIZ();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("??lyd CardView bind awemelist.size: ");
        sb2.append(Integer.valueOf(arrayList.size()));
        C1682500tm9.LIZ(StringBuilderCache.release(sb2));
        this.z = user;
        C2247261Cqn c2247261Cqn4 = this.G;
        if (c2247261Cqn4 != null) {
            user2 = c2247261Cqn4.LIZ;
        }
        LJIJJLI(user2);
        DmtTextView dmtTextView = this.f4670m;
        if (dmtTextView != null) {
            C1744080vNT.LIZLLL(dmtTextView, user.getUid());
        }
        LJIIIZ(user, arrayList);
        DmtTextView dmtTextView2 = this.g;
        if (dmtTextView2 != null) {
            String uid = user.getUid();
            if (uid != null) {
                strLJIIZILJ = C1729700v0H.LJIIZILJ("familiar_feed.name", Long.parseLong(uid), null, null, null, 60);
            } else {
                strLJIIZILJ = "";
            }
            dmtTextView2.setText(strLJIIZILJ);
        }
        LJIIL(user);
        LJIIJJI();
        LJIIJ(arrayList);
        LJIIIIZZ();
        if (this.G != null) {
            TimonTransmit.android_view_View_post(this, new RunnableC2247221Cqj(this, user));
            LJIILIIL(user);
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.C;
        if (activeStatusViewHolderHolder != null) {
            activeStatusViewHolderHolder.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.1Cql
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) {
                    this.LIZ.LJIIL(user);
                    if (pair.getFirst().booleanValue()) {
                        this.LIZ.d.setNeedClip(true);
                    } else {
                        this.LIZ.d.setNeedClip(false);
                    }
                }
            });
        }
        Function0<Boolean> function0 = this.q;
        if (function0 != null && this.v != (zBooleanValue = function0.invoke().booleanValue())) {
            this.v = zBooleanValue;
            LJIIIIZZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.ss.android.ugc.aweme.profile.model.User r7) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247211Cqi.LJIIL(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void LJIIIZ(User user, List<? extends Aweme> list) {
        ImFrescoHelper.LIZ(this.d, user.avatar168x168, "FeedFamiliarUserProfileCardView");
        HollowAvatarView hollowAvatarView = this.d;
        hollowAvatarView.getLayoutParams().width = LJIILJJIL(list);
        hollowAvatarView.getLayoutParams().height = LJIILJJIL(list);
        hollowAvatarView.requestLayout();
        ImageView imageView = this.e;
        imageView.getLayoutParams().width = LJIIZILJ(list);
        imageView.getLayoutParams().height = LJIIZILJ(list);
        C1214150hak.LJIIIIZZ(imageView, LJIILLIIL(list));
        ViewExtKt.setMarginStart(imageView, LJIILLIIL(list));
        imageView.requestLayout();
        this.d.setClipSize(LJIIZILJ(list) + UIUtils.dip2Px(getContext(), 8.0f));
        this.d.setClipMargin(LJIILLIIL(list) + (LJIIZILJ(list) / 2));
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        List<? extends Aweme> mutableList;
        String uid;
        String secUid;
        String aid;
        String uid2;
        Object obj;
        String uid3;
        Function0<Unit> function0 = this.x;
        if (function0 != null) {
            function0.invoke();
        }
        C057X c057x = this.f4671t;
        if (c057x != null) {
            c057x.LIZ();
        }
        if (NoDoubleClickUtils.LIZ(this, 500L)) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击视频列表");
        List<? extends Aweme> list = this.A;
        String secUid2 = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        User user = this.z;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = this.z;
        if (user2 != null) {
            secUid = user2.getSecUid();
        } else {
            secUid = null;
        }
        C562600LvD.LIZ = c19512111Fk.getAwemeModel(mutableList, uid, secUid, true, "im_greet_card");
        Bundle bundle = new Bundle();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("enter_method", "click_friend_homepage_card");
        bundle.putString("video_from", "from_rec_large_card");
        int enterpriseType = 0;
        bundle.putInt("video_type", 0);
        User user3 = this.z;
        if (user3 != null) {
            uid2 = user3.getUid();
        } else {
            uid2 = null;
        }
        bundle.putString("userid", uid2);
        User user4 = this.z;
        if (user4 != null) {
            secUid2 = user4.getSecUid();
        }
        bundle.putString("sec_userid", secUid2);
        if (aweme != null) {
            enterpriseType = aweme.getEnterpriseType();
        }
        bundle.putInt("profile_enterprise_type", enterpriseType);
        bundle.putString("refer", "others_homepage");
        bundle.putInt("from_post_list", 1);
        bundle.putString("card_type", "friend_homepage_card");
        HashMap map = new HashMap();
        boolean mIsNextCard = getMIsNextCard();
        String str2 = ProfileManager.VERSION;
        if (!mIsNextCard) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_next_card", obj);
        bundle.putSerializable("feed_param_log_extra", map);
        if (view == null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://aweme/detail/", "feed_familiar_userprofile");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
        } else {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://aweme/detail/", "feed_familiar_userprofile");
            c16etLIZ2.LJFF = "smart_router";
            c16etLIZ2.LIZLLL(bundle);
            c16etLIZ2.LJII = c1eaqLIZ.toBundle();
            c16etLIZ2.LIZIZ();
        }
        User user5 = this.z;
        if (user5 != null && (uid3 = user5.getUid()) != null) {
            String str3 = this.H;
            if (!getMIsOnLine()) {
                str2 = "0";
            }
            C2247371Cqy.LJIJI(str3, uid3, "enter_video", str2);
        }
    }

    @Override // X.InterfaceC2247331Cqu
    public final void LJI(FragmentActivity fragmentActivity, String str, LifecycleOwner owner, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function12, Function1<? super Integer, Unit> function13, Function0<Boolean> guideSwapShowingChecker, C057X c057x) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(guideSwapShowingChecker, "guideSwapShowingChecker");
        this.F = fragmentActivity;
        if (str == null) {
            str = "";
        }
        this.H = str;
        this.w = owner;
        this.x = function0;
        this.y = function1;
        this.q = guideSwapShowingChecker;
        this.r = function12;
        this.s = function13;
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.C = C396430FZm.LIZ().LJ(this.e, UserActiveFetchScene.FEED_FAMILIAR_PULL, getContext());
        this.f4671t = c057x;
        CardView cardView = this.a;
        cardView.setCardElevation(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView, new ACListenerS40S0100000_2(this, 2723));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(cardView, new View.OnLongClickListener() { // from class: X.051R
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051R.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051R c051r, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051r.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedFamiliarUserProfileCardView$initCardView$1$2", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedFamiliarUserProfileCardView$initCardView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<? super String, Unit> function14 = c051r.a.y;
                if (function14 != null) {
                    function14.invoke("click_follow_card");
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        cardView.setCardBackgroundColor(LJIILL(R.color.__res_0x7f060080));
        this.g.setTextColor(LJIILL(R.color.__res_0x7f060095));
        this.j.setTextColor(LJIILL(R.color.__res_0x7f060095));
        final LargeCardRecyclerView largeCardRecyclerView = this.o;
        largeCardRecyclerView.setAdapter(getMAdapter());
        largeCardRecyclerView.setAwemeListener(new FeedFamiliarUserProfileCardView$initRecyclerView$1$1(this));
        largeCardRecyclerView.setCardLongPressListener(this.y);
        largeCardRecyclerView.setCardClickListener(new FeedFamiliarUserProfileCardView$initRecyclerView$1$2(this));
        largeCardRecyclerView.setLayoutManager(new WrapGridLayoutManager(largeCardRecyclerView.getContext(), 3, 0));
        largeCardRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0E5E
            public final Path a = new Path();
            public final RectF b = new RectF();
            public final Rect c = new Rect();
            public final float d;

            {
                this.d = UIUtils.dip2Px(this.e.getContext(), 8.0f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                    return;
                }
                parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
                RectF rectF = this.b;
                Rect rect = this.c;
                rectF.left = rect.left;
                rectF.right = Float.MAX_VALUE;
                rectF.top = rect.top;
                rectF.bottom = Float.MAX_VALUE;
                Path path = this.a;
                float f = this.d;
                path.addRoundRect(rectF, f, f, Path.Direction.CW);
                c.clipPath(this.a);
                this.a.reset();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, parent.getChildCount() - 1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 == null) {
                    return;
                }
                parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, this.c);
                RectF rectF2 = this.b;
                LargeCardRecyclerView largeCardRecyclerView2 = this.e;
                rectF2.left = 0.0f;
                rectF2.right = this.c.right - UIUtils.dip2Px(largeCardRecyclerView2.getContext(), 2.0f);
                rectF2.top = 0.0f;
                rectF2.bottom = this.c.bottom - UIUtils.dip2Px(largeCardRecyclerView2.getContext(), 2.0f);
                Path path2 = this.a;
                RectF rectF3 = this.b;
                float f2 = this.d;
                path2.addRoundRect(rectF3, f2, f2, Path.Direction.CW);
                c.clipPath(this.a);
                this.a.reset();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, (int) UIUtils.dip2Px(this.e.getContext(), 2.0f), 0);
            }
        });
        largeCardRecyclerView.setNestedScrollingEnabled(false);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mov);
        if (imageView != null && !NoDoubleClickUtils.isDoubleClick(imageView)) {
            C1707880uR5.LJFF(imageView);
            InterfaceC19378810kx relationUtils = RelationService.INSTANCE.getRelationUtils();
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableLIZIZ = relationUtils.LIZIZ(R.drawable.__res_0x7f082ecd, R.color.__res_0x7f060095, context);
            if (drawableLIZIZ != null) {
                imageView.setImageDrawable(drawableLIZIZ);
            }
            imageView.setBackground(ContextCompat.getDrawable(imageView.getContext(), R.drawable.im_friends_bg_circle_bginput));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2722));
            C05AE.LIZ(imageView, "关闭");
        }
        this.f4670m.setText(FamiliarUserProfileCardTextSetting.LIZIZ());
        DmtTextView dmtTextView = this.f4670m;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, this.p);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4670m, new ACListenerS40S0100000_2(this, 2724));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS40S0100000_2(this, 2725));
        if (fragmentActivity != null && Intrinsics.areEqual(this.H, "homepage_familiar")) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).rl1(fragmentActivity, new AObjectS157S0100000_19(this, 74));
        }
    }
}
