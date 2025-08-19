package com.bytedance.android.live.liveinteract.revenue.fight.view;

import X.C05HZ;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C286760B5r;
import X.C308320Bw3;
import X.C308510BwM;
import X.C945080aal;
import X.InterfaceC2285271EQg;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfoKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.view.NoPaddingTextView;
import com.bytedance.android.livesdk.model.PKSimpleAtmosphereAnimationUrl;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class TeamFightPKProgressLayout extends FrameLayout implements InterfaceC2285271EQg {
    public static final /* synthetic */ int F = 0;
    public final HSImageView A;
    public final HSImageView B;
    public Disposable C;
    public Disposable D;
    public ILinkMicTeamFightInfo E;
    public boolean a;
    public int b;
    public final int c;
    public int d;
    public int e;
    public AnimationState f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final PKSimpleAtmosphereAnimationUrl j;
    public final CompositeDisposable k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final NoPaddingTextView f5955m;
    public final NoPaddingTextView n;
    public final HSImageView o;
    public final NoPaddingTextView p;
    public final NoPaddingTextView q;
    public final HSImageView r;
    public final NoPaddingTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final NoPaddingTextView f5956t;
    public final TextView u;
    public final TextView v;
    public final ViewGroup w;
    public final ViewGroup x;
    public final TeamFightProgressBar y;
    public final CompactTailView z;

    @Override // X.InterfaceC2285271EQg
    public final void LIZIZ() {
    }

    public final boolean getMIsAnchor() {
        return this.a;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimationState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimationState[] $VALUES;
        public static final AnimationState MIDDLE;
        public static final AnimationState STRONG;
        public static final AnimationState WEAK;

        public static EnumEntries<AnimationState> getEntries() {
            return $ENTRIES;
        }

        public static AnimationState[] values() {
            return (AnimationState[]) $VALUES.clone();
        }

        static {
            AnimationState animationState = new AnimationState("MIDDLE", 0);
            MIDDLE = animationState;
            AnimationState animationState2 = new AnimationState("WEAK", 1);
            WEAK = animationState2;
            AnimationState animationState3 = new AnimationState("STRONG", 2);
            STRONG = animationState3;
            AnimationState[] animationStateArr = {animationState, animationState2, animationState3};
            $VALUES = animationStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animationStateArr);
        }

        public static AnimationState valueOf(String str) {
            return (AnimationState) Enum.valueOf(AnimationState.class, str);
        }

        public AnimationState(String str, int i) {
        }
    }

    private final int getTotalWidth() {
        if (getWidth() > 0) {
            return getWidth();
        }
        return C1621630sBy.LJJI();
    }

    public static boolean LIZLLL() {
        C286760B5r multiLinkPerfAbilityManager;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) == null) {
            return true;
        }
        return multiLinkPerfAbilityManager.LIZ("multilink_base_degrade");
    }

    public final void LIZJ() {
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        String str = this.l;
        if (str != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LIZLLL("multilink_base_degrade", str);
        }
        this.l = null;
    }

    public final void LJI() {
        this.A.setVisibility(0);
        this.B.setVisibility(8);
        this.s.setVisibility(8);
        this.f5956t.setVisibility(8);
        this.g = false;
        this.f = AnimationState.MIDDLE;
        this.f5955m.setVisibility(0);
        LayoutParamExtensionsKt.LJIIL(this.f5955m, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da3));
        this.f5955m.setText("0");
        this.p.setVisibility(0);
        LayoutParamExtensionsKt.LJIILIIL(this.p, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da3));
        this.p.setText("0");
        this.A.setVisibility(0);
        C05HZ.LIZ(this.A, this.j.getMiddleUrl(), Boolean.valueOf(LIZLLL()));
        TeamFightProgressBar teamFightProgressBar = this.y;
        teamFightProgressBar.c = 0;
        teamFightProgressBar.d = 0;
        teamFightProgressBar.a = 0.5f;
        teamFightProgressBar.p = true;
        teamFightProgressBar.k = C1621630sBy.LIZJ(30.0f);
        teamFightProgressBar.invalidate();
        this.o.setVisibility(8);
        this.r.setVisibility(8);
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.D;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        UtilityKotlinExtentionsKt.LJIJI(this.u);
        UtilityKotlinExtentionsKt.LJIJI(this.v);
        this.h = false;
        UtilityKotlinExtentionsKt.LJIJI(this.n);
        UtilityKotlinExtentionsKt.LJIJI(this.q);
        UtilityKotlinExtentionsKt.LJIJI(this.z);
        this.y.setEnlarge(false);
    }

    public final void setMIsAnchor(boolean z) {
        this.a = z;
    }

    public final void LJFF(boolean z) {
        C286760B5r multiLinkPerfAbilityManager;
        this.a = z;
        String strLIZJ = this.l;
        if (strLIZJ == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) != null) {
                strLIZJ = multiLinkPerfAbilityManager.LIZJ("multilink_base_degrade", new ALambdaS899S0100000_15(this, 271));
            } else {
                strLIZJ = null;
            }
        }
        this.l = strLIZJ;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.fig.v.TeamFightPKProgressLayout", "com_bytedance_android_live_liveinteract_revenue_fight_view_TeamFightPKProgressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2285271EQg
    public final void LIZ(float f) {
        CharSequence text;
        CharSequence text2;
        TeamFightProgressBar teamFightProgressBar = this.y;
        int i = teamFightProgressBar.k;
        int i2 = teamFightProgressBar.l;
        int i3 = teamFightProgressBar.f5957m;
        float totalWidth = (f * (getTotalWidth() - (i * 2))) + i;
        if (totalWidth > 0.0f) {
            float f2 = i2;
            if (totalWidth < f2) {
                totalWidth = f2;
            }
        }
        if (getTotalWidth() - totalWidth > 0.0f && getTotalWidth() - totalWidth < i3) {
            totalWidth = getTotalWidth() - i3;
        }
        LayoutParamExtensionsKt.LJIIL(this.B, (int) ((totalWidth - this.b) + C1621630sBy.LIZJ(8.5f)));
        if (!this.a && this.g && (((text = this.s.getText()) != null && text.length() > 0) || ((text2 = this.f5956t.getText()) != null && text2.length() > 0))) {
            this.f5955m.setVisibility(8);
            this.p.setVisibility(8);
            CharSequence text3 = this.s.getText();
            if (text3 != null && text3.length() > 0) {
                this.s.setVisibility(0);
                this.f5956t.setVisibility(8);
                return;
            } else {
                this.s.setVisibility(8);
                this.f5956t.setVisibility(0);
                return;
            }
        }
        this.f5955m.setVisibility(0);
        this.p.setVisibility(0);
        this.s.setVisibility(8);
        this.f5956t.setVisibility(8);
    }

    public static Observable LJ(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Observable<R> map = Observable.interval(1L, unit).map(new AFunctionS480S0100000_49(new ALambdaS10S0000100_1(j, 0), 2));
        final TeamFightPKProgressLayout$observableCountDown$2 teamFightPKProgressLayout$observableCountDown$2 = (TeamFightPKProgressLayout$observableCountDown$2) new Function1<Long, Boolean>() { // from class: com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightPKProgressLayout$observableCountDown$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                boolean z;
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.longValue() <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable observableUnsubscribeOn = map.takeUntil((Predicate<? super R>) new Predicate(teamFightPKProgressLayout$observableCountDown$2) { // from class: X.1EQD
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(teamFightPKProgressLayout$observableCountDown$2, "function");
                this.a = teamFightPKProgressLayout$observableCountDown$2;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(AndroidSchedulers.mainThread()).unsubscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableUnsubscribeOn, "unsubscribeOn(...)");
        return observableUnsubscribeOn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamFightPKProgressLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da1);
        this.c = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da5);
        this.f = AnimationState.MIDDLE;
        PKSimpleAtmosphereAnimationUrl pKSimpleAtmosphereAnimationUrl = (PKSimpleAtmosphereAnimationUrl) C0Q6W.p3.getValue(null, C0Q6W.LIZ[454]);
        this.j = pKSimpleAtmosphereAnimationUrl;
        this.k = new CompositeDisposable();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4192, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lo__res_0x7f0a4f36);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f5955m = noPaddingTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.on2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.on8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.o = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        NoPaddingTextView noPaddingTextView2 = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.p = noPaddingTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_8_res_0x7f0a91ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.q = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v___res_0x7f0a91af);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        HSImageView hSImageView2 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.r = hSImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._28c_res_0x7f0abd78);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        NoPaddingTextView noPaddingTextView3 = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.s = noPaddingTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._28d_res_0x7f0abd79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        NoPaddingTextView noPaddingTextView4 = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.f5956t = noPaddingTextView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1et_res_0x7f0ab281);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ev_res_0x7f0ab283);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.v = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oo__res_0x7f0a622c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.w = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_e_res_0x7f0a91de);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.x = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        TeamFightProgressBar teamFightProgressBar = (TeamFightProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        this.y = teamFightProgressBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._49o_res_0x7f0aca4b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        CompactTailView compactTailView = (CompactTailView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.z = compactTailView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_t_res_0x7f0a7220);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        HSImageView hSImageView3 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        this.A = hSImageView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.B = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.on__res_0x7f0a6205), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_g), "findViewById(...)");
        LayoutParamExtensionsKt.LJIIJJI(noPaddingTextView, C1621630sBy.LIZJ(0.5f));
        LayoutParamExtensionsKt.LJIIJJI(noPaddingTextView2, C1621630sBy.LIZJ(0.5f));
        teamFightProgressBar.setOnProgressChangeListener(this);
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f062020);
        int iLJ2 = C1621630sBy.LJ(R.color.__res_0x7f062020);
        int iLJ3 = C1621630sBy.LJ(R.color.__res_0x7f062021);
        int iLJ4 = C1621630sBy.LJ(R.color.__res_0x7f062021);
        teamFightProgressBar.g = iLJ;
        teamFightProgressBar.h = iLJ2;
        teamFightProgressBar.i = iLJ3;
        teamFightProgressBar.j = iLJ4;
        hSImageView3.setVisibility(0);
        C05HZ.LIZ(hSImageView3, pKSimpleAtmosphereAnimationUrl.getMiddleUrl(), Boolean.valueOf(LIZLLL()));
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/clarity_mono_bold.otf");
        Intrinsics.checkNotNullExpressionValue(typefaceCreateFromAsset, "createFromAsset(...)");
        noPaddingTextView.setTypeface(typefaceCreateFromAsset);
        noPaddingTextView2.setTypeface(typefaceCreateFromAsset);
        noPaddingTextView3.setTypeface(typefaceCreateFromAsset);
        noPaddingTextView3.setVisibility(8);
        noPaddingTextView4.setTypeface(typefaceCreateFromAsset);
        noPaddingTextView4.setVisibility(8);
        hSImageView.setVisibility(8);
        hSImageView2.setVisibility(8);
        LayoutParamExtensionsKt.LJIIJ(compactTailView, TeamFightProgressBar.s);
        compactTailView.setCircleRadius(24.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x055b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightPKProgressLayout.LJIIJ(com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo, boolean):void");
    }

    public final void LJIIIZ(int i, String fuzzyValue, String str) {
        Intrinsics.checkNotNullParameter(fuzzyValue, "fuzzyValue");
        LJII(this.y.getLeftValue(), i, false);
        LJIIJJI(fuzzyValue, str, false);
        this.y.setRightValue(i);
    }

    public final void LJII(int i, int i2, boolean z) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.A.setVisibility(8);
        this.B.setVisibility(0);
        if (i / (i + i2) > 0.65f) {
            AnimationState animationState = this.f;
            AnimationState animationState2 = AnimationState.STRONG;
            if (animationState != animationState2 || z) {
                if (this.h) {
                    C05HZ.LIZ(this.B, this.j.getTeamTaskOpt(), Boolean.valueOf(LIZLLL()));
                } else {
                    C05HZ.LIZ(this.B, C308320Bw3.LIZIZ(), Boolean.valueOf(LIZLLL()));
                }
                this.f = animationState2;
            }
        } else {
            AnimationState animationState3 = this.f;
            AnimationState animationState4 = AnimationState.WEAK;
            if (animationState3 != animationState4 || z) {
                if (this.h) {
                    C05HZ.LIZ(this.B, this.j.getTeamTaskOpt(), Boolean.valueOf(LIZLLL()));
                } else {
                    C05HZ.LIZ(this.B, C308320Bw3.LIZIZ(), Boolean.valueOf(LIZLLL()));
                }
                this.f = animationState4;
            }
        }
        this.d = i;
        this.e = i2;
    }

    public final void LJIIIIZZ(int i, String fuzzyValue, String str) {
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo;
        Intrinsics.checkNotNullParameter(fuzzyValue, "fuzzyValue");
        LJII(i, this.y.getRightValue(), false);
        LJIIJJI(fuzzyValue, str, true);
        if (this.y.getLeftValue() != i && this.h && !this.i && (iLinkMicTeamFightInfo = this.E) != null && !ILinkMicTeamFightInfoKt.isTeamFightInfo(iLinkMicTeamFightInfo)) {
            this.i = true;
            UtilityKotlinExtentionsKt.LJIL(this.z);
            LayoutParamExtensionsKt.LJIILL(this.z, RangesKt___RangesKt.coerceAtMost(ScreenUtils.getScreenWidth() - this.y.f5957m, (int) (ScreenUtils.getScreenWidth() * this.y.getProgress())));
            this.z.setTranslationX(this.B.getRight() - LayoutParamExtensionsKt.LJIIIIZZ(this.z));
            C05HZ.LIZ(this.z, this.j.getPkInProgressAdditionalTailUrl(), Boolean.valueOf(LIZLLL()));
            Observable<Long> observableTimer = Observable.timer(3L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.k.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 94), 43)));
        }
        this.y.setLeftValue(i);
    }

    public final void LJIIJJI(String str, String str2, boolean z) {
        int iLJIIJ;
        if (z) {
            this.f5955m.setText(str);
            this.f5955m.setVisibility(0);
            if (str2 != null && str2.length() > 0) {
                UtilityKotlinExtentionsKt.LJIL(this.n);
                this.n.setText(str2);
                if (this.h) {
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(36);
                } else {
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(28);
                }
                this.y.LIZIZ(C308510BwM.LJII(this.f5955m) + C308510BwM.LJII(this.n) + iLJIIJ);
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(this.n);
            this.y.LIZIZ(0);
            return;
        }
        this.p.setText(str);
        this.p.setVisibility(0);
        if (str2 != null && str2.length() > 0) {
            UtilityKotlinExtentionsKt.LJIL(this.q);
            this.q.setText(str2);
            this.y.LIZJ(C308510BwM.LJII(this.p) + C308510BwM.LJII(this.q) + UtilityKotlinExtentionsKt.LJIIJ(28));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this.q);
            this.y.LIZJ(0);
        }
    }
}
