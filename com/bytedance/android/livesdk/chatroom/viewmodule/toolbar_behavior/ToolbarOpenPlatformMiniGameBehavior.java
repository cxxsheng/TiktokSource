package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C07LM;
import X.C0XNL;
import X.C1634230sWI;
import X.C1888507Lc;
import X.C637580Osr;
import X.InterfaceC1419010mvA;
import Y.AConsumerS269S0200000_3;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class ToolbarOpenPlatformMiniGameBehavior implements C078W, Observer<KVData> {
    public final Context a;
    public final boolean b;
    public final String c;
    public View d;
    public final CompositeDisposable e;

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarOpenPlatformMiniGameBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void KC(C1888507Lc c1888507Lc) {
        String string;
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Behavior onBehaviorUpdate, isAnchor=");
        sb.append(this.b);
        sb.append(", toolbarButton: ");
        if (c1888507Lc != null) {
            string = c1888507Lc.toString();
        } else {
            string = null;
        }
        sb.append(string);
        Logger.d(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        View view;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "cmd_notify_live_game_play_toolbar_show_bubble") && (view = this.d) != null && C637580Osr.LIZ()) {
            this.e.add(((InterfaceC1419010mvA) Single.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.a))).LIZ(new AConsumerS269S0200000_3(this, view, 11)));
        }
    }

    public ToolbarOpenPlatformMiniGameBehavior(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = z;
        this.c = "ToolbarOpenPlatformMiniGameBehavior";
        this.e = new CompositeDisposable();
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.e.clear();
        if (this.b) {
            ((IOpenPlatformMgAnchorService) ServiceManager.LJIIJ(IOpenPlatformMgAnchorService.class)).setMountStatus(false);
        } else {
            ((IOpenPlatformMgAudienceService) ServiceManager.LJIIJ(IOpenPlatformMgAudienceService.class)).setMountStatus(false);
        }
    }

    public static void LIZ(ToolbarOpenPlatformMiniGameBehavior toolbarOpenPlatformMiniGameBehavior, View view) {
        String simpleName = null;
        if (toolbarOpenPlatformMiniGameBehavior.b) {
            IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
            if (iOpenPlatformMgAnchorService != null) {
                iOpenPlatformMgAnchorService.openBottomFeaturePanel(toolbarOpenPlatformMiniGameBehavior.a, null);
            }
        } else {
            IOpenPlatformMgAudienceService iOpenPlatformMgAudienceService = (IOpenPlatformMgAudienceService) ServiceManager.getService(IOpenPlatformMgAudienceService.class);
            if (iOpenPlatformMgAudienceService != null) {
                iOpenPlatformMgAudienceService.reportMpClick(MountedMiniGameSource.Toolbar);
            }
            IOpenPlatformMgAudienceService iOpenPlatformMgAudienceService2 = (IOpenPlatformMgAudienceService) ServiceManager.getService(IOpenPlatformMgAudienceService.class);
            if (iOpenPlatformMgAudienceService2 != null) {
                iOpenPlatformMgAudienceService2.openMountedMiniGame(MountedMiniGameSource.Toolbar, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarOpenPlatformMiniGameBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarOpenPlatformMiniGameBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarOpenPlatformMiniGameBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.jvm.internal.ALambdaS528S0200000_3] */
    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String strLIZ;
        int i;
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.d = view;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = R.drawable.__res_0x7f086a0c;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk9);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk3);
        if (this.b) {
            C07LM value = new SettingKey<C07LM>() { // from class: X.07LN
                {
                    new C07LM();
                    new C07LM();
                }
            }.getValue();
            if ((value == null || (boolLIZIZ = value.LIZIZ()) == null || !boolLIZIZ.booleanValue()) && !C637580Osr.LIZ()) {
                i = R.drawable.__res_0x7f0868fb;
            } else {
                i = R.drawable.__res_0x7f0868fc;
            }
            if (hSImageView != null) {
                hSImageView.setActualImageResource(i);
            }
        } else {
            C07LM value2 = new SettingKey<C07LM>() { // from class: X.07LN
                {
                    new C07LM();
                    new C07LM();
                }
            }.getValue();
            if (value2 == null || (strLIZ = value2.LIZ()) == null) {
                strLIZ = "";
            }
            if (!Intrinsics.areEqual(strLIZ, "")) {
                intRef.element = R.drawable.__res_0x7f086a0d;
                ?? aLambdaS528S0200000_3 = new ALambdaS528S0200000_3(hSImageView, intRef, 25);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = aLambdaS528S0200000_3;
                if (draweeView != null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLIZ);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                    final AFLambdaS299S0000000_3 aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(223);
                    final AFLambdaS299S0000000_3 aFLambdaS299S0000000_32 = AFLambdaS299S0000000_3.get$arr$(224);
                    final AFLambdaS416S0000000_3 aFLambdaS416S0000000_3 = AFLambdaS416S0000000_3.get$arr$(14);
                    final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(objectRef, (Ref.ObjectRef<Function0<Unit>>) 296);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.07LK
                        public final /* synthetic */ boolean LIZLLL = true;

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            super.onFailure(str, th);
                            aLambdaS834S0100000_3.invoke();
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                            if (animatable instanceof AnimatedDrawable2) {
                                final Function0<Unit> function0 = aFLambdaS299S0000000_3;
                                final Function0<Unit> function02 = aFLambdaS299S0000000_32;
                                final boolean z = this.LIZLLL;
                                final Function2<Integer, Integer, Unit> function2 = aFLambdaS416S0000000_3;
                                ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.07LL
                                    public int a = -1;

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 drawable2) {
                                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                                        function0.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 drawable2) {
                                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                                        function02.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i2) {
                                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                                        if (i2 < this.a) {
                                            if (z) {
                                                ((AnimatedDrawable2) animatable).jumpToFrame(drawable2.getFrameCount() - 1);
                                            }
                                            ((AnimatedDrawable2) animatable).stop();
                                        }
                                        function2.invoke(Integer.valueOf(i2), Integer.valueOf(drawable2.getFrameCount()));
                                        this.a = i2;
                                    }
                                });
                            }
                            if (animatable != null) {
                                animatable.start();
                            }
                        }
                    });
                    draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                }
            } else if (hSImageView != null) {
                hSImageView.setActualImageResource(intRef.element);
            }
        }
        dataCenter.observe("cmd_notify_live_game_play_toolbar_show_bubble", this);
    }
}
