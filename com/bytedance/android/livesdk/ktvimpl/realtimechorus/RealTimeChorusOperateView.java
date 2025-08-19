package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C04FF;
import X.C05F3;
import X.C0AZG;
import X.C0C07;
import X.C0CC2;
import X.C0CC3;
import X.C0CF1;
import X.C0PQK;
import X.C0PQL;
import X.C0PQW;
import X.C0PRJ;
import X.C0PUK;
import X.C0PV9;
import X.C0XNL;
import X.C1621630sBy;
import X.C269920AbD;
import X.C270760AcZ;
import X.C274780Aj3;
import X.C311420C2n;
import X.C648770PQa;
import X.C648850PQi;
import X.C648950PQs;
import X.C936650aNA;
import X.InterfaceC1702406ep;
import X.InterfaceC271070Ad4;
import X.InterfaceC648780PQb;
import X.InterfaceC648870PQk;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.log.RTChorusJoinChorusMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class RealTimeChorusOperateView extends ConstraintLayout {
    public final CompositeDisposable a;
    public RTChorusJoinChorusMonitor b;
    public C0PRJ c;
    public boolean d;
    public TextView e;
    public ConstraintLayout f;
    public TextView g;
    public TextView h;
    public ImageView i;
    public ImageView j;
    public RealtimeChorusProgressImageView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public int f6795m;
    public WeakReference<InterfaceC648870PQk> n;
    public InterfaceC648870PQk o;
    public final List<MusicPanel> p;
    public final RealTimeChorusOperateView$musicDownloadCallback$1 q;

    public final RealtimeChorusProgressImageView getChorusContainer() {
        return this.k;
    }

    public final int getJoinBtnStatus() {
        return this.f6795m;
    }

    public final MusicPanel getCurPlayingMusicPanel() {
        int i = C648950PQs.g;
        C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
        if (c648950PQsLIZ != null) {
            return c648950PQsLIZ.cl1();
        }
        return null;
    }

    private final C0PRJ getKtvMusicDownloadOptWrapper() {
        C0PRJ c0prjMd;
        if (this.c == null) {
            C311420C2n.c.getClass();
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            C0PRJ c0prj = null;
            if (interfaceC648780PQbLIZJ != null) {
                c0prjMd = interfaceC648780PQbLIZJ.Md();
            } else {
                c0prjMd = null;
            }
            if (c0prjMd instanceof C0PRJ) {
                c0prj = c0prjMd;
            }
            this.c = c0prj;
        }
        return this.c;
    }

    private final InterfaceC648870PQk getSingInfoProvider() {
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            WeakReference<InterfaceC648870PQk> weakReference = this.n;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return this.o;
    }

    public final void L1() {
        RealtimeChorusProgressImageView realtimeChorusProgressImageView;
        IImageModel iImageModelR6;
        int i = this.f6795m;
        if ((i == 1 || i == 2 || i == 3) && (realtimeChorusProgressImageView = this.k) != null) {
            InterfaceC648870PQk singInfoProvider = getSingInfoProvider();
            if (singInfoProvider != null) {
                iImageModelR6 = singInfoProvider.R6();
            } else {
                iImageModelR6 = null;
            }
            realtimeChorusProgressImageView.LIZ(iImageModelR6);
        }
    }

    public final RTChorusJoinChorusMonitor getJoinChorusMonitor() {
        RTChorusJoinChorusMonitor rTChorusJoinChorusMonitorWb;
        if (this.b == null) {
            C311420C2n.c.getClass();
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            RTChorusJoinChorusMonitor rTChorusJoinChorusMonitor = null;
            if (interfaceC648780PQbLIZJ != null) {
                rTChorusJoinChorusMonitorWb = interfaceC648780PQbLIZJ.wb();
            } else {
                rTChorusJoinChorusMonitorWb = null;
            }
            if (rTChorusJoinChorusMonitorWb instanceof RTChorusJoinChorusMonitor) {
                rTChorusJoinChorusMonitor = rTChorusJoinChorusMonitorWb;
            }
            this.b = rTChorusJoinChorusMonitor;
        }
        return this.b;
    }

    public final void P1() {
        RealTimeChorusAnchorWidget realTimeChorusAnchorWidget;
        C0PQW.LLLIIII.getClass();
        C0PQW c0pqwLIZ = C0CC2.LIZ();
        if ((c0pqwLIZ instanceof RealTimeChorusAnchorWidget) && (realTimeChorusAnchorWidget = (RealTimeChorusAnchorWidget) c0pqwLIZ) != null && Intrinsics.areEqual(realTimeChorusAnchorWidget.audioMute(), Boolean.TRUE)) {
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f087090);
                return;
            }
            return;
        }
        ImageView imageView2 = this.j;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f087091);
    }

    public final void H1() {
        double dV2;
        Long lValueOf;
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        if (KtvSettingHelper.LJIIZILJ().getEnableOptimize()) {
            setJoiningChorus(false);
        }
        C648850PQi.LJIIJ("exit");
        C648770PQa c648770PQa = C311420C2n.c;
        InterfaceC648870PQk singInfoProvider = getSingInfoProvider();
        if (singInfoProvider != null) {
            dV2 = singInfoProvider.v2();
        } else {
            dV2 = 0.0d;
        }
        AFLambdaS369S0000000_15 aFLambdaS369S0000000_15 = AFLambdaS369S0000000_15.get$arr$(239);
        c648770PQa.getClass();
        C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
        if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.K0(dV2, aFLambdaS369S0000000_15);
        }
        MusicPanel curPlayingMusicPanel = getCurPlayingMusicPanel();
        Long lValueOf2 = null;
        if (curPlayingMusicPanel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("music_name", curPlayingMusicPanel.getMusic().getTitle());
            jSONObject.put("music_id", curPlayingMusicPanel.getMusic().LJIILIIL());
            InteractiveSongUserInfo topUser = curPlayingMusicPanel.getTopUser();
            if (topUser != null) {
                lValueOf = Long.valueOf(topUser.getId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("order_user_id", String.valueOf(lValueOf));
            C0PQK.LJJIII(LinkMonitorData.LeaveChorusBtnClicked, jSONObject);
        }
        if (curPlayingMusicPanel != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("music_name", curPlayingMusicPanel.getMusic().getTitle());
            jSONObject2.put("music_id", curPlayingMusicPanel.getMusic().LJIILIIL());
            InteractiveSongUserInfo topUser2 = curPlayingMusicPanel.getTopUser();
            if (topUser2 != null) {
                lValueOf2 = Long.valueOf(topUser2.getId());
            }
            jSONObject2.put("order_user_id", String.valueOf(lValueOf2));
            C0PQL.LJFF(jSONObject2);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.LeaveChorus, "LeaveChorusClick", 0, null, jSONObject2, 88);
        }
    }

    public final void setChorusContainer(RealtimeChorusProgressImageView realtimeChorusProgressImageView) {
        this.k = realtimeChorusProgressImageView;
    }

    public final void setJoiningChorus(boolean z) {
        if (this.d != z) {
            this.d = z;
        }
    }

    public final void setSingInfoProvider(InterfaceC648870PQk infoProvider) {
        Intrinsics.checkNotNullParameter(infoProvider, "infoProvider");
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            this.n = new WeakReference<>(infoProvider);
        } else {
            this.o = infoProvider;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.RealTimeChorusOperateView", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_RealTimeChorusOperateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(String url) {
        RealtimeChorusProgressImageView realtimeChorusProgressImageView;
        DraweeController controller;
        Intrinsics.checkNotNullParameter(url, "url");
        if (((Boolean) KtvSettingHelper.LJIIJ.getValue()).booleanValue() && this.f6795m == 1 && (realtimeChorusProgressImageView = this.k) != null) {
            HSImageView hSImageView = realtimeChorusProgressImageView.e;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            HSImageView hSImageView2 = realtimeChorusProgressImageView.e;
            final ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(realtimeChorusProgressImageView, 489);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            if (hSImageView2 != null) {
                controller = hSImageView2.getController();
            } else {
                controller = null;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(url));
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Q1i
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        final Function0<Unit> function0 = aLambdaS846S0100000_15;
                        final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                        animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend) { // from class: X.0kri
                            @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                            public final int getLoopCount() {
                                return 1;
                            }
                        });
                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                        animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.0Q1j
                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationReset(AnimatedDrawable2 animatedDrawable22) {
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                            }

                            @Override // com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                function0.invoke();
                            }
                        });
                        animatedDrawable2.start();
                    }
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
        }
    }

    public final void Q1(int i) {
        String strValueOf;
        if (i > 0) {
            C0PV9.LIZ.getClass();
            if (!C0PV9.LJIIIIZZ()) {
                TextView textView = this.h;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.g;
                if (textView3 != null) {
                    if (i > 99) {
                        strValueOf = "99+";
                    } else {
                        strValueOf = String.valueOf(i);
                    }
                    textView3.setText(strValueOf);
                }
                TextView textView4 = this.e;
                if (textView4 != null) {
                    LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(7.0f), textView4);
                }
                TextView textView5 = this.e;
                if (textView5 != null) {
                    LayoutParamExtensionsKt.LJIILIIL(textView5, C1621630sBy.LIZJ(7.0f));
                    return;
                }
                return;
            }
        }
        if (KtvSettingHelper.LJJI() && !C0C07.LJJL.LIZ().booleanValue() && ((Number) KtvSettingHelper.LLIIIZ.getValue()).intValue() * 1000 > System.currentTimeMillis()) {
            TextView textView6 = this.h;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
        } else {
            TextView textView7 = this.h;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
        }
        TextView textView8 = this.g;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        TextView textView9 = this.g;
        if (textView9 != null) {
            textView9.setText("");
        }
        TextView textView10 = this.e;
        if (textView10 != null) {
            LayoutParamExtensionsKt.LJIILJJIL(0, textView10);
        }
        TextView textView11 = this.e;
        if (textView11 == null) {
            return;
        }
        LayoutParamExtensionsKt.LJIILIIL(textView11, 0);
    }

    public final void T1(boolean z) {
        boolean z2;
        boolean z3;
        if (KtvSettingHelper.LJIIZILJ().getEnableOptimize() && z) {
            C311420C2n.c.getClass();
            boolean zLJIIIIZZ = C648770PQa.LJIIIIZZ();
            if (C648770PQa.LIZIZ() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            if (interfaceC648780PQbLIZJ != null && interfaceC648780PQbLIZJ.isPlaying()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && (!zLJIIIIZZ || !z3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSingStatus ;; music not ready ;; isViceSinger == ");
                sb.append(zLJIIIIZZ);
                sb.append(" ;; isLeadSinger == ");
                sb.append(z2);
                sb.append(" ;; isPlaying == ");
                sb.append(z3);
                C0AZG.LIZ("RealTimeChorusOperateView", StringBuilderCache.release(sb));
                return;
            }
        }
        if (z) {
            ImageView imageView = this.i;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (C270760AcZ.LJIIIIZZ()) {
                FrameLayout frameLayout = this.l;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.l;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(8);
            return;
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (C270760AcZ.LJIIIIZZ()) {
            FrameLayout frameLayout3 = this.l;
            if (frameLayout3 == null) {
                return;
            }
            frameLayout3.setVisibility(0);
            return;
        }
        FrameLayout frameLayout4 = this.l;
        if (frameLayout4 == null) {
            return;
        }
        frameLayout4.setVisibility(8);
    }

    public final void E1(String source) {
        Long lValueOf;
        if (KtvSettingHelper.LJIIZILJ().getEnableOptimize()) {
            if (this.d) {
                C0AZG.LIZ("RealTimeChorusOperateView", "isJoiningChorus so return");
                return;
            }
            setJoiningChorus(true);
        }
        MusicPanel curPlayingMusicPanel = getCurPlayingMusicPanel();
        C648850PQi.LJIIJ("join");
        Long lValueOf2 = null;
        if (curPlayingMusicPanel != null) {
            RTChorusJoinChorusMonitor joinChorusMonitor = getJoinChorusMonitor();
            if (joinChorusMonitor != null) {
                joinChorusMonitor.LIZLLL();
            }
            if (((Boolean) KtvSettingHelper.LJIIJJI.getValue()).booleanValue()) {
                Iterator it = ((ArrayList) this.p).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!((MusicPanel) next).getMusic().LJJIJIIJIL(curPlayingMusicPanel.getMusic())) {
                        if (next != null) {
                            Iterator it2 = ((ArrayList) this.p).iterator();
                            while (it2.hasNext()) {
                                MusicPanel musicPanel = (MusicPanel) it2.next();
                                KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
                                KtvMusicManager.LIZ(musicPanel);
                            }
                        }
                    }
                }
                ((ArrayList) this.p).add(curPlayingMusicPanel);
            }
            C0PRJ ktvMusicDownloadOptWrapper = getKtvMusicDownloadOptWrapper();
            if (ktvMusicDownloadOptWrapper != null) {
                C0PRJ.LIZ(ktvMusicDownloadOptWrapper, curPlayingMusicPanel, this.q, ((Boolean) KtvSettingHelper.LJIIJJI.getValue()).booleanValue());
            }
        } else {
            setJoiningChorus(false);
        }
        if (curPlayingMusicPanel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("music_name", curPlayingMusicPanel.getMusic().getTitle());
            jSONObject.put("music_id", curPlayingMusicPanel.getMusic().LJIILIIL());
            InteractiveSongUserInfo topUser = curPlayingMusicPanel.getTopUser();
            if (topUser != null) {
                lValueOf = Long.valueOf(topUser.getId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("order_user_id", String.valueOf(lValueOf));
            C0PQK.LJJIII(LinkMonitorData.JoinChorusBtnClicked, jSONObject);
        }
        Intrinsics.checkNotNullParameter(source, "source");
        if (curPlayingMusicPanel != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("music_name", curPlayingMusicPanel.getMusic().getTitle());
            jSONObject2.put("music_id", curPlayingMusicPanel.getMusic().LJIILIIL());
            InteractiveSongUserInfo topUser2 = curPlayingMusicPanel.getTopUser();
            if (topUser2 != null) {
                lValueOf2 = Long.valueOf(topUser2.getId());
            }
            jSONObject2.put("order_user_id", String.valueOf(lValueOf2));
            jSONObject2.put("source", source);
            jSONObject2.put("log_trace", Log.getStackTraceString(new Throwable()));
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "JoinChorusClick", 0, null, jSONObject2, 88);
        }
    }

    public final void I1(int i) {
        boolean z;
        C04FF c04ff;
        HSImageView hSImageView;
        C04FF c04ff2;
        HSImageView hSImageView2;
        HSImageView hSImageView3;
        C04FF c04ff3;
        HSImageView hSImageView4;
        C04FF c04ff4;
        String str;
        Object obj;
        boolean z2;
        boolean z3;
        if (KtvSettingHelper.LJIIZILJ().getEnableOptimize() && i == 4) {
            C311420C2n.c.getClass();
            boolean zLJIIIIZZ = C648770PQa.LJIIIIZZ();
            if (C648770PQa.LIZIZ() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            if (interfaceC648780PQbLIZJ != null && interfaceC648780PQbLIZJ.isPlaying()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && (!zLJIIIIZZ || !z3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateChorusBtnStatus ;; music not ready ;; isViceSinger == ");
                sb.append(zLJIIIIZZ);
                sb.append(" ;; isLeadSinger == ");
                sb.append(z2);
                sb.append(" ;; isPlaying == ");
                sb.append(z3);
                C0AZG.LIZ("RealTimeChorusOperateView", StringBuilderCache.release(sb));
                return;
            }
        }
        int i2 = this.f6795m;
        if (i2 == i) {
            return;
        }
        if (i2 != 1 ? i2 != 2 ? i2 != 3 || i != 1 : i != 1 : i != 2) {
            z = false;
        } else {
            z = true;
        }
        this.f6795m = i;
        if (getVisibility() == 0 && !z) {
            if (i != 1 && i != 2) {
                if (i == 4 || i == 5) {
                    str = "exit";
                }
            } else {
                str = "join";
            }
            String str2 = "0";
            if (i != 1 && i != 4) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            HashMap map = new HashMap();
            C648850PQi.LIZ(map);
            C648850PQi.LIZJ(map);
            C648850PQi.LIZIZ(map);
            map.put("button_type", str);
            map.put("is_used", obj);
            if (C648850PQi.LJII()) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_fixed_guest", str2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_join_icon_show", map, IRoom.class, C274780Aj3.class);
        }
        IImageModel iImageModelR6 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView = this.k;
                            if (realtimeChorusProgressImageView != null) {
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11acb4);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                realtimeChorusProgressImageView.setText(strLJJIII);
                            }
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView2 = this.k;
                            if (realtimeChorusProgressImageView2 != null && (c04ff4 = realtimeChorusProgressImageView2.a) != null) {
                                c04ff4.setProgress(0.0f);
                            }
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView3 = this.k;
                            if (realtimeChorusProgressImageView3 != null) {
                                realtimeChorusProgressImageView3.LIZ(IImageModel.CC.genBy(C0PUK.LIZIZ));
                            }
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView4 = this.k;
                            if (realtimeChorusProgressImageView4 != null) {
                                realtimeChorusProgressImageView4.setAlpha(0.34f);
                            }
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView5 = this.k;
                            if (realtimeChorusProgressImageView5 != null) {
                                realtimeChorusProgressImageView5.setClickable(false);
                            }
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView6 = this.k;
                            if (realtimeChorusProgressImageView6 != null) {
                                realtimeChorusProgressImageView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                            }
                            RealtimeChorusProgressImageView realtimeChorusProgressImageView7 = this.k;
                            if (realtimeChorusProgressImageView7 != null && (hSImageView4 = realtimeChorusProgressImageView7.e) != null) {
                                hSImageView4.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView8 = this.k;
                    if (realtimeChorusProgressImageView8 != null) {
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11acb4);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        realtimeChorusProgressImageView8.setText(strLJJIII2);
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView9 = this.k;
                    if (realtimeChorusProgressImageView9 != null && (c04ff3 = realtimeChorusProgressImageView9.a) != null) {
                        c04ff3.setProgress(0.0f);
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView10 = this.k;
                    if (realtimeChorusProgressImageView10 != null) {
                        realtimeChorusProgressImageView10.LIZ(IImageModel.CC.genBy(C0PUK.LIZIZ));
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView11 = this.k;
                    if (realtimeChorusProgressImageView11 != null) {
                        realtimeChorusProgressImageView11.setAlpha(1.0f);
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView12 = this.k;
                    if (realtimeChorusProgressImageView12 != null) {
                        realtimeChorusProgressImageView12.setClickable(true);
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView13 = this.k;
                    if (realtimeChorusProgressImageView13 != null) {
                        realtimeChorusProgressImageView13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                    }
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView14 = this.k;
                    if (realtimeChorusProgressImageView14 == null || (hSImageView3 = realtimeChorusProgressImageView14.e) == null) {
                        return;
                    }
                    hSImageView3.setVisibility(8);
                    return;
                }
                RealtimeChorusProgressImageView realtimeChorusProgressImageView15 = this.k;
                if (realtimeChorusProgressImageView15 != null) {
                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11acb1);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                    realtimeChorusProgressImageView15.setText(strLJJIII3);
                }
                RealtimeChorusProgressImageView realtimeChorusProgressImageView16 = this.k;
                if (realtimeChorusProgressImageView16 != null) {
                    InterfaceC648870PQk singInfoProvider = getSingInfoProvider();
                    if (singInfoProvider != null) {
                        iImageModelR6 = singInfoProvider.R6();
                    }
                    realtimeChorusProgressImageView16.LIZ(iImageModelR6);
                }
                RealtimeChorusProgressImageView realtimeChorusProgressImageView17 = this.k;
                if (realtimeChorusProgressImageView17 != null) {
                    realtimeChorusProgressImageView17.setAlpha(1.0f);
                }
                RealtimeChorusProgressImageView realtimeChorusProgressImageView18 = this.k;
                if (realtimeChorusProgressImageView18 != null) {
                    realtimeChorusProgressImageView18.setClickable(true);
                }
                RealtimeChorusProgressImageView realtimeChorusProgressImageView19 = this.k;
                if (realtimeChorusProgressImageView19 != null) {
                    realtimeChorusProgressImageView19.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2E2929"));
                }
                RealtimeChorusProgressImageView realtimeChorusProgressImageView20 = this.k;
                if (realtimeChorusProgressImageView20 == null || (hSImageView2 = realtimeChorusProgressImageView20.e) == null) {
                    return;
                }
                hSImageView2.setVisibility(8);
                return;
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView21 = this.k;
            if (realtimeChorusProgressImageView21 != null) {
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11acb3);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                realtimeChorusProgressImageView21.setText(strLJJIII4);
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView22 = this.k;
            if (realtimeChorusProgressImageView22 != null && (c04ff2 = realtimeChorusProgressImageView22.a) != null) {
                c04ff2.setProgress(0.0f);
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView23 = this.k;
            if (realtimeChorusProgressImageView23 != null) {
                InterfaceC648870PQk singInfoProvider2 = getSingInfoProvider();
                if (singInfoProvider2 != null) {
                    iImageModelR6 = singInfoProvider2.R6();
                }
                realtimeChorusProgressImageView23.LIZ(iImageModelR6);
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView24 = this.k;
            if (realtimeChorusProgressImageView24 != null) {
                realtimeChorusProgressImageView24.setAlpha(0.5f);
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView25 = this.k;
            if (realtimeChorusProgressImageView25 != null) {
                realtimeChorusProgressImageView25.setClickable(false);
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView26 = this.k;
            if (realtimeChorusProgressImageView26 != null) {
                realtimeChorusProgressImageView26.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2E2929"));
            }
            RealtimeChorusProgressImageView realtimeChorusProgressImageView27 = this.k;
            if (realtimeChorusProgressImageView27 == null || (hSImageView = realtimeChorusProgressImageView27.e) == null) {
                return;
            }
            hSImageView.setVisibility(8);
            return;
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView28 = this.k;
        if (realtimeChorusProgressImageView28 != null) {
            String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11acb3);
            Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
            realtimeChorusProgressImageView28.setText(strLJJIII5);
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView29 = this.k;
        if (realtimeChorusProgressImageView29 != null && (c04ff = realtimeChorusProgressImageView29.a) != null) {
            c04ff.setProgress(0.0f);
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView30 = this.k;
        if (realtimeChorusProgressImageView30 != null) {
            InterfaceC648870PQk singInfoProvider3 = getSingInfoProvider();
            if (singInfoProvider3 != null) {
                iImageModelR6 = singInfoProvider3.R6();
            }
            realtimeChorusProgressImageView30.LIZ(iImageModelR6);
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView31 = this.k;
        if (realtimeChorusProgressImageView31 != null) {
            realtimeChorusProgressImageView31.setAlpha(1.0f);
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView32 = this.k;
        if (realtimeChorusProgressImageView32 != null) {
            realtimeChorusProgressImageView32.setClickable(true);
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView33 = this.k;
        if (realtimeChorusProgressImageView33 == null) {
            return;
        }
        realtimeChorusProgressImageView33.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2E2929"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RealTimeChorusOperateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusOperateView$musicDownloadCallback$1] */
    public RealTimeChorusOperateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new CompositeDisposable();
        new Pair(null, Boolean.TRUE);
        this.p = new ArrayList();
        this.q = new InterfaceC271070Ad4() { // from class: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusOperateView$musicDownloadCallback$1
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i2, MusicPanel musicPanel) {
                C04FF c04ff;
                if (musicPanel != null && KtvUtilsKt.LJIL(musicPanel, this.LIZ.getCurPlayingMusicPanel())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("music id == ");
                    sb.append(musicPanel.getMusicId());
                    sb.append(" ;; progress == ");
                    sb.append(i2);
                    C0AZG.LIZ("RealTimeChorusOperateView", StringBuilderCache.release(sb));
                    this.LIZ.I1(3);
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView = this.LIZ.k;
                    if (realtimeChorusProgressImageView != null && (c04ff = realtimeChorusProgressImageView.a) != null) {
                        c04ff.setProgress(i2);
                    }
                }
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel, int i2, String str) {
                String strLJIJJ;
                InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
                InterfaceC648780PQb value;
                if (musicPanel != null && KtvUtilsKt.LJIL(musicPanel, this.LIZ.getCurPlayingMusicPanel())) {
                    ((ArrayList) this.LIZ.p).remove(musicPanel);
                    if (KtvSettingHelper.LJIIZILJ().getEnableOptimize()) {
                        this.LIZ.getClass();
                        C0CF1.LLLIIIIL.getClass();
                        C0CF1 c0cf1LIZ = C0CC3.LIZ();
                        if ((c0cf1LIZ != null && c0cf1LIZ.isEngineOn()) || C270760AcZ.LJIIIIZZ()) {
                            C648770PQa c648770PQa = C311420C2n.c;
                            AFLambdaS369S0000000_15 aFLambdaS369S0000000_15 = AFLambdaS369S0000000_15.get$arr$(238);
                            c648770PQa.getClass();
                            C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
                            if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                                value.K0(0.0d, aFLambdaS369S0000000_15);
                            }
                        }
                    }
                    this.LIZ.setJoiningChorus(false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("musicDownloadCallback ");
                    KtvMusic music = musicPanel.getMusic();
                    if (music != null) {
                        strLJIJJ = music.LJIJJ();
                    } else {
                        strLJIJJ = null;
                    }
                    sb.append(strLJIJJ);
                    sb.append(" onFailed errorCode : ");
                    sb.append(i2);
                    sb.append("  ");
                    sb.append(str);
                    sb.append(' ');
                    C0AZG.LIZ("RealTimeChorusOperateView", StringBuilderCache.release(sb));
                    this.LIZ.I1(1);
                }
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
                InterfaceC648780PQb value;
                C04FF c04ff;
                if (musicPanel != null && KtvUtilsKt.LJIL(musicPanel, this.LIZ.getCurPlayingMusicPanel())) {
                    ((ArrayList) this.LIZ.p).remove(musicPanel);
                    this.LIZ.I1(3);
                    RealtimeChorusProgressImageView realtimeChorusProgressImageView = this.LIZ.k;
                    if (realtimeChorusProgressImageView != null && (c04ff = realtimeChorusProgressImageView.a) != null) {
                        c04ff.setProgress(100);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("music id == ");
                    sb.append(musicPanel.getMusicId());
                    sb.append(" ;; onSuccessed");
                    C0AZG.LIZ("RealTimeChorusOperateView", StringBuilderCache.release(sb));
                    RTChorusJoinChorusMonitor joinChorusMonitor = this.LIZ.getJoinChorusMonitor();
                    if (joinChorusMonitor != null) {
                        joinChorusMonitor.LIZJ(System.currentTimeMillis(), "music_download_time");
                    }
                    RealTimeChorusOperateView realTimeChorusOperateView = this.LIZ;
                    realTimeChorusOperateView.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("joinChorus ;; curPlayingMusic title == ");
                    sb2.append(musicPanel.getTitle());
                    C0AZG.LIZ("RealTimeChorusOperateView", StringBuilderCache.release(sb2));
                    C648770PQa c648770PQa = C311420C2n.c;
                    ALambdaS488S0200000_15 aLambdaS488S0200000_15 = new ALambdaS488S0200000_15(realTimeChorusOperateView, musicPanel, 116);
                    ALambdaS488S0200000_15 aLambdaS488S0200000_152 = new ALambdaS488S0200000_15(realTimeChorusOperateView, musicPanel, 117);
                    c648770PQa.getClass();
                    C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
                    if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                        value.s4(musicPanel, aLambdaS488S0200000_15, aLambdaS488S0200000_152);
                    }
                    C0PQL.LIZIZ(musicPanel, true);
                }
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4099, this);
        this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dk3);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dk2);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dk4);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dk5);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dkj);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dku);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dkv);
        RealtimeChorusProgressImageView realtimeChorusProgressImageView = (RealtimeChorusProgressImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dkm);
        this.k = realtimeChorusProgressImageView;
        if (realtimeChorusProgressImageView != null) {
            HSImageView hSImageView = new HSImageView(realtimeChorusProgressImageView.getContext());
            realtimeChorusProgressImageView.c = hSImageView;
            realtimeChorusProgressImageView.addView(hSImageView, new FrameLayout.LayoutParams(-1, -1, 17));
            Context context2 = realtimeChorusProgressImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C04FF c04ff = new C04FF(context2);
            realtimeChorusProgressImageView.a = c04ff;
            realtimeChorusProgressImageView.addView(c04ff, new FrameLayout.LayoutParams(-1, -1, 17));
            HSImageView hSImageView2 = new HSImageView(realtimeChorusProgressImageView.getContext());
            hSImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            realtimeChorusProgressImageView.e = hSImageView2;
            realtimeChorusProgressImageView.addView(hSImageView2, new FrameLayout.LayoutParams(C1621630sBy.LIZJ(165.0f), C1621630sBy.LIZJ(68.0f), 17));
            HSImageView hSImageView3 = realtimeChorusProgressImageView.e;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(8);
            }
            TextView textView = new TextView(realtimeChorusProgressImageView.getContext());
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2E2929"));
            textView.setTextSize(12.0f);
            textView.setGravity(17);
            textView.setText(R.string.__res_0x7f11acb3);
            realtimeChorusProgressImageView.b = textView;
            realtimeChorusProgressImageView.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (!C270760AcZ.LJIIIIZZ()) {
            FrameLayout frameLayout = this.l;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout2 = this.l;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
        }
        RealtimeChorusProgressImageView realtimeChorusProgressImageView2 = this.k;
        if (realtimeChorusProgressImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realtimeChorusProgressImageView2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 695)));
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 619)));
        }
        ConstraintLayout constraintLayout = this.f;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 620)));
        }
        FrameLayout frameLayout3 = this.l;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 696)));
        }
    }
}
