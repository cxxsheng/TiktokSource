package com.bytedance.android.livesdk.ktvimpl.ktvroom.theme;

import X.C0PWP;
import X.C0Q6W;
import X.C0Q6Y;
import X.C307960BvT;
import X.C657820PkP;
import X.C658880Pm7;
import X.C668970Q5s;
import X.InterfaceC1616790s4A;
import X.RunnableC658710Plq;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.config.BusinessDegradeStrategyConfig;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvThemeControl {
    public final View LIZ;
    public final HSImageView LIZIZ;
    public final ViewGroup LIZJ;
    public final HSImageView LIZLLL;
    public final DataCenter LJ;
    public final boolean LJFF;
    public CompositeDisposable LJI;
    public IVoiceLiveTheme LJII;
    public final C657820PkP LJIIIIZZ;
    public Integer LJIIIZ;
    public final RunnableC658710Plq LJIIJ;

    public final void LIZ() {
        if (C0Q6W.LJLJJI().LJIIIZ() && !this.LJFF) {
            ALogger.d("KtvThemeControl", "handleKtvStageVisibleAlpha");
            this.LIZIZ.setAlpha(1.0f);
            this.LIZJ.setAlpha(1.0f);
            DataCenter dataCenter = this.LJ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_multi_enter_room_remove_view_mock", Boolean.TRUE);
            }
        }
    }

    public final void LIZJ() {
        TimonTransmit.android_view_View_postDelayed(this.LIZIZ, this.LJIIJ, ((Number) C668970Q5s.q.getValue(null, C668970Q5s.LIZ[249])).longValue());
        ALogger.d("KtvThemeControl", "[smoothEnterRoom] on complete load background success");
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "background_Load", 0L, 2, null);
        }
    }

    public final void LIZIZ() {
        try {
            ViewGroup viewGroup = this.LIZJ;
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#100b5c");
            viewGroup.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            this.LJIIIZ = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            this.LIZIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#100b5c"));
            this.LIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08002a"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.the.ktv8", "lodefktba", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadDefaultKtvBackground exception: ");
            sb.append(e.getMessage());
            ALogger.e("KtvThemeControl", StringBuilderCache.release(sb));
        }
        this.LIZIZ.getHierarchy().setActualImageScaleType(C658880Pm7.LIZ);
        String ktvStageStaticBgUrl = C0Q6Y.LIZ().getKtvStageStaticBgUrl();
        if (C0Q6Y.LIZ().degrade(this.LJFF)) {
            HSImageView hSImageView = this.LIZIZ;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(ktvStageStaticBgUrl);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LIZIZ.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Plr
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    super.onFinalImageSet(str, obj, animatable);
                    this.LIZ.LIZJ();
                }
            });
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            return;
        }
        String ktvStageAnimatedBgUrl = C0Q6Y.LIZ().getKtvStageAnimatedBgUrl();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setLowResImageRequest(ImageRequest.fromUri(ktvStageStaticBgUrl));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setImageRequest(ImageRequest.fromUri(ktvStageAnimatedBgUrl));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(this.LIZIZ.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Pls
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                this.LIZ.LIZJ();
            }
        });
        this.LIZIZ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
    }

    public KtvThemeControl(View ktvTopBar, HSImageView ktvBackground, ViewGroup ktvLayout, HSImageView fullScreenThemeBackground, Context context, DataCenter dataCenter) {
        boolean zAreEqual;
        C657820PkP c657820PkP;
        Intrinsics.checkNotNullParameter(ktvTopBar, "ktvTopBar");
        Intrinsics.checkNotNullParameter(ktvBackground, "ktvBackground");
        Intrinsics.checkNotNullParameter(ktvLayout, "ktvLayout");
        Intrinsics.checkNotNullParameter(fullScreenThemeBackground, "fullScreenThemeBackground");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = ktvTopBar;
        this.LIZIZ = ktvBackground;
        this.LIZJ = ktvLayout;
        this.LIZLLL = fullScreenThemeBackground;
        this.LJ = dataCenter;
        if (dataCenter != null) {
            zAreEqual = Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.LJFF = zAreEqual;
        BusinessDegradeStrategyConfig.DegradeStrategyConfig degradeStrategyConfig = new BusinessDegradeStrategyConfig.DegradeStrategyConfig();
        degradeStrategyConfig.setKey("atmosphere");
        degradeStrategyConfig.setLevel(1);
        degradeStrategyConfig.setTrigger_time(0);
        BusinessDegradeStrategy businessDegradeStrategy = new BusinessDegradeStrategy(degradeStrategyConfig);
        businessDegradeStrategy.addDegradeCb(new ALambdaS952S0100000_15(this, 39));
        this.LJI = new CompositeDisposable();
        KtvContext.L1.getClass();
        C657820PkP c657820PkP2 = C0PWP.LJI().p;
        this.LJIIIIZZ = c657820PkP2;
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy(businessDegradeStrategy);
        Drawable drawable = dataCenter != null ? (Drawable) dataCenter.get("recycle_key_of_mv_bg") : null;
        if ((drawable instanceof C657820PkP) && (c657820PkP = (C657820PkP) drawable) != null) {
            c657820PkP2.c = c657820PkP.c;
            c657820PkP2.d = c657820PkP.d;
        }
        CompositeDisposable compositeDisposable = this.LJI;
        KtvContext ktvContextLJI = C0PWP.LJI();
        compositeDisposable.add(((InterfaceC1616790s4A) ktvContextLJI.E.LIZ(ktvContextLJI, KtvContext.P1[20])).onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 588), 260)));
        this.LJIIJ = RunnableC658710Plq.a;
    }
}
