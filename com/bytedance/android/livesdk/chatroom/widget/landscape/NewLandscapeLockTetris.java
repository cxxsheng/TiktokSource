package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C06FF;
import X.C06VK;
import X.C06XK;
import X.C06YB;
import X.C0XNL;
import X.C1567205y7;
import X.C1618306Fe;
import X.C1699506eM;
import X.C1812406wZ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1668106Yi;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.landscape.NewLandscapeLockTetris;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class NewLandscapeLockTetris extends LiveTetris implements View.OnClickListener, InterfaceC1668106Yi {
    public static final String y;
    public static final String z;
    public HSImageView o;
    public RoomContext p;

    /* renamed from: t, reason: collision with root package name */
    public int f6423t;
    public AbstractDraweeController u;
    public AbstractDraweeController v;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 325));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 326));
    public final CompositeDisposable s = new CompositeDisposable();
    public final List<C06VK> w = new ArrayList();
    public final C1812406wZ x = new BaseControllerListener<ImageInfo>() { // from class: X.06wZ
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
            if (animatable instanceof AnimatedDrawable2) {
                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                animatedDrawable2.setAnimationListener(new BaseAnimationListener(animatable, this.LIZ) { // from class: X.06wY
                    public final int a;
                    public final /* synthetic */ Animatable b;
                    public final /* synthetic */ NewLandscapeLockTetris c;

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStop(AnimatedDrawable2 drawable2) {
                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStart(AnimatedDrawable2 drawable2) {
                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                        UtilityKotlinExtentionsKt.LJIL(this.c.LJJJJ());
                    }

                    {
                        this.b = animatable;
                        this.c = newLandscapeLockTetris;
                        this.a = ((AnimatedDrawable2) animatable).getFrameCount() - 1;
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i) {
                        Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                        if (i >= this.a) {
                            ((AnimatedDrawable2) this.b).stop();
                        }
                    }
                });
                animatedDrawable2.start();
            }
        }
    };

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final HSImageView LJJJJ() {
        HSImageView hSImageView = this.o;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lockView");
        return null;
    }

    public final C06XK LJJJJI() {
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null) {
            return iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        }
        return null;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/webcast/vs_screen_locking_shadow.webp");
        y = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("http://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/webcast/vs_screen_unlocking_shadow.webp");
        z = StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        LJJJJ().setActualImageResource(R.drawable.__res_0x7f087011);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJ(), this);
        LiveAccessibilityHelper.LIZIZ(LJJJJ(), "锁定屏幕", true);
        RoomContext roomContext = this.p;
        if (roomContext != null && (interfaceC1162204ZtEn1 = roomContext.En1()) != null) {
            interfaceC1162204ZtEn1.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        super.onDestroy();
        RoomContext roomContext = this.p;
        if (roomContext != null && (interfaceC1162204ZtEn1 = roomContext.En1()) != null) {
            interfaceC1162204ZtEn1.setValue(Boolean.FALSE);
        }
        if (VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), false)) {
            VrUtils.LIZIZ(false, this.w, ((C1567205y7) LJJIJIIJI()).LIZIZ());
            ((ArrayList) this.w).clear();
        }
        this.s.clear();
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = this.f6423t - 1;
        this.f6423t = i;
        if (i < 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJIL(this, view);
        } else {
            OperateMonitor.onClick(view, NewLandscapeLockTetris.class.getName());
            LJJJIL(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        C06XK c06xkLJJJJI;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.p = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.x);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(y);
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(false);
        this.u = pipelineDraweeControllerBuilder.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(this.x);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2;
        pipelineDraweeControllerBuilder2.setUri(z);
        pipelineDraweeControllerBuilder2.setAutoPlayAnimations(false);
        this.v = pipelineDraweeControllerBuilder2.build();
        this.o = new HSImageView(LJJIJIIJI().LIZ);
        if (VSMediaUIConfigHelper.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (c06xkLJJJJI = LJJJJI()) != null) {
            c06xkLJJJJI.LIZLLL(0.0f, LJJJJ(), this, PlayerViewControl.KEY.PlayerViewLock, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, true, true, false);
        }
        ((ArrayList) this.w).add(new C06VK(new WeakReference(LJJJJ()), false));
        if (VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), false)) {
            VrUtils.LIZ(this.w, this.s, ((C1567205y7) LJJIJIIJI()).LIZIZ());
        }
        return LJJJJ();
    }

    public static void LJJJIL(NewLandscapeLockTetris newLandscapeLockTetris, View view) {
        String str;
        String str2;
        Context context;
        AbstractDraweeController abstractDraweeController;
        String str3;
        C06YB c06yb;
        C06XK c06xkLJJJJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        newLandscapeLockTetris.LJJJJ().setSelected(!newLandscapeLockTetris.LJJJJ().isSelected());
        boolean zIsSelected = newLandscapeLockTetris.LJJJJ().isSelected();
        ((C06FF) newLandscapeLockTetris.q.getValue()).c.setValue(Boolean.valueOf(zIsSelected));
        RoomContext roomContext = newLandscapeLockTetris.p;
        if (roomContext != null && (interfaceC1162204ZtEn1 = roomContext.En1()) != null) {
            interfaceC1162204ZtEn1.setValue(Boolean.valueOf(zIsSelected));
        }
        if (VSMediaUIConfigHelper.LIZ((MiddlewareBaseLayerContext) newLandscapeLockTetris.LJJIJIIJI()) && (c06yb = (C06YB) newLandscapeLockTetris.r.getValue()) != null) {
            c06yb.fl1().setValue(Boolean.valueOf(zIsSelected));
            newLandscapeLockTetris.f6423t = zIsSelected ? 1 : 0;
            C06XK c06xkLJJJJI2 = newLandscapeLockTetris.LJJJJI();
            if (c06xkLJJJJI2 != null) {
                c06xkLJJJJI2.setVisibilityStatus(!zIsSelected);
            }
            if (c06yb.fl1().getValue().booleanValue() && (c06xkLJJJJI = newLandscapeLockTetris.LJJJJI()) != null) {
                c06xkLJJJJI.resetHideTask();
            }
        }
        HashMap map = new HashMap();
        if (zIsSelected) {
            str = "lock";
        } else {
            str = "unlock";
        }
        map.put("lock_type", str);
        if (C1618306Fe.LJIIJ((C1567205y7) newLandscapeLockTetris.LJJIJIIJI())) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("room_orientation", str2);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("landscape_screen_lock_click", map, c274780Aj3, Room.class);
        String simpleName = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(context);
        int i = R.drawable.__res_0x7f087012;
        if (!zIsNetworkAvailable) {
            HSImageView hSImageViewLJJJJ = newLandscapeLockTetris.LJJJJ();
            if (!zIsSelected) {
                i = R.drawable.__res_0x7f087011;
            }
            hSImageViewLJJJJ.setActualImageResource(i);
        } else {
            GenericDraweeHierarchy hierarchy = newLandscapeLockTetris.LJJJJ().getHierarchy();
            if (hierarchy != null) {
                if (zIsSelected) {
                    i = R.drawable.__res_0x7f087011;
                }
                hierarchy.setPlaceholderImage(i);
            }
            HSImageView hSImageViewLJJJJ2 = newLandscapeLockTetris.LJJJJ();
            if (zIsSelected) {
                abstractDraweeController = newLandscapeLockTetris.u;
            } else {
                abstractDraweeController = newLandscapeLockTetris.v;
            }
            hSImageViewLJJJJ2.setController(abstractDraweeController);
            HSImageView hSImageViewLJJJJ3 = newLandscapeLockTetris.LJJJJ();
            if (zIsSelected) {
                str3 = "已锁定屏幕";
            } else {
                str3 = "锁定屏幕";
            }
            LiveAccessibilityHelper.LIZIZ(hSImageViewLJJJJ3, str3, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(newLandscapeLockTetris.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.NewLandscapeLockTetris", "com_bytedance_android_livesdk_chatroom_widget_landscape_NewLandscapeLockTetris_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
