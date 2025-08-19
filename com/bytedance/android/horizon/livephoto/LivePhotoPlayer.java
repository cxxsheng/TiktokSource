package com.bytedance.android.horizon.livephoto;

import X.AbstractC1663650tHk;
import X.C13ZW;
import X.C1662670tGA;
import X.C1662700tGD;
import X.C1662720tGF;
import X.C1662750tGI;
import X.C1663480tHT;
import X.C1663550tHa;
import X.C1663570tHc;
import X.C1663580tHd;
import X.C1663680tHn;
import X.C1663760tHv;
import X.C1663770tHw;
import X.C1663810tI0;
import X.C1663870tI6;
import X.C1663880tI7;
import X.C1663890tI8;
import X.C1663900tI9;
import X.C1664120tIV;
import X.InterfaceC1662150tFK;
import X.InterfaceC1662690tGC;
import X.InterfaceC1662740tGH;
import X.InterfaceC1663670tHm;
import X.InterfaceC20076613aD;
import X.InterfaceC20181013r3;
import Y.AObserverS263S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.livephoto.LivePhotoPlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LivePhotoPlayer implements InterfaceC1662690tGC {
    public FrameLayout LIZ;
    public SmartImageView LIZIZ;
    public final C1663550tHa LIZJ;
    public InterfaceC1663670tHm LIZLLL;
    public final long LJ;
    public long LJFF;
    public long LJI;
    public final Lazy LJII;
    public AnimatorSet LJIIIIZZ;
    public AbstractC1663650tHk LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final AObserverS263S0100000_33 LJIILIIL;
    public final C1663580tHd LJIILJJIL;
    public final Lazy LJIILL;
    public final C1663480tHT LJIILLIIL;

    public final InterfaceC1662150tFK LJ() {
        return (InterfaceC1662150tFK) this.LJIIL.getValue();
    }

    public final C1662670tGA LJFF() {
        return (C1662670tGA) this.LJIIJJI.getValue();
    }

    @Override // X.InterfaceC1662690tGC
    public final String getSourceId() {
        String strLJIL;
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ == null || (strLJIL = interfaceC1662150tFKLJ.LJIL()) == null) {
            return "";
        }
        return strLJIL;
    }

    @Override // X.InterfaceC1662690tGC
    public final boolean isPaused() {
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null && interfaceC1662150tFKLJ.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662690tGC
    public final boolean isPlaying() {
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null && interfaceC1662150tFKLJ.isPlaying()) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        C1662750tGI c1662750tGILIZ;
        InterfaceC1663670tHm interfaceC1663670tHm = this.LIZLLL;
        if (interfaceC1663670tHm != null && (c1662750tGILIZ = interfaceC1663670tHm.LIZ()) != null && !c1662750tGILIZ.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662690tGC
    public final long duration() {
        InterfaceC20076613aD videoModel;
        InterfaceC1663670tHm interfaceC1663670tHm = this.LIZLLL;
        if (interfaceC1663670tHm != null && (videoModel = interfaceC1663670tHm.getVideoModel()) != null) {
            return videoModel.getDuration();
        }
        return 0L;
    }

    public final void LJII() {
        InterfaceC20076613aD videoModel;
        String key;
        InterfaceC1663670tHm interfaceC1663670tHm = this.LIZLLL;
        if (interfaceC1663670tHm != null && (videoModel = interfaceC1663670tHm.getVideoModel()) != null && (key = videoModel.getKey()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeObserver ");
            sb.append(key);
            LJI(StringBuilderCache.release(sb));
            InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
            if (interfaceC1662150tFKLJ != null) {
                interfaceC1662150tFKLJ.LJIJJLI(key, this.LJIILIIL);
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJ2 = LJ();
            if (interfaceC1662150tFKLJ2 != null) {
                interfaceC1662150tFKLJ2.removeIPlayListener(this.LJIILJJIL);
            }
        }
    }

    @Override // X.InterfaceC1662690tGC
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause cur=");
        sb.append(this.LJIIIZ);
        sb.append(" source=");
        sb.append(getSourceId());
        LJI(StringBuilderCache.release(sb));
        AbstractC1663650tHk abstractC1663650tHk = this.LJIIIZ;
        if (abstractC1663650tHk instanceof C1663870tI6) {
            LJIIIIZZ(C1663890tI8.LIZ);
        } else if (abstractC1663650tHk instanceof C1663570tHc) {
            LJIIIIZZ(C1663900tI9.LIZ);
        }
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null) {
            interfaceC1662150tFKLJ.pause();
        }
    }

    @Override // X.InterfaceC1662690tGC
    public final void resume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume cur=");
        sb.append(this.LJIIIZ);
        sb.append(" source=");
        sb.append(getSourceId());
        sb.append(" remain=");
        sb.append(this.LJI);
        LJI(StringBuilderCache.release(sb));
        AbstractC1663650tHk abstractC1663650tHk = this.LJIIIZ;
        if (Intrinsics.areEqual(abstractC1663650tHk, C1663890tI8.LIZ)) {
            LJIIIIZZ(C1663870tI6.LIZ);
            return;
        }
        if (Intrinsics.areEqual(abstractC1663650tHk, C1663900tI9.LIZ)) {
            LJIIIIZZ(new C1663570tHc("play resume"));
            return;
        }
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ == null) {
            return;
        }
        interfaceC1662150tFKLJ.resume();
    }

    @Override // X.InterfaceC1662690tGC
    public final void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop source=");
        sb.append(getSourceId());
        LJI(StringBuilderCache.release(sb));
        FrameLayout frameLayout = this.LIZ;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerView");
        }
        frameLayout.setAlpha(0.0f);
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null) {
            interfaceC1662150tFKLJ.stop();
        }
        InterfaceC1662150tFK interfaceC1662150tFKLJ2 = LJ();
        if (interfaceC1662150tFKLJ2 != null) {
            interfaceC1662150tFKLJ2.LJIIIZ((C1663680tHn) this.LJII.getValue());
        }
        LJIIIIZZ(C1663880tI7.LIZ);
    }

    @Override // X.InterfaceC1662740tGH
    public final void unbind() {
        LJII();
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null) {
            interfaceC1662150tFKLJ.LJIIIZ((C1663680tHn) this.LJII.getValue());
        }
        this.LIZLLL = null;
        this.LJIIIIZZ = null;
        this.LJIILL.getValue().getClass();
        FrameLayout frameLayout = this.LIZ;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerView");
        }
        frameLayout.setAlpha(0.0f);
        SmartImageView smartImageView = this.LIZIZ;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("livePhotoImage");
        }
        smartImageView.setImageBitmap(null);
        SmartImageView smartImageView2 = this.LIZIZ;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("livePhotoImage");
        }
        smartImageView2.setPlaceholderImage((Drawable) null);
        LJIIIIZZ(C1663880tI7.LIZ);
        Iterator it = ((ArrayList) this.LIZJ.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1662740tGH) it.next()).unbind();
        }
    }

    @Override // X.InterfaceC1662690tGC
    public final void LIZIZ(C1662720tGF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null) {
            interfaceC1662150tFKLJ.addIPlayListener(listener);
        }
    }

    @Override // X.InterfaceC1662690tGC
    public final void seek(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek cur=");
        sb.append(this.LJIIIZ);
        LJI(StringBuilderCache.release(sb));
        InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
        if (interfaceC1662150tFKLJ != null) {
            interfaceC1662150tFKLJ.seek(f);
        }
    }

    public final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host=");
        sb.append(((C1663680tHn) this.LJII.getValue()).a.hashCode());
        sb.append(' ');
        sb.append(msg);
        c1664120tIV.LIZJ("LivePhotoPlayer", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0tHd] */
    public LivePhotoPlayer(C1663480tHT context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIILLIIL = context;
        C1663550tHa c1663550tHa = context.LIZ;
        this.LIZJ = c1663550tHa;
        long j = c1663550tHa.LIZJ;
        this.LJ = j;
        this.LJI = j;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 16));
        this.LJIIIZ = C1663880tI7.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePhotoPlayer_<init>_handler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 18));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 17));
        this.LJIILIIL = new AObserverS263S0100000_33(this, 14);
        this.LJIILJJIL = new InterfaceC20181013r3() { // from class: X.0tHd
            @Override // X.InterfaceC20181013r3
            public final void LLILZIL() {
            }

            @Override // X.InterfaceC20181013r3
            public final void onBufferedPercent(String str, long j2, int i) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onBufferedTimeMs(String str, long j2) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onBuffering(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onCompleteLoaded(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onDecoderBuffering(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPausePlay(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayCompleted(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayCompleted(String str, int i) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayCompletedFirstTime(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayFailed(String str, MediaError mediaError) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayPause(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayPrepare(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayProgressChange(String str, long j2, long j3) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayRelease(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayStop(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlayStop(String str, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPreRenderReady(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPreparePlay(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onResumePlay(String str) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onRetryOnError(String str, MediaError mediaError) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onSeekEnd(String str, boolean z) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onSeekStart(String str, int i, float f) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onVideoSizeChanged(String str, int i, int i2) {
            }

            @Override // X.InterfaceC20181013r3
            public final void onPlaying(String str) {
                Object objCreateFailure;
                if (Intrinsics.areEqual(str, this.a.getSourceId())) {
                    LivePhotoPlayer livePhotoPlayer = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlaying, sourceId=");
                    sb.append(str);
                    sb.append(", currentState=");
                    sb.append(this.a.LJIIIZ);
                    livePhotoPlayer.LJI(StringBuilderCache.release(sb));
                    final LivePhotoPlayer livePhotoPlayer2 = this.a;
                    if (livePhotoPlayer2.LJIIIZ instanceof C1663570tHc) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("animToShowVideo source=");
                        sb2.append(livePhotoPlayer2.getSourceId());
                        livePhotoPlayer2.LJI(StringBuilderCache.release(sb2));
                        AnimatorSet animatorSet = livePhotoPlayer2.LJIIIIZZ;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        try {
                            FrameLayout frameLayout = livePhotoPlayer2.LIZ;
                            if (frameLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("playerView");
                            }
                            objCreateFailure = frameLayout.getChildAt(0);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.hor.liv219.LivePhotoPlayer", "animToShowVideo", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        final View view = (View) objCreateFailure;
                        if (view != null) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 1.0f);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, livePhotoPlayer2.LIZJ.LIZLLL);
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, livePhotoPlayer2.LIZJ.LIZLLL);
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.setDuration(livePhotoPlayer2.LIZJ.LJ);
                            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0tHl
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                    livePhotoPlayer2.LJIIIZ(view, true);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    livePhotoPlayer2.LJIIIZ(view, true);
                                }
                            });
                            animatorSet2.start();
                            livePhotoPlayer2.LJIIIIZZ = animatorSet2;
                        }
                    }
                }
            }

            @Override // X.InterfaceC20181013r3
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                if (Intrinsics.areEqual(str, this.a.getSourceId())) {
                    LivePhotoPlayer livePhotoPlayer = this.a;
                    if (livePhotoPlayer.LJIIIZ instanceof C1663570tHc) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onRenderFirstFrame, sourceId=");
                        sb.append(str);
                        livePhotoPlayer.LJI(StringBuilderCache.release(sb));
                        C1662670tGA.bl1(this.a.LJFF(), Unit.INSTANCE);
                    }
                }
            }

            @Override // X.InterfaceC20181013r3
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                C1036660cyT.onPlayerInternalEvent(this, str, i, jSONObject);
            }
        };
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 14));
        View viewInflate = LayoutInflater.from(context.LIZIZ.getContext()).inflate(R.layout.__res_0x7f0d15c8, context.LIZIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.live_photo_player)");
        this.LIZ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o9q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.id.live_photo_image)");
        this.LIZIZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // X.InterfaceC1662690tGC
    public final void LIZ(int i) {
        InterfaceC20076613aD videoModel;
        InterfaceC1663670tHm interfaceC1663670tHm = this.LIZLLL;
        if (interfaceC1663670tHm != null && (videoModel = interfaceC1663670tHm.getVideoModel()) != null && LJ() != null) {
            this.LIZJ.getClass();
            FrameLayout frameLayout = this.LIZ;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerView");
            }
            frameLayout.setAlpha(1.0f);
            LJIIIIZZ(new C1663570tHc("play by hand"));
            if (isPaused() && TextUtils.equals(getSourceId(), videoModel.getKey())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play, resume play: source=");
                sb.append(getSourceId());
                LJI(StringBuilderCache.release(sb));
                InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
                if (interfaceC1662150tFKLJ != null) {
                    interfaceC1662150tFKLJ.resume();
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("play, startTimeMs=");
            sb2.append(i);
            sb2.append(" key=");
            sb2.append(videoModel.getKey());
            LJI(StringBuilderCache.release(sb2));
            C13ZW c13zwLJ = videoModel.LJ();
            if (c13zwLJ != null) {
                c13zwLJ.LJIILL = i;
                c13zwLJ.LIZIZ = LIZLLL();
                c13zwLJ.LJJ = "LivePhoto";
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJ2 = LJ();
            if (interfaceC1662150tFKLJ2 != null) {
                interfaceC1662150tFKLJ2.LJJI((C1663680tHn) this.LJII.getValue());
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJ3 = LJ();
            if (interfaceC1662150tFKLJ3 != null) {
                interfaceC1662150tFKLJ3.LIZ(videoModel);
            }
            C1662670tGA.cl1(LJFF(), Unit.INSTANCE);
            return;
        }
        C1662670tGA.al1(LJFF(), null);
        LJI("play failed, playRequest or playerManager is null");
    }

    @Override // X.InterfaceC1662740tGH
    public final void LIZJ(C1662700tGD model) {
        Object imageModel;
        InterfaceC20076613aD videoModel;
        String key;
        Intrinsics.checkNotNullParameter(model, "model");
        LJII();
        this.LIZLLL = model;
        this.LIZJ.getClass();
        InterfaceC1663670tHm interfaceC1663670tHm = this.LIZLLL;
        if (interfaceC1663670tHm != null) {
            imageModel = interfaceC1663670tHm.getImageModel();
        } else {
            imageModel = null;
        }
        if (imageModel == null) {
            LJI("loadImage fail: url is null");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadImage: ");
            sb.append(imageModel);
            LJI(StringBuilderCache.release(sb));
            C1663810tI0 c1663810tI0 = new C1663810tI0();
            Context context = this.LJIILLIIL.LIZIZ.getContext();
            C1663770tHw c1663770tHw = c1663810tI0.LIZ;
            c1663770tHw.LIZ = context;
            c1663770tHw.LIZIZ = imageModel;
            c1663770tHw.LJ = ScaleType.FIT_CENTER;
            SmartImageView smartImageView = this.LIZIZ;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livePhotoImage");
            }
            c1663810tI0.LIZ.LIZJ = smartImageView;
            c1663810tI0.LIZ.LJI = (DummyImageDisplayListener) this.LJIILL.getValue();
            c1663810tI0.LIZ(this.LIZJ.LJI);
            C1663770tHw c1663770tHw2 = c1663810tI0.LIZ;
            c1663770tHw2.LJIIIIZZ = 0;
            C1663760tHv.LIZIZ(c1663770tHw2);
        }
        InterfaceC1663670tHm interfaceC1663670tHm2 = this.LIZLLL;
        if (interfaceC1663670tHm2 != null && (videoModel = interfaceC1663670tHm2.getVideoModel()) != null && (key = videoModel.getKey()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addObserver ");
            sb2.append(key);
            LJI(StringBuilderCache.release(sb2));
            InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
            if (interfaceC1662150tFKLJ != null) {
                interfaceC1662150tFKLJ.LJIILLIIL(key, this.LJIILIIL);
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJ2 = LJ();
            if (interfaceC1662150tFKLJ2 != null) {
                interfaceC1662150tFKLJ2.addIPlayListener(this.LJIILJJIL);
            }
        }
        if (this.LIZJ.LIZIZ) {
            LIZ(0);
        }
        Iterator it = ((ArrayList) this.LIZJ.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1662740tGH) it.next()).LIZJ(model);
        }
        LJFF().n = new ALambdaS864S0100000_33(this, 13);
    }

    public final void LJIIIIZZ(AbstractC1663650tHk abstractC1663650tHk) {
        if (!Intrinsics.areEqual(this.LJIIIZ.getClass(), abstractC1663650tHk.getClass())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePlayState cur:");
            sb.append(abstractC1663650tHk);
            sb.append(", last:");
            sb.append(this.LJIIIZ);
            LJI(StringBuilderCache.release(sb));
            this.LJIIIZ = abstractC1663650tHk;
            if (abstractC1663650tHk instanceof C1663870tI6) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showImage time");
                sb2.append(this.LJI);
                LJI(StringBuilderCache.release(sb2));
                InterfaceC1663670tHm interfaceC1663670tHm = this.LIZLLL;
                if (interfaceC1663670tHm != null) {
                    interfaceC1663670tHm.LIZ();
                }
                if (!LIZLLL()) {
                    this.LJFF = System.currentTimeMillis();
                    this.LJIIJ.postDelayed(new Runnable() { // from class: X.0tHb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LivePhotoPlayer livePhotoPlayer = this.a;
                            if (livePhotoPlayer.LJIIIZ instanceof C1663870tI6) {
                                livePhotoPlayer.LJIIIIZZ(new C1663570tHc("show image end"));
                            }
                        }
                    }, this.LJI);
                    return;
                }
                return;
            }
            if (abstractC1663650tHk instanceof C1663570tHc) {
                LIZ(0);
                return;
            }
            if (abstractC1663650tHk instanceof C1663890tI8) {
                QmiHandler.removeCallbacksAndMessages2(this.LJIIJ, null);
                long jCurrentTimeMillis = this.LJI - (System.currentTimeMillis() - this.LJFF);
                this.LJI = jCurrentTimeMillis;
                if (jCurrentTimeMillis > 0) {
                    return;
                }
                this.LJI = 0L;
                LJIIIIZZ(C1663900tI9.LIZ);
                return;
            }
            if (!(abstractC1663650tHk instanceof C1663900tI9)) {
                return;
            }
            FrameLayout frameLayout = this.LIZ;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerView");
            }
            frameLayout.setAlpha(1.0f);
            InterfaceC1662150tFK interfaceC1662150tFKLJ = LJ();
            if (interfaceC1662150tFKLJ == null) {
                return;
            }
            interfaceC1662150tFKLJ.pause();
        }
    }

    public final void LJIIIZ(View view, boolean z) {
        float f;
        float f2 = 1.0f;
        if (z) {
            f = this.LIZJ.LIZLLL;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        view.setAlpha(f2);
        view.setScaleX(f);
        view.setScaleY(f);
    }
}
