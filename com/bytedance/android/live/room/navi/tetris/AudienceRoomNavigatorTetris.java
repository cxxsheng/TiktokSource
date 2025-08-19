package com.bytedance.android.live.room.navi.tetris;

import X.AbstractC1443570nYm;
import X.C06NQ;
import X.C06XM;
import X.C1619206Fn;
import X.C1621630sBy;
import X.C1688206cX;
import X.C1689206ch;
import X.C1694706da;
import X.C1699506eM;
import X.C1756906nc;
import X.C274780Aj3;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC1694906dc;
import X.InterfaceC1702406ep;
import X.InterfaceC1876707Go;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.view.EllipsizedScrollTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.room.navi.tetris.AudienceRoomNavigatorTetris;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.common.IMarqueeView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class AudienceRoomNavigatorTetris extends RoomNavigatorTetris implements Observer<KVData>, InterfaceC1694906dc {
    public HSImageView A;
    public TextView B;
    public TextView C;
    public View D;
    public View E;
    public IMarqueeView F;
    public final CompositeDisposable G = new CompositeDisposable();
    public final AudienceRoomNavigatorTetris$timerListener$1 H = new RoomTimer.Listener() { // from class: com.bytedance.android.live.room.navi.tetris.AudienceRoomNavigatorTetris$timerListener$1
        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final String getTag() {
            return "MergedVsTitle";
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final boolean onTick(long j, long j2, int i) {
            long j3 = j * j2;
            if (j3 >= PageSessionHandleDelay.DEFAULT && i == 0) {
                AudienceRoomNavigatorTetris audienceRoomNavigatorTetris = this.LIZ;
                IMarqueeView iMarqueeView = audienceRoomNavigatorTetris.F;
                if (iMarqueeView != null) {
                    iMarqueeView.startMarqueeIfNeed(new ALambdaS887S0100000_3(audienceRoomNavigatorTetris, 120));
                }
                return true;
            }
            if (j3 >= 103000 && i == 1) {
                AudienceRoomNavigatorTetris audienceRoomNavigatorTetris2 = this.LIZ;
                IMarqueeView iMarqueeView2 = audienceRoomNavigatorTetris2.F;
                if (iMarqueeView2 != null) {
                    iMarqueeView2.startMarqueeIfNeed(new ALambdaS887S0100000_3(audienceRoomNavigatorTetris2, BuildConfig.VERSION_CODE));
                }
                return true;
            }
            return false;
        }
    };
    public WidgetElement v;
    public Disposable w;
    public Disposable x;
    public FrameLayout y;
    public EllipsizedScrollTextView z;

    @Override // com.bytedance.android.live.room.navi.tetris.RoomNavigatorTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onResume() {
        super.onResume();
        LJJJJIZL();
    }

    public final void LJJJJIZL() {
        View view;
        View view2 = this.D;
        if (view2 != null && view2.getVisibility() == 0 && (view = this.f6163t) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06cu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width;
                    if (this.a.f6163t == null) {
                        return;
                    }
                    int iLIZJ = C1621630sBy.LIZJ(12.0f);
                    int width2 = 0;
                    TextView textView = this.a.C;
                    if (textView == null || textView.getVisibility() != 8) {
                        iLIZJ += C1621630sBy.LIZJ(39.0f);
                    }
                    TextView textView2 = this.a.B;
                    if (textView2 == null || textView2.getVisibility() != 8) {
                        int iLIZJ2 = iLIZJ + C1621630sBy.LIZJ(4.0f);
                        TextView textView3 = this.a.B;
                        if (textView3 != null) {
                            width = textView3.getWidth();
                        } else {
                            width = 0;
                        }
                        iLIZJ = iLIZJ2 + width;
                    }
                    int iLIZJ3 = iLIZJ + C1621630sBy.LIZJ(33.0f);
                    AudienceRoomNavigatorTetris audienceRoomNavigatorTetris = this.a;
                    EllipsizedScrollTextView ellipsizedScrollTextView = audienceRoomNavigatorTetris.z;
                    if (ellipsizedScrollTextView != null) {
                        View view3 = audienceRoomNavigatorTetris.f6163t;
                        if (view3 != null) {
                            width2 = view3.getWidth();
                        }
                        ellipsizedScrollTextView.setMaxWidth(Math.max(width2 - iLIZJ3, C1621630sBy.LIZJ(130.0f)));
                    }
                }
            }, 1000L);
        }
    }

    @Override // X.InterfaceC1694906dc
    public final void onHide() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        View view = this.D;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(0.0f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new DecelerateInterpolator())) != null) {
            interpolator.start();
        }
    }

    @Override // X.InterfaceC1694906dc
    public final void onShow() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        View view = this.D;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(180.0f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new DecelerateInterpolator())) != null) {
            interpolator.start();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1702406ep<RoomTimer> interfaceC1702406epLJIILJJIL;
        RoomTimer value;
        super.onDestroy();
        this.G.clear();
        DataCenter dataCenter = this.s;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMarqueeView iMarqueeView = this.F;
        if (iMarqueeView != null) {
            iMarqueeView.cancelAnimation();
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIILJJIL = interfaceC1613830rzOLIZJ.LJIILJJIL()) != null && (value = interfaceC1702406epLJIILJJIL.getValue()) != null) {
            value.removeListener(this.H);
        }
        ArrayList<InterfaceC1694906dc> arrayList = C1694706da.LIZIZ;
        if (arrayList.contains(this)) {
            arrayList.remove(this);
        }
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJJJJJ() {
        View view;
        View view2;
        String strLJJJJ = LJJJJ();
        String originText = null;
        if (strLJJJJ != null) {
            IMarqueeView iMarqueeView = this.F;
            if (iMarqueeView != null) {
                originText = iMarqueeView.getOriginText();
            }
            if (strLJJJJ.equals(originText)) {
                return;
            }
        }
        IMarqueeView iMarqueeView2 = this.F;
        if (iMarqueeView2 != null) {
            iMarqueeView2.cancelAnimation();
        }
        if (!C1688206cX.LIZ() && !C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
            EllipsizedScrollTextView ellipsizedScrollTextView = this.z;
            if (ellipsizedScrollTextView != null) {
                ellipsizedScrollTextView.setEllipsize(TextUtils.TruncateAt.END);
            }
            EllipsizedScrollTextView ellipsizedScrollTextView2 = this.z;
            if (ellipsizedScrollTextView2 != null) {
                ellipsizedScrollTextView2.setText(LJJJJ());
                return;
            }
            return;
        }
        Object obj = this.F;
        if ((obj instanceof FrameLayout) && (view2 = (View) obj) != null) {
            view2.setAlpha(1.0f);
        }
        Object obj2 = this.F;
        if ((obj2 instanceof FrameLayout) && (view = (View) obj2) != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.F, "alpha", 1.0f, 0.0f).setDuration(200L);
        AnimatorUtilsKt.doOnComplete(duration, new ALambdaS887S0100000_3(this, 123));
        duration.start();
    }

    public final String LJJJJ() {
        IRoom iRoomMiddlewareRoom;
        boolean z;
        View view;
        View view2;
        IRoom iRoomMiddlewareRoom2;
        IEpisodeExtraInfo episodeExtra;
        IEpisodeExtraInfo episodeExtra2;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        String title;
        VSCameraInfo vSCameraInfoLJIILLIIL2;
        DataCenter dataCenter = this.s;
        String title2 = null;
        if (dataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        } else {
            iRoomMiddlewareRoom = null;
        }
        boolean z2 = true;
        if (iRoomMiddlewareRoom != null && iRoomMiddlewareRoom.isMergeVSRoom()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!C1688206cX.LIZ() && !C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                EllipsizedScrollTextView ellipsizedScrollTextView = this.z;
                if (ellipsizedScrollTextView != null) {
                    LayoutParamExtensionsKt.LJIIL(ellipsizedScrollTextView, C1621630sBy.LIZJ(8.0f));
                }
            } else {
                Object obj = this.F;
                if ((obj instanceof FrameLayout) && (view2 = (View) obj) != null) {
                    LayoutParamExtensionsKt.LJIIL(view2, C1621630sBy.LIZJ(0.0f));
                }
            }
            DataCenter dataCenter2 = this.s;
            if (dataCenter2 != null) {
                iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2);
            } else {
                iRoomMiddlewareRoom2 = null;
            }
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI == null || (vSCameraInfoLJIILLIIL2 = interfaceC1876707GoLJIIJJI.LJIILLIIL(this.s)) == null || vSCameraInfoLJIILLIIL2.cameraType != VSCameraType.CAMERA_TYPE_MATCH.getValue()) {
                z2 = false;
            }
            if (z2) {
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI2 != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI2.LJIILLIIL(this.s)) != null && (title = vSCameraInfoLJIILLIIL.getTitle()) != null) {
                    return title;
                }
                if (iRoomMiddlewareRoom2 != null && (episodeExtra2 = iRoomMiddlewareRoom2.getEpisodeExtra()) != null) {
                    title2 = episodeExtra2.getTitle();
                }
                String strValueOf = String.valueOf(title2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentVsTitle is ");
                sb.append(strValueOf);
                sb.append(" current cameratype is CAMERA_TYPE_MATCH");
                ALogger.d("VSTitle", StringBuilderCache.release(sb));
                return strValueOf;
            }
            if (iRoomMiddlewareRoom2 != null && (episodeExtra = iRoomMiddlewareRoom2.getEpisodeExtra()) != null) {
                title2 = episodeExtra.getTitle();
            }
            String strValueOf2 = String.valueOf(title2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("currentVsTitle is ");
            sb2.append(strValueOf2);
            sb2.append(" current cameratype is not CAMERA_TYPE_MATCH");
            ALogger.d("VSTitle", StringBuilderCache.release(sb2));
            return strValueOf2;
        }
        if (!C1688206cX.LIZ() && !C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
            EllipsizedScrollTextView ellipsizedScrollTextView2 = this.z;
            if (ellipsizedScrollTextView2 != null) {
                LayoutParamExtensionsKt.LJIIL(ellipsizedScrollTextView2, C1621630sBy.LIZJ(0.0f));
            }
        } else {
            Object obj2 = this.F;
            if ((obj2 instanceof FrameLayout) && (view = (View) obj2) != null) {
                LayoutParamExtensionsKt.LJIIL(view, C1621630sBy.LIZJ(0.0f));
            }
        }
        if (iRoomMiddlewareRoom == null) {
            return null;
        }
        return iRoomMiddlewareRoom.getTitle();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015e  */
    /* JADX WARN: Type inference failed for: r9v20, types: [X.06H9] */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.tetris.AudienceRoomNavigatorTetris.LJJIJLIJ():void");
    }

    public final void LJJJJI(IRoom iRoom) {
        String introduction;
        String introduction2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room?.introduction:");
        if (iRoom != null) {
            introduction = iRoom.getIntroduction();
        } else {
            introduction = null;
        }
        sb.append(introduction);
        sb.append("、OrientationUtils.displayRotation():");
        sb.append(OrientationUtils.LIZ());
        ALogger.e("AudienceRoomNavigatorTetris", StringBuilderCache.release(sb));
        View view = this.D;
        if (view != null) {
            int i = 0;
            if (iRoom != null && (introduction2 = iRoom.getIntroduction()) != null && introduction2.length() != 0 && (PadConfigUtils.LIZJ() || CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 9}).contains(Integer.valueOf(OrientationUtils.LIZ())))) {
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_intro_title_show", IRoom.class, C274780Aj3.class);
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        int i;
        final C06NQ iLiveSdkProjectModeService;
        View view;
        C06XM drawCleanScreenViewModel;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
            i = R.layout.__res_0x7f0d4032;
        } else {
            i = R.layout.__res_0x7f0d4030;
        }
        View viewLIZJ = inflater.LIZJ(i);
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (drawCleanScreenViewModel = iNavigationProxyService.getDrawCleanScreenViewModel()) != null) {
            drawCleanScreenViewModel.LIZ(this.s, viewLIZJ, C1619206Fn.LJIIJ((MiddlewareBaseLayerContext) LJJIJIIJI()));
        }
        this.y = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ro);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._0sd_res_0x7f0aae5c);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._00o_res_0x7f0aafac);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._00n_res_0x7f0aafab);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.cjj);
        this.z = (EllipsizedScrollTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tv_title);
        this.A = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.nc__res_0x7f0a59fd);
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tv_desc);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.xh6);
        this.f6163t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.vx1);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.z4u);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.vx1);
        View view2 = this.f6163t;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 85));
        }
        INavigationProxyService iNavigationProxyService2 = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService2 != null && (iLiveSdkProjectModeService = iNavigationProxyService2.getILiveSdkProjectModeService()) != null && Intrinsics.areEqual(iLiveSdkProjectModeService.isPerfToolsDebug(), Boolean.TRUE) && (view = this.f6163t) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.06NP
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view3) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view3);
                    }
                    OperateMonitor.onLongClick(view3, C06NP.class.getName());
                    return LIZ(this, view3);
                }

                public static boolean LIZ(C06NP c06np, View view3) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c06np.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.tet.AudienceRoomNavigatorTetris$createTetrisView$2$1", "com_bytedance_android_live_room_navi_tetris_AudienceRoomNavigatorTetris$createTetrisView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Context context = c06np.a.LJJIJIIJI().LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    iLiveSdkProjectModeService.LIZ((FragmentActivity) context);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        EllipsizedScrollTextView ellipsizedScrollTextView = this.z;
        if (ellipsizedScrollTextView != null) {
            ellipsizedScrollTextView.setMarqueeRepeatLimit(1);
        }
        if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
            this.F = (IMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.qjb);
        } else {
            this.F = (IMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.qjb);
        }
        if (PadConfigUtils.LIZJ()) {
            ViewGroup viewGroup = this.o;
            if (viewGroup != null) {
                LayoutParamExtensionsKt.LJIIL(viewGroup, C1621630sBy.LIZJ(12.0f));
            }
            ImageView imageView = this.r;
            if (imageView != null) {
                LayoutParamExtensionsKt.LJIILIIL(imageView, C1621630sBy.LIZJ(12.0f));
            }
            TextView textView = this.B;
            if (textView != null) {
                LayoutParamExtensionsKt.LJIIL(textView, C1621630sBy.LIZJ(20.0f));
            }
        }
        return viewLIZJ;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        EllipsizedScrollTextView ellipsizedScrollTextView;
        String str;
        IRoom iRoomMiddlewareRoom;
        IEpisodeExtraInfo episodeExtra;
        long roomId;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        Observable<AbstractC1443570nYm<IRoom>> observableOnValueChanged;
        Disposable disposableSubscribe;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1836833765) {
                if (iHashCode != 956730793) {
                    if (iHashCode == 1005883595 && key.equals("cmd_update_mic_room_due_to_part_show")) {
                        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
                        Room roomLJIIJ = C1619206Fn.LJIIJ((MiddlewareBaseLayerContext) LJJIJIIJI());
                        if (roomLJIIJ != null) {
                            roomId = roomLJIIJ.getRoomId();
                        } else {
                            roomId = 0;
                        }
                        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(roomId, dataCenter);
                        if (interfaceC1591810rPsLJFF != null && (interactionDataPrepared = interfaceC1591810rPsLJFF.getInteractionDataPrepared()) != null && (observableOnValueChanged = interactionDataPrepared.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 116), 56))) != null) {
                            this.w = disposableSubscribe;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!key.equals("data_room_title")) {
                    return;
                }
                Object data = kVData.getData();
                if (!(data instanceof String) || (str = (String) data) == null || Intrinsics.areEqual(str, "")) {
                    return;
                }
                if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                    DataCenter dataCenter2 = this.s;
                    if (dataCenter2 != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2)) != null && (episodeExtra = iRoomMiddlewareRoom.getEpisodeExtra()) != null) {
                        episodeExtra.setTitle(str);
                    }
                    InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
                    if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LJIIJJI(this.s)) {
                        return;
                    } else {
                        LJJJJJ();
                    }
                }
                if (!C1688206cX.LIZ() && !C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                    EllipsizedScrollTextView ellipsizedScrollTextView2 = this.z;
                    if (ellipsizedScrollTextView2 != null) {
                        ellipsizedScrollTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    EllipsizedScrollTextView ellipsizedScrollTextView3 = this.z;
                    if (ellipsizedScrollTextView3 == null) {
                        return;
                    }
                    ellipsizedScrollTextView3.setText(str);
                    return;
                }
                IMarqueeView iMarqueeView = this.F;
                if (iMarqueeView == null) {
                    return;
                }
                iMarqueeView.setTextWithEllipsis(str);
                return;
            }
            if (!key.equals("cmd_widget_loaded") || C1688206cX.LIZ() || C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) || (ellipsizedScrollTextView = this.z) == null) {
                return;
            }
            ellipsizedScrollTextView.LJIJJLI();
        }
    }
}
