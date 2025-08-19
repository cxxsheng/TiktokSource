package X;

import Y.AObjectS517S0100000_39;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.ab.AdFeedGestureExp;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.playable.PlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.ui.interaction.ScrollBasicChecker;
import com.ss.android.ugc.aweme.homepage.ui.interaction.ScrollFullChecker;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.19WL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19WL extends C19WN implements C11FS {
    public final AbstractC21647719h2 LIZLLL;
    public final C21626919dg LJ;
    public final C21615119bm LJFF;

    public final ScrollableViewPager LIZ() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivity = this.LIZ;
        c788130Up6.getClass();
        return ((IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, fragmentActivity)).getViewPager();
    }

    public final void LIZIZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        LIZ().setEnableDispatchTouchEventCheck(false);
        Aweme aweme = this.LJ.i;
        if (this.LJFF.isAd() && !this.LJFF.isRealAuthor()) {
            if (!C2032007qt.LIZ(aweme) || (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.pricingType == 2)) {
                if (!C1653670t1e.LIZ(aweme) || (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.pricingType == 2)) {
                    if (CommonAdDataBaseUtils.LJ(aweme)) {
                        if (aweme != null && aweme.isMultiImage()) {
                            AbstractC21647719h2 abstractC21647719h2 = this.LIZLLL;
                            final ScrollFullChecker scrollFullChecker = this.LIZJ;
                            final AObjectS517S0100000_39 aObjectS517S0100000_39 = new AObjectS517S0100000_39(aweme, 1);
                            abstractC21647719h2.Pl1(new C21538219Ar(scrollFullChecker, aObjectS517S0100000_39) { // from class: X.19Aq
                                public final ScrollFullChecker LIZIZ;
                                public final Function0<Boolean> LIZJ;

                                @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                                public final boolean LIZ(int i, boolean z) {
                                    return this.LIZIZ.LIZ(i, z);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(scrollFullChecker, "scrollFullChecker");
                                    Intrinsics.checkNotNullParameter(aObjectS517S0100000_39, "canLeftFunc");
                                    this.LIZIZ = scrollFullChecker;
                                    this.LIZJ = aObjectS517S0100000_39;
                                }

                                @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                                public final boolean LIZIZ(float f, float f2) {
                                    if (super.LIZIZ(f, f2)) {
                                        return this.LIZJ.invoke().booleanValue();
                                    }
                                    return false;
                                }
                            });
                        } else {
                            this.LIZLLL.Pl1(this.LIZJ);
                        }
                        LIZ().setEnableDispatchTouchEventCheck(true);
                        return;
                    }
                    Aweme aweme2 = this.LJ.i;
                    if (aweme2 != null && !BdpApiUtils.canLynxContainerSlideIntoMicroAppPage(AwemeRawAdExtensions.LIZIZ(aweme2)) && C1564560qhv.LJIILL(this.LJ.i)) {
                        if (aweme != null && aweme.isMultiImage()) {
                            AbstractC21647719h2 abstractC21647719h22 = this.LIZLLL;
                            final ScrollFullChecker scrollFullChecker2 = this.LIZJ;
                            final AObjectS517S0100000_39 aObjectS517S0100000_392 = new AObjectS517S0100000_39(aweme, 2);
                            abstractC21647719h22.Pl1(new C21538219Ar(scrollFullChecker2, aObjectS517S0100000_392) { // from class: X.19Aq
                                public final ScrollFullChecker LIZIZ;
                                public final Function0<Boolean> LIZJ;

                                @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                                public final boolean LIZ(int i, boolean z) {
                                    return this.LIZIZ.LIZ(i, z);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(scrollFullChecker2, "scrollFullChecker");
                                    Intrinsics.checkNotNullParameter(aObjectS517S0100000_392, "canLeftFunc");
                                    this.LIZIZ = scrollFullChecker2;
                                    this.LIZJ = aObjectS517S0100000_392;
                                }

                                @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                                public final boolean LIZIZ(float f, float f2) {
                                    if (super.LIZIZ(f, f2)) {
                                        return this.LIZJ.invoke().booleanValue();
                                    }
                                    return false;
                                }
                            });
                        } else {
                            AbstractC21647719h2 abstractC21647719h23 = this.LIZLLL;
                            final FragmentActivity fragmentActivity = this.LIZ;
                            final ScrollFullChecker scrollFullChecker3 = this.LIZJ;
                            abstractC21647719h23.Pl1(new C21538219Ar(fragmentActivity, scrollFullChecker3) { // from class: X.19Ao
                                public final ScrollFullChecker LIZIZ;
                                public final int LIZJ;
                                public final int LIZLLL;
                                public final double LJ;
                                public final double LJFF;

                                @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                                public final boolean LIZ(int i, boolean z) {
                                    return this.LIZIZ.LIZ(i, z);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
                                    Intrinsics.checkNotNullParameter(scrollFullChecker3, "scrollFullChecker");
                                    this.LIZIZ = scrollFullChecker3;
                                    this.LIZJ = ScreenUtils.getScreenWidth(fragmentActivity) / 3;
                                    this.LIZLLL = UnitUtils.dp2px(40.0d);
                                    this.LJ = ScreenUtils.getScreenWidth2(fragmentActivity) * AdFeedGestureExp.LIZ().LIZJ();
                                    this.LJFF = Math.tan(AdFeedGestureExp.LIZ().LIZIZ());
                                }

                                @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                                public final boolean LIZIZ(float f, float f2) {
                                    if (AdFeedGestureExp.LIZ().LIZLLL()) {
                                        if (Math.abs(f2 / f) < this.LJFF && Math.abs(f) > this.LJ) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    if (Math.abs(f) > this.LIZJ && Math.abs(f2) < this.LIZLLL && Math.abs(f) > Math.abs(f2)) {
                                        return true;
                                    }
                                    return false;
                                }
                            });
                        }
                        LIZ().setEnableDispatchTouchEventCheck(true);
                        return;
                    }
                    if (this.LJFF.hasLandPage()) {
                        this.LIZLLL.Pl1(this.LIZIZ);
                        return;
                    }
                    if (aweme != null && aweme.isMultiImage()) {
                        AbstractC21647719h2 abstractC21647719h24 = this.LIZLLL;
                        final ScrollFullChecker scrollFullChecker4 = this.LIZJ;
                        final AObjectS517S0100000_39 aObjectS517S0100000_393 = new AObjectS517S0100000_39(aweme, 3);
                        abstractC21647719h24.Pl1(new C21538219Ar(scrollFullChecker4, aObjectS517S0100000_393) { // from class: X.19Aq
                            public final ScrollFullChecker LIZIZ;
                            public final Function0<Boolean> LIZJ;

                            @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                            public final boolean LIZ(int i, boolean z) {
                                return this.LIZIZ.LIZ(i, z);
                            }

                            {
                                Intrinsics.checkNotNullParameter(scrollFullChecker4, "scrollFullChecker");
                                Intrinsics.checkNotNullParameter(aObjectS517S0100000_393, "canLeftFunc");
                                this.LIZIZ = scrollFullChecker4;
                                this.LIZJ = aObjectS517S0100000_393;
                            }

                            @Override // X.C21538219Ar, X.InterfaceC21538819Ax
                            public final boolean LIZIZ(float f, float f2) {
                                if (super.LIZIZ(f, f2)) {
                                    return this.LIZJ.invoke().booleanValue();
                                }
                                return false;
                            }
                        });
                        return;
                    }
                    this.LIZLLL.Pl1(this.LIZJ);
                    return;
                }
                this.LIZLLL.Pl1(this.LIZJ);
                return;
            }
            this.LIZLLL.Pl1(this.LIZJ);
            return;
        }
        if (this.LJFF.isRealAuthor()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivity2 = this.LIZ;
            c788130Up6.getClass();
            ((C19WO) C788130Up6.LJFF(C19WO.class, fragmentActivity2)).Rl();
            return;
        }
        this.LIZLLL.Pl1(this.LIZJ);
    }

    @Subscribe
    public void onDisableFeedViewPagerScrollEvent(C346101Fw c346101Fw) {
        if (c346101Fw == null) {
            return;
        }
        LIZIZ();
    }

    public C19WL(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.LJFF = new C21615119bm();
        AbstractC21647719h2.w.getClass();
        this.LIZLLL = C565630M0g.LIZ(fragmentActivity);
        this.LJ = C0M4G.LIZ(fragmentActivity);
        ScrollBasicChecker scrollBasicChecker = new ScrollBasicChecker(fragmentActivity);
        this.LIZIZ = scrollBasicChecker;
        this.LIZJ = new ScrollFullChecker(fragmentActivity, scrollBasicChecker);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public void onScrollToProfileEvent(C1672040tVH c1672040tVH) {
        if (c1672040tVH == null) {
            return;
        }
        if (c1672040tVH.LIZ != this.LIZ.hashCode()) {
            CrashlyticsWrapper.log(6, "FeedAvatarView", "isn't my event,don't rev! activity: " + this.LIZ);
            return;
        }
        Aweme aweme = this.LJ.i;
        if (aweme != null && aweme.isAd()) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "draw_ad");
            C1558850qYi c1558850qYi = c1554520qRjLJIIIIZZ.LIZ;
            c1558850qYi.LJII = this.LJFF;
            c1558850qYi.LJIILJJIL = 1;
            c1558850qYi.LJIIIZ = c1672040tVH.LIZJ;
            iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, this.LIZ).execute();
            return;
        }
        try {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivity = this.LIZ;
            c788130Up6.getClass();
            ((IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, fragmentActivity)).Es0().c(aweme, c1672040tVH.LIZJ, c1672040tVH.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.hom34", "oscr1tproe", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Subscribe
    public void onVideoPageChangeEvent(C1232430i4E c1232430i4E) {
        Object objCreateFailure;
        Aweme aweme = c1232430i4E.LIZ;
        if (aweme == null) {
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_commerce_viewpage_fix", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.ena10", "genacom7vpagfix", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool == null || bool.booleanValue()) {
                this.LIZLLL.Pl1(this.LIZIZ);
                return;
            }
            return;
        }
        ((C202392141b) ViewModelProviders.of(this.LIZ).get(C202392141b.class)).c.setValue(aweme);
        this.LIZLLL.Pl1(this.LIZIZ);
        this.LJFF.LIZJ(this.LIZ, aweme);
        if (aweme.isHotSpotRankCard()) {
            this.LJ.i = aweme;
        }
        AlienCardTemplateManager.LIZ.getClass();
        if (AlienCardTemplateManager.LIZ(aweme)) {
            this.LIZLLL.Pl1(this.LIZIZ);
            return;
        }
        if (aweme.getAuthor() == null) {
            return;
        }
        if (BulletHolderManager.LJIIIZ(aweme, this.LJ.getEventType())) {
            this.LIZLLL.Pl1(this.LIZJ);
            return;
        }
        this.LJ.getEventType();
        if (C794002wh.LIZ(aweme)) {
            this.LIZLLL.Pl1(this.LIZJ);
            return;
        }
        if (PlayableVideoViewHolder.LJLJL(aweme)) {
            this.LIZLLL.Pl1(this.LIZJ);
        }
        if (InteractivePlayableVideoViewHolder.LJLJJLL(aweme)) {
            this.LIZLLL.Pl1(this.LIZJ);
        }
        String uid = aweme.getAuthor().getUid();
        this.LJ.i = aweme;
        aweme.getAid();
        LIZIZ();
        if (TextUtils.equals(this.LJ.d, uid)) {
            return;
        }
        this.LJ.d = uid;
        this.LJFF.LJFF();
        if (!this.LJFF.isAd() || this.LJFF.isRealAuthor()) {
            Worker.postMain(new Runnable() { // from class: X.19WM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21626919dg c21626919dg;
                    if (!this.a.LIZ.isFinishing() && (c21626919dg = this.a.LJ) != null) {
                        Aweme aweme2 = c21626919dg.i;
                        c21626919dg.e = aweme2;
                        if (aweme2 != null) {
                            aweme2.setIsPreloadScroll(false);
                        }
                    }
                }
            }, 300);
        }
    }
}
