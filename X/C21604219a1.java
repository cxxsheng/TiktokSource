package X;

import X.C13E4;
import X.C21602919Zo;
import X.C21604219a1;
import Y.ACListenerS81S0100000_44;
import Y.AConsumerS131S0100000_44;
import Y.AObjectS140S0000000_50;
import Y.AObjectS181S0100000_44;
import Y.AObjectS333S0100000_44;
import Y.AObjectS484S0100000_1;
import Y.AObjectS502S0100000_22;
import Y.AObjectS507S0100000_28;
import Y.AObjectS522S0100000_44;
import Y.AObjectS56S0110000_44;
import Y.AObserverS249S0100000_19;
import Y.ARunnableS11S0210000_44;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS358S0100000_22;
import Y.ARunnableS380S0100000_44;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.experiment.AvatarConcurrentFixAB;
import com.ss.android.ugc.aweme.experiment.AvatarLinkEnableClickExp;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.LiveScrollableAreaExp;
import com.ss.android.ugc.aweme.experiment.RefreshGPUOptV2;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.experiment.FeedAnimationObserveOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FirstVideoUseJpegOpt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.extend.avatar.AvatarExtendEventPriorityHelper;
import com.ss.android.ugc.aweme.feed.model.AvatarPendant;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideType;
import com.ss.android.ugc.aweme.feed.pin_tab.PinTopTabSnackBar;
import com.ss.android.ugc.aweme.feed.pin_tab.ab.FeedFollowPinTabExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.FeedAvatarAreaEnlargeOpt;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.popwindow.FeedShareController;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenter_ViewBinding;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.avatar.JxFeedAvatarShowLiveOpt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.AdCouponView;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.19a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21604219a1 extends IExtendBusinessFeedAsyncPresenter<InterfaceC929010aAq, InterfaceC21603719Zw> {
    public ImageView A;
    public ImageView B;
    public RelativeLayout C;
    public AnimationImageView D;
    public int E;
    public FeedShareIconView F;
    public TreasureBoxView G;
    public SmartImageView H;
    public C1977107i2 H0;
    public AdCouponView I;

    /* renamed from: J, reason: collision with root package name */
    public C0YU2 f4523J;
    public C21615119bm K;
    public boolean L;
    public boolean M;
    public Context N;

    /* renamed from: O, reason: collision with root package name */
    public Fragment f4524O;
    public AConsumerS131S0100000_44 P;
    public IAvatarDecorationViewService Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public FeedItemFragmentVM U;
    public C21605419aD V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4525X;

    /* renamed from: Y, reason: collision with root package name */
    public FeedShareController f4526Y;
    public SmartAvatarBorderView x;
    public AvatarImageWithLive y;
    public LiveCircleView z;
    public volatile boolean Z = true;
    public final C144W L0 = new C144W();
    public final FeedAnimDelayHelper P0 = new FeedAnimDelayHelper();
    public final IAVCameraService V0 = IExternalService.Companion.getOrDefault().abilityService().cameraService();
    public int b1 = 0;
    public final boolean g1 = LiveScrollableAreaExp.LIZ().LJFF();
    public final C21604419a3 p1 = new C21604419a3(this);
    public final AObjectS181S0100000_44 u1 = new AObjectS181S0100000_44(this, 191);
    public final AObjectS181S0100000_44 v1 = new AObjectS181S0100000_44(this, 192);

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC929010aAq> LJJJJ() {
        return InterfaceC929010aAq.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC21603719Zw> LJJJJI() {
        return InterfaceC21603719Zw.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new InterfaceC929010aAq() { // from class: X.19a5
            @Override // X.InterfaceC929010aAq
            public final FeedShareIconView J() {
                return this.a.F;
            }

            @Override // X.InterfaceC929010aAq
            public final TreasureBoxView LLJJL() {
                return this.a.G;
            }

            @Override // X.InterfaceC929010aAq
            public final void LLJZ() {
                this.a.LLJZ();
            }

            @Override // X.InterfaceC929010aAq
            public final void LLLIZZ() {
                this.a.LLLIZZ();
            }

            @Override // X.InterfaceC929010aAq
            public final void LJJIIJ() {
                C21604219a1 c21604219a1 = this.a;
                c21604219a1.y.LIZJ();
                TreasureBoxView.LJFF(c21604219a1.G, false);
                AdCouponView.LJFF(c21604219a1.I, false);
                c21604219a1.P0.LJ("AvatarAnimation", "AvatarAnimation2");
                c21604219a1.f4523J.LJII();
            }

            @Override // X.InterfaceC929010aAq
            public final boolean v(User user) {
                if (user == null) {
                    return false;
                }
                return this.a.LJJLIIIJLJLI(user);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
    }

    public static int LJJJLL() {
        return ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(7))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final List<InterfaceC21603719Zw> LJJJJIZL() {
        List<InterfaceC21603719Zw> listLJJJJIZL = super.LJJJJIZL();
        Lazy lazy = AvatarConcurrentFixAB.LIZ;
        if (((Number) AvatarConcurrentFixAB.LIZ.getValue()).intValue() == 1) {
            return new CopyOnWriteArrayList(listLJJJJIZL);
        }
        return listLJJJJIZL;
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        if (FeedAnimationObserveOptimizeExperiment.LIZ()) {
            this.b.LJJ(new AObjectS522S0100000_44(this, 11));
        }
        this.P0.LJ("AvatarAnimation", "AvatarAnimation2");
        LJJLIIJ();
        AdCouponView adCouponView = this.I;
        if (adCouponView != null) {
            adCouponView.LJII();
        }
        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW);
    }

    public final boolean LJJJJLL() {
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(this.h);
        Aweme aweme = this.h;
        if ((aweme != null && aweme.isAd()) || !zLJJJLIIL) {
            return false;
        }
        DmtToast.makeNegativeToast(this.a.context(), R.string.__res_0x7f110287).show();
        return true;
    }

    public final void LJJLIIIJJIZ() {
        AnimationImageView animationImageView = this.D;
        if (animationImageView != null) {
            animationImageView.clearAnimation();
        }
        this.b.LJIIJ(R.id.jbj).LJJIJLIJ(0);
        AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 11));
        this.D.playAnimation();
    }

    public final void LJJJJZ() {
        AnimationImageView animationImageView = this.D;
        if (animationImageView != null) {
            animationImageView.clearAnimation();
        }
        int i = 4;
        this.b.LJIIJ(R.id.jbj).LJJIJLIJ(4);
        this.b.LJIIJ(R.id.jbj).LJIILL(ContextCompat.getDrawable(this.N, LJJJLL()));
        AsyncQuery asyncQueryLJIIJ = this.b.LJIIJ(R.id.jbj);
        if (!CommonAdDataBaseUtils.LJLJI(this.h) && !this.h.isDelete()) {
            i = 0;
        }
        asyncQueryLJIIJ.LJJIJLIJ(i);
        this.b.LJJ(new AObjectS522S0100000_44(this, 26));
    }

    public final void LJJL() {
        String tabName;
        boolean z;
        SmartAvatarBorderView smartAvatarBorderView;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.h);
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && videoItemParams.LJJ() != null && this.g.LJJ().getTabName() != null) {
            tabName = this.g.LJJ().getTabName();
        } else {
            tabName = "";
        }
        String str = this.i;
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        } else {
            z = false;
        }
        if (JxVideoHolderDiffStructExp.LIZ(Boolean.valueOf(z), str, tabName, null)) {
            Lazy lazy = JxFeedAvatarShowLiveOpt.LIZ;
            if (!ABManager.getInstance().getBooleanValue(true, "jx_feed_avatar_show_live_opt", 31744, false) || (smartAvatarBorderView = this.x) == null) {
                return;
            }
            smartAvatarBorderView.setBorderWidthPx(0);
            smartAvatarBorderView.setBorderColor(R.color.transparent);
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        Aweme aweme = this.h;
        if (aweme != null && aweme.getAwemeType() == 101 && aweme.getStreamUrlModel() != null) {
            return;
        }
        if (C1653940t25.LIZLLL() && this.Z) {
            this.Z = false;
            this.b.LJJ(new AObjectS507S0100000_28(this, 9));
        }
        this.b.LJJ(new AObjectS502S0100000_22(this, 2));
        if (this.M) {
            return;
        }
        this.M = true;
        if (this.f4523J != null) {
            this.b.LJJ(new AObjectS522S0100000_44(this, 8));
        }
    }

    public final void LJJLIIJ() {
        TreasureBoxView treasureBoxView = this.G;
        if (treasureBoxView != null) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(treasureBoxView, 51), false));
        }
        AdCouponView adCouponView = this.I;
        if (adCouponView != null) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS358S0100000_22(adCouponView, 7), false));
        }
        if (!this.M) {
            return;
        }
        this.M = false;
        this.L = false;
        C0YU2 c0yu2 = this.f4523J;
        if (c0yu2 != null && c0yu2.LJIIIZ != null) {
            C1653010t0a c1653010t0a = C1653010t0a.LIZ;
            Objects.requireNonNull(c0yu2);
            c1653010t0a.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(c0yu2, 54), false));
        }
    }

    public final void LJJJJL() {
        int i;
        if (this.h == null) {
            return;
        }
        VideoItemParams videoItemParams = this.g;
        this.f4524O = videoItemParams.fragment;
        this.K = videoItemParams.LJ();
        this.b.LJJ(new AObjectS522S0100000_44(this, 10));
        AsyncQuery asyncQueryLJIIJ = this.b.LJIIJ(R.id.jbw);
        int i2 = 4;
        if (C10W6.LJIIIZ()) {
            i = 4;
        } else {
            i = 0;
        }
        asyncQueryLJIIJ.LJJIJLIJ(i);
        AsyncQuery asyncQueryLJIIJ2 = this.b.LJIIJ(R.id.jbj);
        if (!CommonAdDataBaseUtils.LJLJI(this.h) && !this.h.isDelete()) {
            i2 = 0;
        }
        asyncQueryLJIIJ2.LJJIJLIJ(i2);
        if (!CommonAdDataBaseUtils.LJLJI(this.h)) {
            this.b.LJIIJ(R.id.miz).LJJIJLIJ(8);
            this.b.LJIIJ(R.id.mi0).LJJIJLIJ(8);
        } else {
            if (1 == AwemeRawAdExtensions.LIZIZ(this.h).getAdAvatarLinkTagStyle()) {
                this.b.LJIIJ(R.id.miz).LJJIJLIJ(0);
                this.b.LJIIJ(R.id.mi0).LJJIJLIJ(8);
            } else if (2 == AwemeRawAdExtensions.LIZIZ(this.h).getAdAvatarLinkTagStyle()) {
                this.b.LJIIJ(R.id.miz).LJJIJLIJ(8);
                this.b.LJIIJ(R.id.mi0).LJJIJLIJ(0);
            } else {
                if (AdDataBaseUtilsImpl.LIZ().LJI(this.i) && CommonAdDataBaseUtils.LJLJI(this.h)) {
                    this.b.LJIIJ(R.id.miz).LJJIJLIJ(0);
                    this.b.LJIIJ(R.id.mi0).LJJIJLIJ(8);
                }
            }
            if (((Boolean) AvatarLinkEnableClickExp.LIZ.getValue()).booleanValue()) {
                this.b.LJIIJ(R.id.miz).LJFF(new ACListenerS81S0100000_44(this, 23));
                this.b.LJIIJ(R.id.mi0).LJFF(new ACListenerS81S0100000_44(this, 23));
            }
        }
        if (!IMProxy.get().getExperimentService().LJLJI()) {
            if (this.f4526Y == null) {
                this.f4526Y = new FeedShareController(this.F, this.x, this.k);
            }
            this.f4526Y.LIZ(this.h, this.g.getEventType());
        } else {
            try {
                InterfaceC21604119a0 interfaceC21604119a0 = (InterfaceC21604119a0) C1328480kZ9.LIZ(this.g.feedItemFragment).getAbility(InterfaceC21604119a0.class);
                if (interfaceC21604119a0 != null) {
                    interfaceC21604119a0.LLJLIL(this.F, this.x);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee18", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.I = (AdCouponView) this.b.LJIIJ(R.id.yv).LJJIJL();
        LLJZ();
        GoldInteractionDowngradeImpl.LIZ().markAvatar(this.b.LJIIJ(R.id.user_avatar).LJJIJL(), this.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x025f, code lost:
    
        if ("close_friends_moment".equals(r11.i) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0261, code lost:
    
        com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getFeedService().LJIIL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0270, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0233, code lost:
    
        if ("inner_push".equals(r11.i) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x023d, code lost:
    
        if (com.xiaomi.push.BuildConfig.BUILD_TYPE.equals(r11.i) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0241, code lost:
    
        if (r11.k == 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x024b, code lost:
    
        if ("others_homepage".equals(r11.i) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0255, code lost:
    
        if ("personal_homepage".equals(r11.i) != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJZ() {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21604219a1.LLJZ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIZZ() {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21604219a1.LLLIZZ():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public boolean LJJJJJL(QModel qModel) {
        return !C21621719cq.LJIJ(qModel);
    }

    public final boolean LJJLIIIJLJLI(User user) {
        return C865970XrM.LIZ(this.h, user);
    }

    public final void LJJJJLI(boolean z) {
        this.b.LJJ(new AObjectS56S0110000_44(this, z, 0));
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        this.N = this.a.context();
        if (this.U != null && FeedAnimationObserveOptimizeExperiment.LIZ()) {
            this.U.f10066m.observeForever(this.p1);
        }
    }

    public final User LJJJLIIL(Aweme aweme) {
        User userLJ = C21618419cJ.LJ(aweme, this.g.LJJ());
        if (userLJ == null) {
            return aweme.getAuthor();
        }
        return userLJ;
    }

    public final String LJJJZ(Aweme aweme) {
        User userLJJJLIIL;
        String nickname;
        if (aweme == null || (userLJJJLIIL = LJJJLIIL(aweme)) == null || (nickname = userLJJJLIIL.getNickname()) == null) {
            return "";
        }
        return nickname;
    }

    @Subscribe
    public void onPageChangedToCancelIconAnimation(C0UTR c0utr) {
        FeedShareIconView feedShareIconView;
        Aweme aweme = c0utr.LIZIZ;
        if (aweme != null && aweme.equals(this.h) && c0utr.LIZ == 0 && (feedShareIconView = this.F) != null) {
            feedShareIconView.LIZ();
            feedShareIconView.LIZLLL(true);
        }
    }

    @Subscribe
    public void onClickFamiliarFollowBtnEvent(C19368410jH c19368410jH) {
        Aweme aweme;
        if (c19368410jH != null && c19368410jH.LIZ != null && (aweme = this.h) != null && LJJJLIIL(aweme) != null && TextUtils.equals(c19368410jH.LIZ, LJJJLIIL(this.h).getUid())) {
            Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.19aE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C21604219a1 c21604219a1 = this.a;
                    c21604219a1.L = false;
                    AnimationImageView animationImageView = c21604219a1.D;
                    if (animationImageView != null) {
                        animationImageView.removeAnimatorListener(this);
                    }
                }
            };
            AnimationImageView animationImageView = this.D;
            if (animationImageView != null) {
                animationImageView.addAnimatorListener(animatorListener);
            }
            LJJLIIIJJIZ();
            this.L = true;
        }
    }

    public final void LJJLIIIJJI(boolean z) {
        C1278390jGM.LIZJ("FeedAvatarView", "isAccessibilityEnable");
        if (z && C2264731Dds.LIZJ()) {
            try {
                this.C.setImportantForAccessibility(1);
                String string = this.N.getString(R.string.__res_0x7f11329a);
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                accessibilityEventObtain.setPackageName(this.C.getContext().getPackageName());
                accessibilityEventObtain.setClassName(this.C.getClass().getName());
                accessibilityEventObtain.setSource(this.C);
                accessibilityEventObtain.getText().add(string);
                this.C.getParent().requestSendAccessibilityEvent(this.C, accessibilityEventObtain);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee18", "refolsuacce", "java/lang/Exception", ProfileManager.VERSION);
                C1278390jGM.LIZIZ("FeedAvatarView", e.getMessage(), e);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVisitorEvent(C1328290kYq c1328290kYq) {
        Aweme aweme = this.h;
        if (aweme == null) {
            return;
        }
        int i = c1328290kYq.LIZ;
        if (i == 3) {
            if (TextUtils.equals(aweme.getAuthorUid(), ((User) c1328290kYq.LIZIZ).getUid())) {
                LJJLJ(1, true);
                return;
            }
            return;
        }
        if (i == 4) {
            if (!TextUtils.equals(aweme.getAuthorUid(), ((User) c1328290kYq.LIZIZ).getUid())) {
                return;
            }
            LJJLJ(0, false);
            return;
        }
        if (i != 5 || !((C1328320kYt) c1328290kYq.LIZIZ).LIZIZ.contains(aweme.getAuthorUid())) {
            return;
        }
        LJJLJ(0, false);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        new FeedAvatarPresenter_ViewBinding(this, this.c);
        this.U = (FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (FeedAnimationObserveOptimizeExperiment.LIZ()) {
            this.U.f10066m.observeForever(this.p1);
        } else {
            this.U.f10066m.observe(fragment, this.p1);
        }
        C792950Uws.LIZIZ(this.U.b, fragment, this.f, new C21604519a4(this));
        this.U.s.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19Zn
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    C21604219a1 c21604219a1 = this.a;
                    if (c21604219a1.R) {
                        String strLIZ = C13E4.LIZ(c21604219a1.k);
                        C21604219a1 c21604219a12 = this.a;
                        boolean zLIZIZ = c21604219a12.F.LIZIZ(c21604219a12.h.authorUserId);
                        C21602919Zo.LIZ(this.a.F);
                        C21602919Zo.LIZJ("head_icon", "show", strLIZ, "icon", zLIZIZ);
                    }
                }
            }
        });
        this.U.v.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19aB
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.P0.LJ("AvatarAnimation", "AvatarAnimation2");
                    this.a.LJJLIIJ();
                }
            }
        });
        this.U.w.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19a6
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    C21615119bm c21615119bm = this.a.K;
                    if (c21615119bm != null && c21615119bm.isRealAuthor()) {
                        C21604219a1 c21604219a1 = this.a;
                        User userLJJJLIIL = c21604219a1.LJJJLIIL(c21604219a1.h);
                        if (userLJJJLIIL != null) {
                            this.a.LJJLJ(userLJJJLIIL.getFollowStatus(), true);
                            return;
                        }
                        return;
                    }
                    this.a.b.LJIIJ(R.id.jbj).LJJIJLIJ(8);
                }
            }
        });
        this.U.x.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19aF
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                C21604219a1 c21604219a1 = this.a;
                c21604219a1.b.LJJ(new AObjectS522S0100000_44(c21604219a1, 27));
            }
        });
        this.U.y.observe(fragment, new AbstractC1321470kNq<Aweme>() { // from class: X.19aH
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Aweme aweme) {
                this.a.LJJJJL();
            }
        });
        this.U.Z.observe(fragment, new AbstractC1321470kNq<Aweme>() { // from class: X.19a7
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Aweme aweme) {
                Aweme aweme2 = aweme;
                if (aweme2 != null && this.a.h != null && TextUtils.equals(aweme2.getAid(), this.a.h.getAid())) {
                    User userLJJJLIIL = this.a.LJJJLIIL(aweme2);
                    C21604219a1 c21604219a1 = this.a;
                    User userLJJJLIIL2 = c21604219a1.LJJJLIIL(c21604219a1.h);
                    if (userLJJJLIIL != null && userLJJJLIIL2 != null && TextUtils.equals(userLJJJLIIL.getUid(), userLJJJLIIL2.getUid())) {
                        this.a.LLJZ();
                    }
                }
            }
        });
        this.U.J4.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19a2
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJLIIIJILLIZJL("other");
                    return;
                }
                C21604219a1 c21604219a1 = this.a;
                User userLJJJLIIL = c21604219a1.LJJJLIIL(c21604219a1.h);
                if (userLJJJLIIL == null || TextUtils.equals(userLJJJLIIL.getUid(), AccountProxyService.userService().getCurUserId())) {
                    return;
                }
                if (c21604219a1.f3253m != null) {
                    C21629419e5 c21629419e5 = new C21629419e5(38, c21604219a1.h);
                    c21629419e5.LIZJ = "feed";
                    c21629419e5.LJJIJIIJIL = true;
                    c21629419e5.LJIIL = "follow_button";
                    VideoItemParams videoItemParams = c21604219a1.g;
                    if (videoItemParams != null && videoItemParams.LJJ() != null && c21604219a1.g.LJJ().getTabName() != null) {
                        c21629419e5.LJIJI = c21604219a1.g.LJJ().getTabName();
                    }
                    c21604219a1.f3253m.bl1(c21629419e5, "feed_internal_event");
                }
                Iterator<InterfaceC21603719Zw> it = c21604219a1.LJJJJIZL().iterator();
                while (it.hasNext()) {
                    it.next().onProcessUnFollowAction(c21604219a1.a, c21604219a1.g, c21604219a1.h);
                }
            }
        });
        this.U.k.observe(fragment, this.u1);
        this.U.h.observe(fragment, this.v1);
        if (this.f != null) {
            this.U.a7.observe(fragment, new AObserverS249S0100000_19(this, 25));
        }
    }

    @Subscribe
    public void onFollowEvent(FollowStatus followStatus) throws JSONException, NumberFormatException {
        ARunnableS175S0200000_44 aRunnableS175S0200000_44 = new ARunnableS175S0200000_44(this, followStatus, 25);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            aRunnableS175S0200000_44.run();
        } else if (this.D != null) {
            this.b.LJJ(new AObjectS522S0100000_44(aRunnableS175S0200000_44, 7));
        } else {
            C1278390jGM.LIZJ("FeedAvatarView", "onFollowEvent mFollowView is null!");
        }
        if (!TextUtils.isEmpty(followStatus.getUserId()) && TextUtils.equals(LJJJLIIL(this.h).getUid(), followStatus.getUserId())) {
            if ((followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 2) && followStatus.getFollowFromAction() == 1301) {
                Lazy lazy = FeedFollowPinTabExp.LIZIZ;
                C21605719aG c21605719aG = (C21605719aG) lazy.getValue();
                if (c21605719aG != null && Intrinsics.areEqual(c21605719aG.LIZIZ(), Boolean.TRUE) && (this.N instanceof Activity) && "homepage_hot".equals(this.i) && !this.h.isAd()) {
                    final C21605719aG c21605719aG2 = (C21605719aG) lazy.getValue();
                    if (c21605719aG2 != null && c21605719aG2.LIZLLL() != null && c21605719aG2.LIZ() != null && Intrinsics.areEqual(c21605719aG2.LIZIZ(), Boolean.TRUE) && c21605719aG2.LIZJ() != null) {
                        C1EQA c1eqa = new C1EQA() { // from class: X.19aI
                            @Override // X.C1EQA
                            public final String LIZ() {
                                return c21605719aG2.LIZJ();
                            }

                            @Override // X.C1EQA
                            public final String getComponentId() {
                                return c21605719aG2.LIZ();
                            }

                            @Override // X.C1EQA
                            public final String getTabId() {
                                return c21605719aG2.LIZLLL();
                            }
                        };
                        C1EQ7.LIZ(this.k, (Activity) this.N, this.h, c1eqa, new C1EQ8() { // from class: X.19aJ
                            @Override // X.C1EQ8
                            public final void LIZ(PinTopTabSnackBar.HideReason hideReason) {
                            }

                            @Override // X.C1EQ8
                            public final void LIZJ() {
                            }

                            @Override // X.C1EQ8
                            public final void onShow() {
                            }

                            @Override // X.C1EQ8
                            public final void onShowFailed(String str) {
                                EventBusWrapper.post(TabLandGuideTriggerEventType.Follow);
                            }

                            @Override // X.C1EQ8
                            public final void LIZIZ(PinTopFailedReason pinTopFailedReason, String str) {
                                EventBusWrapper.post(TabLandGuideTriggerEventType.Follow);
                            }
                        }, this.i, null);
                        return;
                    }
                    EventBusWrapper.post(TabLandGuideTriggerEventType.Follow);
                }
            }
        }
    }

    public final void LJJLI(final SmartAvatarBorderView smartAvatarBorderView) {
        String aid;
        UrlModel avatarThumb;
        UrlModel avatarThumb2;
        User author;
        UrlModel avatarThumb3;
        List<String> urlList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAvatarView_");
        Aweme aweme = this.h;
        if (aweme == null) {
            aid = "no_aid";
        } else {
            aid = aweme.getAid();
        }
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        Aweme aweme2 = this.h;
        boolean z = false;
        String aid2 = "";
        if (aweme2 != null && LJJJLIIL(aweme2) != null && LJJJLIIL(this.h).getAvatarThumb() != null && !CollectionUtils.isEmpty(LJJJLIIL(this.h).getAvatarThumb().getUrlList())) {
            Aweme aweme3 = this.h;
            if (aweme3 != null && C793202wZ.LIZ && aweme3.getOfflineType() > 0 && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && (author = aweme3.getAuthor()) != null && (avatarThumb3 = author.getAvatarThumb()) != null && (urlList = avatarThumb3.getUrlList()) != null && !urlList.isEmpty()) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(LJJJLIIL(this.h).getAvatarThumb()));
                lightenImageRequestBuilderLoad.callerId("offline_mode_avatar_dir");
                lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilderLoad.into(smartAvatarBorderView);
                lightenImageRequestBuilderLoad.LJJJJI = "offline_mode_avatar_dir";
                lightenImageRequestBuilderLoad.display();
                return;
            }
            if (smartAvatarBorderView == this.x && C701902hq.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadAvatarViews:");
                sb2.append(LJJJLIIL(this.h).getAvatarThumb().getUrlList());
                C1278390jGM.LIZJ("FeedAvatarView", StringBuilderCache.release(sb2));
            }
            if (AccountProxyService.userService().isMe(LJJJLIIL(this.h).getUid())) {
                avatarThumb2 = AccountProxyService.userService().getCurUser().getAvatarThumb();
            } else {
                avatarThumb2 = LJJJLIIL(this.h).getAvatarThumb();
            }
            final Aweme aweme4 = this.h;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            }
            String strLJJJZ = LJJJZ(aweme4);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[");
            sb3.append(hashCode());
            sb3.append("] startLoadAvatar name ");
            sb3.append(strLJJJZ);
            sb3.append(" aid ");
            sb3.append(aid2);
            C1278390jGM.LIZJ("FeedAvatarView", StringBuilderCache.release(sb3));
            boolean zLIZ = FirstVideoUseJpegOpt.LIZ();
            int[] iArrLIZ = C10K4.LIZ(101);
            int i = this.E;
            smartAvatarBorderView.LJIIL(avatarThumb2, iArrLIZ, i, i, strRelease, true, new DummyImageDisplayListener() { // from class: X.0Vpg
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) throws JSONException {
                    String message;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = "";
                    }
                    if (smartAvatarBorderView == this.LJ.x) {
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("status", (Integer) 1);
                        eventJsonBuilderNewBuilder.addValuePair("enter_from", this.LJ.i);
                        eventJsonBuilderNewBuilder.addValuePair("event_type", "icon_head_load_result");
                        eventJsonBuilderNewBuilder.addValuePair(PushMessageHelper.ERROR_TYPE, message);
                        eventJsonBuilderNewBuilder.addValuePair("error_msg", uri.toString());
                        ApmAgent.monitorStatusAndEvent("main_feed_monitor", 1, eventJsonBuilderNewBuilder.build(), null, null);
                        this.LJ.LJJLIIIJ(aweme4, uri, false, message, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    if (smartAvatarBorderView == this.LJ.x) {
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("status", (Integer) 0);
                        eventJsonBuilderNewBuilder.addValuePair("enter_from", this.LJ.i);
                        eventJsonBuilderNewBuilder.addValuePair("event_type", "icon_head_load_result");
                        ApmAgent.monitorEvent("main_feed_monitor", eventJsonBuilderNewBuilder.build(), null, null);
                        this.LJ.LJJLIIIJ(aweme4, uri, true, null, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            }, zLIZ);
            return;
        }
        Aweme aweme5 = this.h;
        if (aweme5 != null) {
            aid2 = aweme5.getAid();
        }
        String strLJJJZ2 = LJJJZ(aweme5);
        User userLJJJLIIL = LJJJLIIL(aweme5);
        if (userLJJJLIIL == null) {
            avatarThumb = null;
        } else {
            avatarThumb = userLJJJLIIL.getAvatarThumb();
            if (avatarThumb == null || CollectionUtils.isEmpty(avatarThumb.getUrlList())) {
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[");
            sb4.append(hashCode());
            sb4.append("] bind avatar Url Empty, name ");
            sb4.append(strLJJJZ2);
            sb4.append(" aid ");
            sb4.append(aid2);
            sb4.append(" avatarThumb = ");
            sb4.append(avatarThumb);
            sb4.append(" isCollectionEmpty = ");
            sb4.append(z);
            C1278390jGM.LIZJ("FeedAvatarView", StringBuilderCache.release(sb4));
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("status", (Integer) 1);
            eventJsonBuilderNewBuilder.addValuePair("enter_from", this.i);
            eventJsonBuilderNewBuilder.addValuePair("event_type", "icon_head_url_empty");
            ApmAgent.monitorStatusAndEvent("main_feed_monitor", 1, eventJsonBuilderNewBuilder.build(), null, null);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
            lightenImageRequestBuilderLoad2.LJJIZ = true;
            lightenImageRequestBuilderLoad2.callerId(strRelease);
            lightenImageRequestBuilderLoad2.into(smartAvatarBorderView);
            lightenImageRequestBuilderLoad2.display();
        }
        z = true;
        StringBuilder sb42 = StringBuilderCache.get();
        sb42.append("[");
        sb42.append(hashCode());
        sb42.append("] bind avatar Url Empty, name ");
        sb42.append(strLJJJZ2);
        sb42.append(" aid ");
        sb42.append(aid2);
        sb42.append(" avatarThumb = ");
        sb42.append(avatarThumb);
        sb42.append(" isCollectionEmpty = ");
        sb42.append(z);
        C1278390jGM.LIZJ("FeedAvatarView", StringBuilderCache.release(sb42));
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder2.addValuePair("status", (Integer) 1);
        eventJsonBuilderNewBuilder2.addValuePair("enter_from", this.i);
        eventJsonBuilderNewBuilder2.addValuePair("event_type", "icon_head_url_empty");
        ApmAgent.monitorStatusAndEvent("main_feed_monitor", 1, eventJsonBuilderNewBuilder2.build(), null, null);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad22 = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
        lightenImageRequestBuilderLoad22.LJJIZ = true;
        lightenImageRequestBuilderLoad22.callerId(strRelease);
        lightenImageRequestBuilderLoad22.into(smartAvatarBorderView);
        lightenImageRequestBuilderLoad22.display();
    }

    public final boolean LJJLIIIJILLIZJL(String str) {
        String str2;
        int i;
        CoCreatorStruct coCreatorStruct;
        final CoCreatorStruct coCreatorStruct2;
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        C1232400i4B.LIZ.emitEvent(new C1676560tcZ(1, this.h, null));
        User userLJJJLIIL = LJJJLIIL(this.h);
        if (userLJJJLIIL == null) {
            return false;
        }
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && videoItemParams.LJJ() != null && ((StringUtils.equal(this.g.LJJ().getEventType(), "offline_mode") || OfflineModeFeedInsertManager.LIZ(this.h, this.g.LJJ().getEventType())) && !NetworkStateManager.getInstance().LIZ())) {
            DmtToast.makeNegativeToast(this.N, "当前无网络，暂不可用").show();
            OfflineReportEvent.LJIIIZ++;
            return false;
        }
        if (this.g.LJJ() != null && StringUtils.equal(this.g.LJJ().getEventType(), "offline_mode")) {
            OfflineReportEvent.LJIIIIZZ++;
        }
        if (userLJJJLIIL.getFollowStatus() != 0 || TextUtils.equals(userLJJJLIIL.getUid(), AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        C21615119bm c21615119bm = this.K;
        if (c21615119bm != null && c21615119bm.isAd() && !CommonAdDataBaseUtils.LJJJLL(this.h)) {
            FeedRawAdLogServiceImpl.LJLLI().LJJIJL(this.c.getContext(), this.h);
        }
        C12L3.LIZ(this.h, "follow");
        Aweme aweme = this.h;
        Map<String, Float> map = CommonAdUtilsKt.LIZ;
        if (aweme != null && ((CommonAdDataBaseUtils.LJJJJL(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getDisableFollowToClick() == 0) || CommonAdDataBaseUtils.LJJJLL(aweme))) {
            FeedRawAdLogServiceImpl.LJLLI().LJIJJ(this.N, this.h, "plus_sign");
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(this.N, R.string.network_unavailable).show();
            return false;
        }
        Iterator<InterfaceC21603719Zw> it = LJJJJIZL().iterator();
        while (it.hasNext()) {
            it.next().onProcessFollowAction(this.a, this.g, this.h, str);
        }
        if (C21618419cJ.LJIIIIZZ(this.g)) {
            if (this.H0 == null) {
                C1977107i2 c1977107i2 = new C1977107i2(this.h, this.g.LJJ(), this.a.context());
                this.H0 = c1977107i2;
                CoCreatorStruct cocreator = C21618419cJ.LIZLLL(this.h, LJJJLIIL(this.h));
                Intrinsics.checkNotNullParameter(cocreator, "cocreator");
                c1977107i2.LIZLLL = cocreator;
                if (!TextUtils.equals(cocreator.uid, AccountProxyService.userService().getCurUserId())) {
                    c1977107i2.LIZIZ.isDelete();
                }
            }
            final C1977107i2 c1977107i22 = this.H0;
            boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(c1977107i22.LIZIZ);
            if ((c1977107i22.LIZIZ.isAd() || !zLJJJLIIL) && !c1977107i22.LIZIZ.isDelete() && (((coCreatorStruct = c1977107i22.LIZLLL) == null || (numValueOf = Integer.valueOf(coCreatorStruct.followStatus)) == null || (numValueOf.intValue() != 1 && numValueOf.intValue() != 2)) && (coCreatorStruct2 = c1977107i22.LIZLLL) != null)) {
                if (!AccountProxyService.userService().isLogin()) {
                    String string = c1977107i22.LIZ.getString(R.string.__res_0x7f113151);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Context context = c1977107i22.LIZ;
                    String eventType = c1977107i22.LIZJ.getEventType();
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putString("login_title", string);
                    c0vss.LIZ.putString("group_id", c1977107i22.LIZIZ.getAid());
                    c0vss.LIZ.putString("log_pb", C16EO.LJIJ(c1977107i22.LIZIZ.getAid()));
                    AccountProxyService.showLogin(context, eventType, "click_follow", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.07i4
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultCancelled(Bundle bundle) {
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            c1977107i22.LIZ(coCreatorStruct2);
                        }
                    });
                } else {
                    c1977107i22.LIZ(coCreatorStruct2);
                }
            }
        } else if (this.f3253m != null) {
            C21629419e5 c21629419e5 = new C21629419e5(12, this.h);
            c21629419e5.LIZJ = "feed";
            c21629419e5.LJJIJIIJIL = true;
            VideoItemParams videoItemParams2 = this.g;
            if (videoItemParams2 != null && videoItemParams2.LJJ() != null && this.g.LJJ().getTabName() != null) {
                c21629419e5.LJIJI = this.g.LJJ().getTabName();
            }
            this.f3253m.bl1(c21629419e5, "feed_internal_event");
            C19512111Fk.LIZIZ.markJustFollowedFromVideo(this.h, this.i);
        }
        if ((this.h.getMobParams() != null && (str2 = this.h.getMobParams().get("follow_from_type_pre")) != null && TextUtils.isDigitsOnly(str2) && ((i = Integer.parseInt(str2)) == 4219 || i == 4237)) || TextUtils.equals("personal_homepage_recommend", C1994307ko.Yk1(this.N).getPreviousPage())) {
            C19512111Fk.LIZIZ.mobFollowFromRecommendCard(this.h, this.i, C1994307ko.Yk1(this.N).getPreviousPage(), C1994307ko.Yk1(this.N).getFromRecommendCardImprOrder(), C1994307ko.Yk1(this.N).getFansCountFromRecommendCard(), C1994307ko.Yk1(this.N).getReqIdFromRecommendCard(), C1994307ko.Yk1(this.N).getReasonFromRecommendCard());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(int r13) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21604219a1.LJJLIL(int):void");
    }

    public final void onClick(View view) {
        String str;
        Aweme aweme;
        AnimationImageView animationImageView;
        boolean z;
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(this.a.context());
            return;
        }
        int id = view.getId();
        Iterator it = CollectionsKt___CollectionsKt.sortedWith(LJJJJIZL(), new C547410LSe(((CallableReference) AvatarExtendEventPriorityHelper.LIZ()).getName())).iterator();
        do {
            boolean z2 = false;
            if (!it.hasNext()) {
                if (id == R.id.jbw) {
                    if (NoDoubleClickUtils.isDoubleClick(view)) {
                        return;
                    }
                    String aid = null;
                    if (view.getVisibility() != 4) {
                        this.f3253m.bl1(this.h.getAid(), "VIDEO_CANCEL_REPORT_SKIP_BEHAVIOR");
                        if (!CommonAdDataBaseUtils.LJJJLIIL(this.h) && !LJJJJLL() && (aweme = this.h) != null && !aweme.isDelete() && (animationImageView = this.D) != null) {
                            if (animationImageView.getVisibility() != 0 && TTLiveService.getLiveService() != null && FeedAvatarAreaEnlargeOpt.LIZ() != 0) {
                                LJJLIL(74);
                            }
                            User userLJJJLIIL = LJJJLIIL(this.h);
                            if (userLJJJLIIL.getFollowStatus() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                C202371140g.LIZIZ("follow", null);
                                if (LJJLIIIJILLIZJL("click")) {
                                    if (AccountProxyService.userService().isLogin()) {
                                        IHitRankService.LIZ.getClass();
                                        C194868115r.LIZ();
                                        C421970GZs.LIZ.LIZIZ(5, userLJJJLIIL);
                                        this.b1 = 1;
                                        this.b.LJJ(new AObjectS56S0110000_44(this, z, 1));
                                        C1318760kJT c1318760kJT = this.f3253m;
                                        if (c1318760kJT != null) {
                                            c1318760kJT.bl1(userLJJJLIIL, "feed_focus_from_avatar");
                                        }
                                    }
                                    AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 6));
                                    Context context = this.N;
                                    if (context != null && (context instanceof FragmentActivity) && ((userLJJJLIIL.getVerificationType() == 3 || userLJJJLIIL.getVerificationType() == 5 || userLJJJLIIL.isEffectArtist()) && this.V0.canAddCameraWidgetPop(this.N, this.i, "effect", "follow"))) {
                                        this.V0.openAddCameraWidgetPop(this.N, this.i, "effect", "follow");
                                    }
                                }
                            }
                        }
                    }
                    Aweme aweme2 = this.h;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    C1022800cc7.LIZ(32, aid);
                    return;
                }
                if (id != R.id.user_avatar && id != R.id._3z6_res_0x7f0ac27b && id != R.id._06h_res_0x7f0ab095 && id != R.id.dwm && id != R.id.yv && id != R.id.be5 && id != R.id.miz && id != R.id.mi0) {
                    if (id == R.id.v2h && !IMProxy.get().getExperimentService().LJLJI()) {
                        FeedShareController feedShareController = this.f4526Y;
                        if ((feedShareController != null && feedShareController.LIZJ()) || !(this.N instanceof FragmentActivity) || LJJIJIIJIL() == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        final Long lValueOf = Long.valueOf(System.currentTimeMillis());
                        map.put("enter_method", "homepage_friend_fast_reply");
                        int i = this.k;
                        if (i != 0) {
                            if (i != 22) {
                                if (i != 2000) {
                                    str = "";
                                } else {
                                    str = "others_homepage";
                                }
                            } else {
                                str = "homepage_familiar";
                            }
                        } else {
                            str = "homepage_hot";
                        }
                        map.put("enter_from", str);
                        map.put("share_success_right_tip", "see");
                        if (this.h == null) {
                            return;
                        }
                        IMProxy.get().getMiscService().setLastGroupId(this.h.getAid(), this.h.getAuthorUid(), "fast_reply");
                        Bundle bundle = new Bundle();
                        SimpleImShareCallback simpleImShareCallback = new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenter$14
                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareCancel(SharePackage sharePackage) {
                                C13E4.LJFF(this.this$0.k, lValueOf);
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                            public void onShareSuccess(SharePackage sharePackage, boolean z3) {
                                String strLIZ = C13E4.LIZ(this.this$0.k);
                                C21604219a1 c21604219a1 = this.this$0;
                                boolean zLIZIZ = c21604219a1.f4526Y.LIZIZ(c21604219a1.LJJIJIIJIL().authorUserId);
                                C21602919Zo.LIZ(this.this$0.F);
                                C21602919Zo.LIZJ("head_icon", "send", strLIZ, "icon", zLIZIZ);
                            }
                        };
                        C1ISK c1isk = C1ISK.LIZIZ;
                        if (c1isk.LJIILLIIL(this.h)) {
                            c1isk.LJI((FragmentActivity) this.N, LJJIJIIJIL(), simpleImShareCallback, map, bundle);
                        } else {
                            if (LJJIJIIJIL() == null || LJJIJIIJIL().getAuthor() == null) {
                                return;
                            }
                            C1848030y58 c1848030y58 = new C1848030y58(this.h, IMProxy.get().getFeedService().LJIIIIZZ(this.N, this.h), new C1752380var(IMProxy.get().getShareService().LJZL(1)));
                            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService() != null && iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService().LLIIIZ()) {
                                c1848030y58.LJIILIIL = true;
                                c1848030y58.LJIILJJIL = this.i;
                            }
                            IMUser iMUserFromUser = IMUser.fromUser(LJJIJIIJIL().getAuthor());
                            c1848030y58.LJFF = map;
                            c1848030y58.LJ = bundle;
                            IMProxy.get().getShareService().LJJLIIIJILLIZJL((FragmentActivity) this.N, c1848030y58, iMUserFromUser, simpleImShareCallback);
                        }
                        String strLIZ = C13E4.LIZ(this.k);
                        boolean zLIZIZ = this.f4526Y.LIZIZ(this.h.authorUserId);
                        C21602919Zo.LIZ(this.F);
                        C21602919Zo.LIZJ("head_icon", "click", strLIZ, "icon", zLIZIZ);
                        return;
                    }
                    return;
                }
                OlderGuideManager.LIZ.LJI(OlderGuideType.PROFILE.name());
                CapabilityScheduler.requestOptimizedScene(CustomScene.DY_TAB_USER_LOAD, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                if (id == R.id._3z6_res_0x7f0ac27b) {
                    if (CommonAdDataBaseUtils.LJJJJL(this.h)) {
                        FeedRawAdLogServiceImpl.LJLLI().LJJJJZ(this.N, this.h, "draw_ad");
                        boolean zLJLI = CommonAdDataBaseUtils.LJLI(this.h);
                        if (!CommonAdUtilsKt.LJIILLIIL(this.h) || zLJLI) {
                            FeedRawAdLogServiceImpl.LJLLI().LJJIIZI(this.N, this.h, "draw_ad");
                        }
                    }
                } else if (id == R.id.user_avatar || id == R.id.be5) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d2075", Boolean.TRUE);
                    btmItemBuilder.setTargetPagesBtm("a1128.b6207.c0.d0", "a1128.b8274.c0.d0", "a1128.b3295.c0.d0");
                    btmItemBuilder.withView(view);
                    btmSDK.createBtmId(btmItemBuilder.build());
                }
                AdCouponView adCouponView = this.I;
                if (adCouponView != null) {
                    if (id == R.id.yv) {
                        z2 = true;
                    }
                    if (adCouponView.j && adCouponView.i && adCouponView.h) {
                        if (z2) {
                            AvatarPendant avatarPendant = adCouponView.g;
                            if (avatarPendant != null) {
                                avatarPendant.setClickPosition(1);
                            }
                        } else {
                            AvatarPendant avatarPendant2 = adCouponView.g;
                            if (avatarPendant2 != null) {
                                avatarPendant2.setClickPosition(2);
                            }
                        }
                    }
                }
                if (id == R.id.yv) {
                    LJJLIL(75);
                } else {
                    LJJLIL(73);
                    if (id == R.id.user_avatar) {
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("click avatar:");
                            sb.append(LJJJLIIL(this.h).getAvatarThumb().getUrlList());
                            C1278390jGM.LIZJ("FeedAvatarView", StringBuilderCache.release(sb));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee18", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                            FeedCommonLogger.LIZ.LIZIZ("FeedAvatarView", th);
                        }
                    }
                }
                AdXPlayerService.Companion.get().setAdXPlayerEnterFrom(1);
                return;
            }
        } while (!((InterfaceC21603719Zw) it.next()).interceptAvatarClick(view, this.a, this.g, this.h));
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        EventBusWrapper.register(this);
    }

    public final void LJJLIIIIJ(User user, SmartImageView smartImageView) {
        UrlModel urlModelLJIIJ = C1AVY.b.LJIIJ(user, C11B2.LIZ);
        if (urlModelLJIIJ != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIIJ));
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.callerId("feed_avatar");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
        lightenImageRequestBuilderLoad2.LJJIZ = true;
        lightenImageRequestBuilderLoad2.callerId("feed_avatar");
        lightenImageRequestBuilderLoad2.into(smartImageView);
        lightenImageRequestBuilderLoad2.display();
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        String tabName;
        boolean z;
        View viewLJJIJL;
        final ViewGroup viewGroup;
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        this.b.LJIIJ(R.id.user_avatar).LJJIJIIJI(viewOnTouchListenerC2204408db);
        this.b.LJIIJ(R.id.dwm).LJJIJIIJI(viewOnTouchListenerC2204408db);
        this.b.LJIIJ(R.id._3z6_res_0x7f0ac27b).LJJIJIIJI(viewOnTouchListenerC2204408db);
        C144W c144w = this.L0;
        c144w.getClass();
        EventBusWrapper.register(c144w);
        IAvatarDecorationViewService iAvatarDecorationViewServiceLJIIIZ = AvatarDecorationViewService.LJIIIZ();
        this.Q = iAvatarDecorationViewServiceLJIIIZ;
        iAvatarDecorationViewServiceLJIIIZ.LJ(view, true);
        if (((Number) RefreshGPUOptV2.LIZ.getValue()).intValue() == 1 && (viewGroup = (ViewGroup) this.b.LJIIJ(R.id._3z6_res_0x7f0ac27b).LJIJJLI().LJJIJL()) != null && !viewGroup.getClipChildren()) {
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.19aK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setClipChildren(true);
                }
            });
        }
        LJJJJL();
        this.Z = true;
        if (SplashAdServices.LIZIZ().LIZIZ(view, this.h)) {
            this.W = true;
        } else if (this.W) {
            SplashAdServices.LIZIZ().LIZLLL(view);
        }
        if (LeftHandEnlargeAb.LIZIZ("avatar") && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL = this.b.LJIIJ(R.id.id__res_0x7f0a3a35).LJIJJLI().LJJIJL()) != null) {
            ARunnableS11S0210000_44 aRunnableS11S0210000_44 = new ARunnableS11S0210000_44(this, FeedRightMenuEnlargeHelper.LIZIZ(), viewLJJIJL, 2);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                aRunnableS11S0210000_44.run();
            } else {
                TimonTransmit.android_view_View_post(viewLJJIJL, aRunnableS11S0210000_44);
            }
        }
        for (InterfaceC21603719Zw interfaceC21603719Zw : LJJJJIZL()) {
            if (interfaceC21603719Zw != null) {
                interfaceC21603719Zw.afterAsyncBind(this.a, videoItemParams, this.h, view);
            }
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.h);
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && videoItemParams2.LJJ() != null && this.g.LJJ().getTabName() != null) {
            tabName = this.g.LJJ().getTabName();
        } else {
            tabName = "";
        }
        String str = this.i;
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        } else {
            z = false;
        }
        if (JxVideoHolderDiffStructExp.LIZ(Boolean.valueOf(z), str, tabName, null)) {
            Lazy lazy = JxFeedAvatarShowLiveOpt.LIZ;
            if (ABManager.getInstance().getBooleanValue(true, "jx_feed_avatar_show_live_opt", 31744, false) && !this.f4525X) {
                this.b.LJJ(new AObjectS484S0100000_1(view, 3));
                this.f4525X = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(int r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21604219a1.LJJLJ(int, boolean):void");
    }

    public final void LJJLIIIJ(Aweme aweme, Uri uri, boolean z, String str, long j) {
        String aid;
        String string = "";
        if (aweme == null) {
            aid = "";
        } else {
            aid = aweme.getAid();
        }
        String strLJJJZ = LJJJZ(aweme);
        if (uri != null) {
            string = uri.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(hashCode());
        sb.append("] name ");
        sb.append(strLJJJZ);
        sb.append(" aid ");
        sb.append(aid);
        sb.append(" loadSuccess ");
        sb.append(z);
        sb.append(" cost ");
        sb.append(j);
        sb.append("ms, uri ");
        sb.append(string);
        sb.append(" message ");
        sb.append(str);
        C1278390jGM.LIZJ("FeedAvatarView", StringBuilderCache.release(sb));
    }
}
