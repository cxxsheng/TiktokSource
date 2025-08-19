package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.CommerceEggLayout;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899650zQO extends C199P {
    public SimpleDraweeView LJI;
    public final TransmitHandler LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZLLL() {
        this.LJIIIZ = false;
        this.LIZLLL = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
        LJ();
        SimpleDraweeView simpleDraweeView = this.LJI;
        if (simpleDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, simpleDraweeView);
            this.LJI = null;
        }
    }

    public final void LJ() {
        this.LJIIIZ = false;
        this.LIZ.setVisibility(8);
        SimpleDraweeView simpleDraweeView = this.LJI;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(8);
        }
        InterfaceC1899660zQP interfaceC1899660zQP = this.LIZLLL;
        if (interfaceC1899660zQP != null) {
            interfaceC1899660zQP.hide();
        }
    }

    @Override // X.C199P
    public final void LIZJ() {
        DraweeController controller;
        Animatable animatable;
        if (this.LJIIIZ) {
            return;
        }
        C199L c199l = this.LIZJ;
        if (c199l == null) {
            InterfaceC1899660zQP interfaceC1899660zQP = this.LIZLLL;
            if (interfaceC1899660zQP != null) {
                interfaceC1899660zQP.LLIILII();
                return;
            }
            return;
        }
        String str = c199l.LIZ;
        if (str != null && str.length() != 0) {
            boolean z = c199l.LJII;
            boolean zIsDownloaded = FrescoHelper.isDownloaded(Uri.parse(str));
            if (z && !zIsDownloaded) {
                this.LJIIIZ = false;
                InterfaceC1899660zQP interfaceC1899660zQP2 = this.LIZLLL;
                if (interfaceC1899660zQP2 != null) {
                    interfaceC1899660zQP2.LLIILII();
                }
                LIZ("preload failed", false);
                return;
            }
            Context context = this.LIZIZ;
            if (this.LJI == null) {
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
                genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                this.LJI = simpleDraweeView;
                this.LIZ.addView(simpleDraweeView);
            }
            SimpleDraweeView simpleDraweeView2 = this.LJI;
            if (simpleDraweeView2 != null) {
                InterfaceC1899660zQP interfaceC1899660zQP3 = this.LIZLLL;
                if (interfaceC1899660zQP3 != null) {
                    interfaceC1899660zQP3.LLZZLLIL(simpleDraweeView2, this.LIZ);
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zQL
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str2, Throwable th) {
                        String message;
                        InterfaceC1899660zQP interfaceC1899660zQP4 = this.LIZ.LIZLLL;
                        if (interfaceC1899660zQP4 != null) {
                            interfaceC1899660zQP4.LLIILII();
                        }
                        C1899650zQO c1899650zQO = this.LIZ;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        c1899650zQO.LIZ(message, false);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable2) {
                        try {
                            C1899650zQO c1899650zQO = this.LIZ;
                            c1899650zQO.LJIIIZ = true;
                            InterfaceC1899660zQP interfaceC1899660zQP4 = c1899650zQO.LIZLLL;
                            if (interfaceC1899660zQP4 != null) {
                                interfaceC1899660zQP4.LJJJIL();
                            }
                            this.LIZ.LIZ(null, true);
                            if (animatable2 != null && (animatable2 instanceof AnimatedDrawable2)) {
                                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
                                animatedDrawable2.setAnimationBackend(new C1892900zFV(animatedDrawable2.getAnimationBackend(), ((Number) this.LIZ.LJ.getValue()).intValue()));
                                final C1899650zQO c1899650zQO2 = this.LIZ;
                                animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.0zQM
                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationRepeat(AnimatedDrawable2 drawable) {
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationReset(AnimatedDrawable2 drawable) {
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 drawable) {
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 drawable) {
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                        c1899650zQO2.LJ();
                                    }
                                });
                                ((AnimatedDrawable2) animatable2).start();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.eg.im.con2.FrescoEggController$getControllerListener$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("frescoOpenGifSplashError: e = ");
                            sb.append(th);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            CrashlyticsWrapper.logException(th);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            this.LIZ.LIZ(th.getMessage(), false);
                        }
                    }
                });
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                InterfaceC1899660zQP interfaceC1899660zQP4 = this.LIZLLL;
                if (interfaceC1899660zQP4 != null) {
                    if (interfaceC1899660zQP4.t2()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView2, new ACListenerS16S0200000_2(interfaceC1899660zQP4, this, 390));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView2, null);
                        simpleDraweeView2.setClickable(false);
                    }
                }
            }
            InterfaceC1899660zQP interfaceC1899660zQP5 = this.LIZLLL;
            if (interfaceC1899660zQP5 != null) {
                if (interfaceC1899660zQP5.LLILII()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS16S0200000_2(interfaceC1899660zQP5, this, 391));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, null);
                    this.LIZ.setClickable(false);
                }
            }
            this.LIZ.setVisibility(0);
            SimpleDraweeView simpleDraweeView3 = this.LJI;
            if (simpleDraweeView3 != null) {
                simpleDraweeView3.setVisibility(0);
            }
            SimpleDraweeView simpleDraweeView4 = this.LJI;
            if (simpleDraweeView4 != null) {
                simpleDraweeView4.bringToFront();
                String str2 = c199l.LIZIZ;
                if (!Intrinsics.areEqual(str2, "gif") && !Intrinsics.areEqual(str2, LiveAudienceAvatarConfig.V2)) {
                    this.LJIIIZ = true;
                    QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
                    this.LJII.postDelayed(new Runnable() { // from class: X.0zQN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJ();
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                } else {
                    SimpleDraweeView simpleDraweeView5 = this.LJI;
                    if (simpleDraweeView5 != null && (controller = simpleDraweeView5.getController()) != null && (animatable = controller.getAnimatable()) != null && !animatable.isRunning()) {
                        animatable.start();
                    }
                    if (((Boolean) this.LJFF.getValue()).booleanValue()) {
                        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
                        this.LJII.postDelayed(new Runnable() { // from class: X.0zQN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJ();
                            }
                        }, 5000L);
                    }
                }
                this.LJIIIIZZ = System.currentTimeMillis();
                return;
            }
            this.LJIIIZ = false;
            InterfaceC1899660zQP interfaceC1899660zQP6 = this.LIZLLL;
            if (interfaceC1899660zQP6 == null) {
                return;
            }
            interfaceC1899660zQP6.LLIILII();
            return;
        }
        InterfaceC1899660zQP interfaceC1899660zQP7 = this.LIZLLL;
        if (interfaceC1899660zQP7 != null) {
            interfaceC1899660zQP7.LLIILII();
        }
        LIZ("materialUrl is null", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1899650zQO(CommerceEggLayout eggLayout) {
        super(eggLayout);
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FrescoEggController_<init>_mHandler");
        this.LJII = transmitHandler;
    }
}
