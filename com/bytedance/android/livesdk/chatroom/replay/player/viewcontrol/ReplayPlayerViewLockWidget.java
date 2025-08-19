package com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol;

import X.C06YB;
import X.C06YM;
import X.C1669806Yz;
import X.C1678306aw;
import X.C1678406ax;
import X.C1704406f9;
import X.C1704906fE;
import X.C1812006wV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1668106Yi;
import X.InterfaceC1669606Yx;
import X.InterfaceC1702406ep;
import Y.ACListenerS41S0100000_3;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerViewLockWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(ignoreLock = true, key = PlayerViewControl.KEY.PlayerViewLock, needDynamicControl = true, type = PlayerViewControl.Type.ALPHA)
/* loaded from: classes34.dex */
public final class ReplayPlayerViewLockWidget extends LiveRecyclableWidget implements InterfaceC1668106Yi {
    public InterfaceC1669606Yx a;
    public C06YB b;
    public AbstractDraweeController c;
    public AbstractDraweeController d;
    public boolean e;
    public boolean f;
    public HSImageView g;
    public HSImageView h;
    public int i;
    public int j;
    public final C1812006wV k = new BaseControllerListener<ImageInfo>() { // from class: X.06wV
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFailure(String str, Throwable th) {
            ALogger.e("ReplayPlayerViewLockWidget", "lock webp");
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
            if (animatable instanceof AnimatedDrawable2) {
                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                final ReplayPlayerViewLockWidget replayPlayerViewLockWidget = this.LIZ;
                animatedDrawable2.setAnimationListener(new BaseAnimationListener(animatable, replayPlayerViewLockWidget) { // from class: X.06wW
                    public final int a;
                    public final /* synthetic */ Animatable b;
                    public final /* synthetic */ ReplayPlayerViewLockWidget c;

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStop(AnimatedDrawable2 drawable2) {
                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStart(AnimatedDrawable2 drawable2) {
                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c.contentView, R.id._0_2_res_0x7f0ab19a);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            UtilityKotlinExtentionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
                        HSImageView hSImageView = this.c.h;
                        if (hSImageView != null) {
                            UtilityKotlinExtentionsKt.LJIIIIZZ(hSImageView);
                        }
                    }

                    {
                        this.b = animatable;
                        this.c = replayPlayerViewLockWidget;
                        this.a = ((AnimatedDrawable2) animatable).getFrameCount() - 1;
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i) {
                        int i2;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                        if (i >= this.a) {
                            ReplayPlayerViewLockWidget replayPlayerViewLockWidget2 = this.c;
                            HSImageView hSImageView = replayPlayerViewLockWidget2.h;
                            if (hSImageView != null) {
                                C06YB c06yb = replayPlayerViewLockWidget2.b;
                                boolean z = false;
                                if (c06yb != null && (interfaceC1162204ZtFl1 = c06yb.fl1()) != null && interfaceC1162204ZtFl1.getValue().booleanValue()) {
                                    z = true;
                                }
                                ReplayPlayerViewLockWidget replayPlayerViewLockWidget3 = this.c;
                                if (z) {
                                    i2 = replayPlayerViewLockWidget3.i;
                                } else {
                                    i2 = replayPlayerViewLockWidget3.j;
                                }
                                hSImageView.setActualImageResource(i2);
                            }
                            HSImageView hSImageView2 = this.c.h;
                            if (hSImageView2 != null) {
                                UtilityKotlinExtentionsKt.LJIIIZ(hSImageView2);
                            }
                            ((AnimatedDrawable2) this.b).stop();
                        }
                    }
                });
                animatedDrawable2.start();
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4115;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        C06YB c06yb = this.b;
        if (c06yb != null && (interfaceC1162204ZtFl1 = c06yb.fl1()) != null) {
            interfaceC1162204ZtFl1.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        super.onStart();
        if (!this.e) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
                interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(this, 357));
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1bh_res_0x7f0ab1fd);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_2_res_0x7f0ab19a);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Intrinsics.checkNotNullParameter(key, "key");
        C06YB c06yb = this.b;
        boolean z = false;
        if (c06yb != null && (interfaceC1162204ZtFl1 = c06yb.fl1()) != null && interfaceC1162204ZtFl1.getValue().booleanValue()) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        C06YM c06ymProvideVSPlayerViewControlService;
        String str = C1678406ax.LIZ;
        this.i = R.drawable.__res_0x7f0870ee;
        this.j = R.drawable.__res_0x7f0870ed;
        String str2 = C1678406ax.LIZ;
        String str3 = C1678406ax.LIZIZ;
        this.i = R.drawable.__res_0x7f0870ef;
        this.j = R.drawable.__res_0x7f0870f0;
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            C1669806Yz.LIZIZ(hSImageView, UtilityKotlinExtentionsKt.LIZJ(36));
        }
        HSImageView hSImageView2 = this.h;
        if (hSImageView2 != null) {
            C1669806Yz.LJFF(hSImageView2, UtilityKotlinExtentionsKt.LIZJ(36));
        }
        HSImageView hSImageView3 = this.h;
        if (hSImageView3 != null) {
            C1669806Yz.LIZLLL(hSImageView3, UtilityKotlinExtentionsKt.LIZJ(14));
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.k);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(str2);
        boolean zBooleanValue = false;
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(false);
        this.c = pipelineDraweeControllerBuilder.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(this.k);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2;
        pipelineDraweeControllerBuilder2.setUri(str3);
        pipelineDraweeControllerBuilder2.setAutoPlayAnimations(false);
        this.d = pipelineDraweeControllerBuilder2.build();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        this.a = interfaceC1669606YxLJ;
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext();
        } else {
            c06ybProvideContext = null;
        }
        this.b = c06ybProvideContext;
        this.e = false;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ.tl1()) != null) {
            zBooleanValue = interfaceC1162204ZtTl1.getValue().booleanValue();
        }
        this.f = zBooleanValue;
        HSImageView hSImageView4 = this.h;
        if (hSImageView4 != null) {
            hSImageView4.setActualImageResource(this.j);
        }
        C06YB c06yb = this.b;
        if (c06yb != null) {
            DataContextExtensionKt.LIZ(c06yb.fl1(), new ALambdaS887S0100000_3(this, 356));
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 128));
        }
    }
}
