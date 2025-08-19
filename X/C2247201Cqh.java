package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS84S0100000_48;
import Y.AObjectS157S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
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
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedFamiliarIMGreetSingleCardView$initRecyclerView$1$1;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedFamiliarIMGreetSingleCardView$initRecyclerView$1$2;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.LargeCardRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationTagLayout;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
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

/* renamed from: X.1Cqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247201Cqh extends FrameLayout implements InterfaceC1477705jg, InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC2247331Cqu {
    public String A;
    public final Lazy B;
    public C057X C;
    public final CardView a;
    public final SmartCircleImageView b;
    public final ImageView c;
    public final DmtTextView d;
    public final RelationTagLayout e;
    public final DmtTextView f;
    public final View g;
    public final DmtTextView h;
    public final View i;
    public final SmartImageView j;
    public final LargeCardRecyclerView k;
    public Function0<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Integer, Unit> f4667m;
    public boolean n;
    public boolean o;
    public boolean p;
    public LifecycleOwner q;
    public Function0<Unit> r;
    public Function1<? super String, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public User f4668t;
    public List<? extends Aweme> u;
    public final Lazy v;
    public ActiveStatusViewHolderHolder w;
    public AnonymousClass0854 x;
    public EntryLightInteractionConf y;
    public FragmentActivity z;

    @Override // X.InterfaceC2247331Cqu
    public final void LIZJ() {
        this.n = false;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC2247331Cqu
    public final void unbind() {
    }

    public boolean getMPageResumed() {
        return this.o;
    }

    private final int getBottomTabHeight() {
        return (int) UIUtils.dip2Px(getContext(), 58.0f);
    }

    private final BaseAdapter<Aweme> getMAdapter() {
        return (BaseAdapter) this.B.getValue();
    }

    private final int getMTagWidth() {
        return ((Number) this.v.getValue()).intValue();
    }

    private final int getPassBtnHeight() {
        return (int) UIUtils.dip2Px(getContext(), 44.0f);
    }

    private final int getStatusBarHeight() {
        return StatusBarUtils.getStatusBarHeight(getContext());
    }

    private final int getBottomSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id.bottom_space);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    private final int getFeedRecUserViewMeasureHeight() {
        Activity activity;
        View viewFindViewById;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.k8j)) != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    private final boolean getMIsNextCard() {
        Boolean boolValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User user = this.f4668t;
        if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
            boolValueOf = Boolean.valueOf(recLargeCardUserExtra.isNextCard());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    private final int getMOrder() {
        Integer numValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User user = this.f4668t;
        if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
            numValueOf = Integer.valueOf(recLargeCardUserExtra.getOrder());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    private final int getTitleBarContainerHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id._2au_res_0x7f0ab82b);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    private final int getTopSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id._00y_res_0x7f0aafb6);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    private final int getBtnBottomMargin() {
        Boolean boolInvoke;
        Function0<Boolean> function0 = this.l;
        if (function0 != null) {
            boolInvoke = function0.invoke();
        } else {
            boolInvoke = null;
        }
        if (C0G0D.LIZLLL(boolInvoke)) {
            if (this.x.LIZIZ) {
                return 34;
            }
            return 73;
        }
        return 32;
    }

    public final void LJ() {
        CardView cardView = this.a;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getLargeCardTopMargin();
        ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
        AnonymousClass0854 anonymousClass0854 = this.x;
        layoutParams2.height = anonymousClass0854.LIZJ;
        if (anonymousClass0854.LIZIZ) {
            cardView.getLayoutParams().width = (int) (this.x.LIZJ * 0.75d);
        }
        cardView.requestLayout();
    }

    private final int getA() {
        int topSpaceHeight = getTopSpaceHeight();
        int bottomSpaceHeight = getBottomSpaceHeight();
        int titleBarContainerHeight = getTitleBarContainerHeight();
        int statusBarHeight = getStatusBarHeight();
        int bottomTabHeight = getBottomTabHeight();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), getBtnBottomMargin());
        int feedRecUserViewMeasureHeight = getFeedRecUserViewMeasureHeight();
        if (feedRecUserViewMeasureHeight == 0) {
            feedRecUserViewMeasureHeight = UIUtils.getScreenHeight(getContext()) - bottomSpaceHeight;
        }
        int passBtnHeight = (((feedRecUserViewMeasureHeight - iDip2Px) - getPassBtnHeight()) - this.x.LIZJ) - titleBarContainerHeight;
        if (topSpaceHeight == 0) {
            passBtnHeight -= statusBarHeight;
        }
        if (bottomSpaceHeight == 0) {
            passBtnHeight -= bottomTabHeight;
        }
        return passBtnHeight / 2;
    }

    private final int getLargeCardTopMargin() {
        int statusBarHeight;
        int a = getA();
        int titleBarContainerHeight = getTitleBarContainerHeight();
        int i = a + titleBarContainerHeight;
        int topSpaceHeight = getTopSpaceHeight();
        if (topSpaceHeight == 0) {
            statusBarHeight = getStatusBarHeight();
            i += statusBarHeight;
        } else {
            statusBarHeight = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("method=getLargeCardTopMargin(), a=");
        sb.append(a);
        sb.append(", titleBarContainerHeight=");
        sb.append(titleBarContainerHeight);
        sb.append(", topSpaceHeight=");
        sb.append(topSpaceHeight);
        sb.append(", statusBarHeight=");
        sb.append(statusBarHeight);
        sb.append(", result=");
        sb.append(i);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        return i;
    }

    public final void LJIILIIL() {
        String uid;
        String uid2;
        Integer numValueOf;
        Function0<Unit> function0 = this.r;
        if (function0 != null) {
            function0.invoke();
        }
        if (NoDoubleClickUtils.LIZ(this, 500L)) {
            return;
        }
        C057X c057x = this.C;
        if (c057x != null) {
            c057x.LIZ();
        }
        User user = this.f4668t;
        if (user != null && (uid2 = user.getUid()) != null) {
            new C1854550yFe();
            User user2 = this.f4668t;
            if (user2 != null) {
                numValueOf = Integer.valueOf(user2.getFollowStatus());
            } else {
                numValueOf = null;
            }
            C1854550yFe.LJIILLIIL(uid2, String.valueOf(numValueOf), this.A, "click_hello_card");
        }
        C1672040tVH c1672040tVH = new C1672040tVH(getContext().hashCode(), 0);
        c1672040tVH.LIZJ = "click_hello_card";
        EventBusWrapper.post(new C1404830mYI(this.A, true));
        EventBusWrapper.post(c1672040tVH);
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击卡片进入个人主页");
        User user3 = this.f4668t;
        if (user3 != null && (uid = user3.getUid()) != null) {
            C2247371Cqy.LJIJI(this.A, uid, "enter_profile", "0");
        }
    }

    public final void LJIILJJIL() {
        Drawable drawableLIZIZ;
        this.h.setText(C0FEA.LIZ(R.string.__res_0x7f111a0e));
        this.i.setBackgroundResource(R.drawable.im_friends_bg_large_card_pass_btn);
        SmartImageView smartImageView = this.j;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082aaf);
        if (drawable != null) {
            drawableLIZIZ = C0MYV.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white), drawable);
        } else {
            drawableLIZIZ = null;
        }
        smartImageView.setImageDrawable(drawableLIZIZ);
        DmtTextView dmtTextView = this.h;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dmtTextView.setTextColor(ImResUtilKt.getColor(context, R.color.ConstTextInverse));
    }

    public final void LJII() {
        String secUid;
        User user = this.f4668t;
        if (user != null && (secUid = user.getSecUid()) != null && this.y == null) {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            this.y = C2247371Cqy.LJIIIIZZ(secUid);
        }
        EntryLightInteractionConf entryLightInteractionConf = this.y;
        if (entryLightInteractionConf != null) {
            if (this.n) {
                LJIILJJIL();
                return;
            }
            CharSequence charSequenceLJIIIZ = LightInteractionService.LIZIZ.LJIIIZ(entryLightInteractionConf, this.h.getLineHeight());
            DmtTextView dmtTextView = this.h;
            boolean z = false;
            if (charSequenceLJIIIZ == null || charSequenceLJIIIZ.length() == 0) {
                charSequenceLJIIIZ = C0FEA.LIZ(R.string.__res_0x7f1112cf);
            }
            dmtTextView.setText(charSequenceLJIIIZ);
            this.i.setBackgroundResource(R.drawable.im_friends_bg_large_card_pass_btn);
            DmtTextView dmtTextView2 = this.h;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dmtTextView2.setTextColor(ImResUtilKt.getColor(context, R.color.ConstTextInverse));
            String strLJ = entryLightInteractionConf.LJ();
            if (strLJ == null || strLJ.length() == 0) {
                z = true;
            }
            if (z) {
                SmartImageView mIMGreetSendBtnIcon = this.j;
                Intrinsics.checkNotNullExpressionValue(mIMGreetSendBtnIcon, "mIMGreetSendBtnIcon");
                C1707880uR5.LIZLLL(mIMGreetSendBtnIcon);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("??ylq IM打招呼单人卡片 btnIcon = ");
            sb.append(strLJ);
            IMLog.LIZ(StringBuilderCache.release(sb));
            SmartImageView mIMGreetSendBtnIcon2 = this.j;
            Intrinsics.checkNotNullExpressionValue(mIMGreetSendBtnIcon2, "mIMGreetSendBtnIcon");
            C1707880uR5.LJFF(mIMGreetSendBtnIcon2);
            C555440Ljf c555440Ljf = new C555440Ljf(this.j);
            c555440Ljf.LIZ("cause_FeedFamiliarIMGreetSingleCardView");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = strLJ;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    public void setMPageResumed(boolean z) {
        this.o = z;
    }

    @Override // X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    public final boolean LJIIL(List<? extends Aweme> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final int LJIIIZ(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJIIL(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 120.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 180.0f);
        }
        return (int) fDip2Px;
    }

    public final int LJIIJ(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJIIL(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 88.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 134.0f);
        }
        return (int) fDip2Px;
    }

    public final int LJIIJJI(List<? extends Aweme> list) {
        float fDip2Px;
        if (LJIIL(list)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 36.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 52.0f);
        }
        return (int) fDip2Px;
    }

    @Override // X.InterfaceC2247331Cqu
    public final void onViewHolderSelected(int i) {
        String uid;
        this.n = false;
        LJII();
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        User user = this.f4668t;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C2247271Cqo.LIZ(uid);
        C2247371Cqy.LJIJ(this.A, this.f4668t, "");
    }

    @Override // X.InterfaceC2247331Cqu
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C192315105m.LIZLLL("onConfigurationChange");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.x = new AnonymousClass0854(context);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Cqp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2247201Cqh c2247201Cqh = this.a;
                View mIMGreetSendBtnContainer = c2247201Cqh.i;
                Intrinsics.checkNotNullExpressionValue(mIMGreetSendBtnContainer, "mIMGreetSendBtnContainer");
                c2247201Cqh.LIZLLL(mIMGreetSendBtnContainer);
                c2247201Cqh.LJ();
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedFamiliarIMGreetSingleCardView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedFamiliarIMGreetSingleCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fDip2Px;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (this.x.LIZ <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 640, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                fDip2Px = UIUtils.dip2Px(getContext(), 4.0f);
            } else {
                fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
            }
            marginLayoutParams.topMargin = (int) fDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247201Cqh(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d17d5, this);
        setImportantForAccessibility(2);
        this.a = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8m);
        this.b = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8v);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2);
        this.e = (RelationTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7x);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8o);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fce);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8r);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8t);
        this.j = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8s);
        this.k = (LargeCardRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bc__res_0x7f0a0d5d);
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "FeedFamiliarIMGreetSingleCardView_<init>_mHandler");
        new CompositeDisposable();
        this.o = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 223));
        this.x = new AnonymousClass0854(context);
        this.A = "";
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 222));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2247331Cqu
    public final void LIZIZ(final User user) throws NumberFormatException {
        float fDip2Px;
        List<? extends Aweme> listTake;
        boolean zBooleanValue;
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(user, "user");
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        List<Aweme> listLIZJ = C2247371Cqy.LJFF().LIZJ(user);
        this.f4668t = user;
        View mIMGreetSendBtnContainer = this.i;
        Intrinsics.checkNotNullExpressionValue(mIMGreetSendBtnContainer, "mIMGreetSendBtnContainer");
        C1744080vNT.LIZLLL(mIMGreetSendBtnContainer, user.getUid());
        ImFrescoHelper.LIZ(this.b, user.avatar168x168, "FeedFamiliarIMGreetSingleCardView");
        SmartCircleImageView smartCircleImageView = this.b;
        smartCircleImageView.getLayoutParams().width = LJIIIZ(listLIZJ);
        smartCircleImageView.getLayoutParams().height = LJIIIZ(listLIZJ);
        smartCircleImageView.requestLayout();
        ImageView imageView = this.c;
        imageView.getLayoutParams().width = LJIIJJI(listLIZJ);
        imageView.getLayoutParams().height = LJIIJJI(listLIZJ);
        Intrinsics.checkNotNull(imageView);
        if (LJIIL(listLIZJ)) {
            fDip2Px = UIUtils.dip2Px(getContext(), 4.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 6.0f);
        }
        int i = (int) fDip2Px;
        imageView.setPadding(i, i, i, i);
        C1214150hak.LJIIIIZZ(imageView, LJIIJ(listLIZJ));
        ViewExtKt.setMarginStart(imageView, LJIIJ(listLIZJ));
        imageView.requestLayout();
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            String uid = user.getUid();
            if (uid != null) {
                strLJIIZILJ = C1729700v0H.LJIIZILJ("familiar_feed.name", Long.parseLong(uid), null, null, null, 60);
            } else {
                strLJIIZILJ = "";
            }
            dmtTextView.setText(strLJIIZILJ);
        }
        LJIIIIZZ(user);
        LJII();
        if (listLIZJ != null) {
            listTake = CollectionsKt___CollectionsKt.take(listLIZJ, 3);
        } else {
            listTake = null;
        }
        this.u = listTake;
        LargeCardRecyclerView largeCardRecyclerView = this.k;
        if (LJIIL(listLIZJ)) {
            getMAdapter().setData(this.u);
            largeCardRecyclerView.setVisibility(0);
        } else {
            largeCardRecyclerView.setVisibility(8);
        }
        if (!LJIIL(listLIZJ)) {
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                C1214150hak.LJIIIIZZ(dmtTextView2, (int) UIUtils.dip2Px(getContext(), 32.0f));
            }
            DmtTextView dmtTextView3 = this.f;
            if (dmtTextView3 != null) {
                C1214150hak.LJIIIIZZ(dmtTextView3, (int) UIUtils.dip2Px(getContext(), 16.0f));
            }
        } else {
            DmtTextView dmtTextView4 = this.d;
            if (dmtTextView4 != null) {
                C1214150hak.LJIIIIZZ(dmtTextView4, (int) UIUtils.dip2Px(getContext(), 16.0f));
            }
            DmtTextView dmtTextView5 = this.f;
            if (dmtTextView5 != null) {
                C1214150hak.LJIIIIZZ(dmtTextView5, (int) UIUtils.dip2Px(getContext(), 8.0f));
            }
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.w;
        if (activeStatusViewHolderHolder != null) {
            activeStatusViewHolderHolder.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.0Udd
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) throws NumberFormatException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("??ylq 在线状态变更 - ");
                    sb.append(pair.getFirst());
                    sb.append(" 文案 - ");
                    sb.append(pair.getSecond());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    this.LIZ.LJIIIIZZ(user);
                }
            });
        }
        Function0<Boolean> function0 = this.l;
        if (function0 != null && this.p != (zBooleanValue = function0.invoke().booleanValue())) {
            this.p = zBooleanValue;
            View mIMGreetSendBtnContainer2 = this.i;
            Intrinsics.checkNotNullExpressionValue(mIMGreetSendBtnContainer2, "mIMGreetSendBtnContainer");
            LIZLLL(mIMGreetSendBtnContainer2);
            LJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.profile.model.User r23) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247201Cqh.LJIIIIZZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        List<? extends Aweme> mutableList;
        String uid;
        String secUid;
        String aid;
        String uid2;
        String str2;
        String uid3;
        Function0<Unit> function0 = this.r;
        if (function0 != null) {
            function0.invoke();
        }
        if (NoDoubleClickUtils.LIZ(this, 500L)) {
            return;
        }
        C057X c057x = this.C;
        if (c057x != null) {
            c057x.LIZ();
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        C2247371Cqy.LJJI("点击视频列表");
        List<? extends Aweme> list = this.u;
        String secUid2 = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        User user = this.f4668t;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = this.f4668t;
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
        bundle.putString("video_from", "from_rec_large_card");
        int enterpriseType = 0;
        bundle.putInt("video_type", 0);
        User user3 = this.f4668t;
        if (user3 != null) {
            uid2 = user3.getUid();
        } else {
            uid2 = null;
        }
        bundle.putString("userid", uid2);
        User user4 = this.f4668t;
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
        bundle.putString("card_type", "big_hello_card");
        HashMap map = new HashMap();
        if (getMIsNextCard()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_next_card", str2);
        bundle.putSerializable("feed_param_log_extra", map);
        if (view == null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://aweme/detail/", "feed_familiar_im_greet");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
        } else {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://aweme/detail/", "feed_familiar_im_greet");
            c16etLIZ2.LJFF = "smart_router";
            c16etLIZ2.LIZLLL(bundle);
            c16etLIZ2.LJII = c1eaqLIZ.toBundle();
            c16etLIZ2.LIZIZ();
        }
        User user5 = this.f4668t;
        if (user5 != null && (uid3 = user5.getUid()) != null) {
            C2247371Cqy.LJIJI(this.A, uid3, "enter_video", "0");
        }
    }

    @Override // X.InterfaceC2247331Cqu
    public final void LJI(FragmentActivity fragmentActivity, String str, LifecycleOwner owner, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function12, Function1<? super Integer, Unit> function13, Function0<Boolean> guideSwapShowingChecker, C057X c057x) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(guideSwapShowingChecker, "guideSwapShowingChecker");
        this.z = fragmentActivity;
        if (str == null) {
            str = "";
        }
        this.A = str;
        this.q = owner;
        this.r = function0;
        this.s = function1;
        this.l = guideSwapShowingChecker;
        this.f4667m = function12;
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.w = C396430FZm.LIZ().LJ(this.c, UserActiveFetchScene.FEED_FAMILIAR_PULL, getContext());
        this.C = c057x;
        CardView cardView = this.a;
        cardView.setCardElevation(0.0f);
        TimonTransmit.android_view_View_post(cardView, new Runnable() { // from class: X.1Cqq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView, new ACListenerS40S0100000_2(this, 2721));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(cardView, new View.OnLongClickListener() { // from class: X.051Q
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051Q.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051Q c051q, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051q.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedFamiliarIMGreetSingleCardView$initCardView$1$3", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedFamiliarIMGreetSingleCardView$initCardView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<? super String, Unit> function14 = c051q.a.s;
                if (function14 != null) {
                    function14.invoke("click_follow_card");
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        cardView.setCardBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(cardView.getContext().getResources(), R.color.__res_0x7f060080));
        this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(cardView.getContext().getResources(), R.color.__res_0x7f060095));
        this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(cardView.getContext().getResources(), R.color.__res_0x7f060095));
        final LargeCardRecyclerView largeCardRecyclerView = this.k;
        largeCardRecyclerView.setAdapter(getMAdapter());
        largeCardRecyclerView.setAwemeListener(new FeedFamiliarIMGreetSingleCardView$initRecyclerView$1$1(this));
        largeCardRecyclerView.setCardLongPressListener(this.s);
        largeCardRecyclerView.setCardClickListener(new FeedFamiliarIMGreetSingleCardView$initRecyclerView$1$2(this));
        largeCardRecyclerView.setLayoutManager(new WrapGridLayoutManager(largeCardRecyclerView.getContext(), 3, 0));
        largeCardRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0E5D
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2720));
            C05AE.LIZ(imageView, "关闭");
        }
        View view = this.i;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1CoG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2247201Cqh c2247201Cqh = this.a;
                    c2247201Cqh.LIZLLL(c2247201Cqh.i);
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS84S0100000_48(this, 11));
        if (fragmentActivity != null && Intrinsics.areEqual(this.A, "homepage_familiar")) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).rl1(fragmentActivity, new AObjectS157S0100000_19(this, 73));
        }
    }
}
