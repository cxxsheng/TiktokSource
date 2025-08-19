package X;

import Y.AConsumerS124S0100000_37;
import Y.AUListenerS7S0401000_37;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0zIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895020zIv extends AbstractC1895050zIy {
    public InterfaceC1891990zE2 LIZLLL;
    public HSImageView LJ;
    public HSImageView LJFF;
    public HSImageView LJI;
    public HSImageView LJII;
    public HSImageView LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public ITalkRoomDynamicEmojiFlex LJIIJJI;
    public Animator LJIIL;
    public final CompositeDisposable LJIILIIL;
    public C1895160zJ9 LJIILJJIL;
    public boolean LJIILL;

    @Override // X.InterfaceC671790QGo
    public final int LIZ() {
        return 1;
    }

    @Override // X.InterfaceC671790QGo
    public final long LIZIZ() {
        return -1L;
    }

    @Override // X.InterfaceC671790QGo
    public final void LIZJ() {
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC671790QGo
    public final String getToUserId() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC671790QGo
    public final void recycle() {
        LJIIZILJ(false);
        HSImageView hSImageView = this.LJFF;
        if (hSImageView != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView, new Runnable() { // from class: X.0zJ2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView2 = this.a.LJFF;
                    if (hSImageView2 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView2)) != null) {
                        C1895020zIv c1895020zIv = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895020zIv.LJFF);
                        HSImageView hSImageView3 = c1895020zIv.LJFF;
                        Intrinsics.checkNotNull(hSImageView3);
                        C1895140zJ7.LIZJ(hSImageView3);
                    }
                }
            }, 100L);
        }
        HSImageView hSImageView2 = this.LJ;
        if (hSImageView2 != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView2, new Runnable() { // from class: X.0zJ3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView3 = this.a.LJ;
                    if (hSImageView3 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView3)) != null) {
                        C1895020zIv c1895020zIv = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895020zIv.LJ);
                        HSImageView hSImageView4 = c1895020zIv.LJ;
                        Intrinsics.checkNotNull(hSImageView4);
                        C1895140zJ7.LIZJ(hSImageView4);
                    }
                }
            }, 100L);
        }
        HSImageView hSImageView3 = this.LJI;
        if (hSImageView3 != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView3, new Runnable() { // from class: X.0zJ4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView4 = this.a.LJI;
                    if (hSImageView4 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView4)) != null) {
                        C1895020zIv c1895020zIv = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895020zIv.LJI);
                        HSImageView hSImageView5 = c1895020zIv.LJI;
                        Intrinsics.checkNotNull(hSImageView5);
                        C1895140zJ7.LIZJ(hSImageView5);
                    }
                }
            }, 100L);
        }
        HSImageView hSImageView4 = this.LJII;
        if (hSImageView4 != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView4, new Runnable() { // from class: X.0zJ5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView5 = this.a.LJII;
                    if (hSImageView5 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView5)) != null) {
                        C1895020zIv c1895020zIv = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895020zIv.LJII);
                        HSImageView hSImageView6 = c1895020zIv.LJII;
                        Intrinsics.checkNotNull(hSImageView6);
                        C1895140zJ7.LIZJ(hSImageView6);
                    }
                }
            }, 100L);
        }
        HSImageView hSImageView5 = this.LJIIIIZZ;
        if (hSImageView5 != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView5, new Runnable() { // from class: X.0zJ6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView6 = this.a.LJIIIIZZ;
                    if (hSImageView6 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView6)) != null) {
                        C1895020zIv c1895020zIv = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895020zIv.LJIIIIZZ);
                        HSImageView hSImageView7 = c1895020zIv.LJIIIIZZ;
                        Intrinsics.checkNotNull(hSImageView7);
                        C1895140zJ7.LIZJ(hSImageView7);
                    }
                }
            }, 100L);
        }
    }

    public final void LJIILIIL() {
        IInteractEmojiAnim receiverEmoji;
        String str;
        boolean z;
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex;
        ITalkRoomInteractEmoji iTalkRoomInteractEmojiInteractEmoji;
        if (this.LIZLLL == null) {
            return;
        }
        C1895160zJ9 c1895160zJ9 = this.LJIILJJIL;
        if (c1895160zJ9 != null && (iTalkRoomDynamicEmojiFlex = c1895160zJ9.LIZ) != null && (iTalkRoomInteractEmojiInteractEmoji = iTalkRoomDynamicEmojiFlex.interactEmoji()) != null) {
            receiverEmoji = iTalkRoomInteractEmojiInteractEmoji.getReceiverEmoji();
        } else {
            receiverEmoji = null;
        }
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        C1895160zJ9 c1895160zJ92 = this.LJIILJJIL;
        if (c1895160zJ92 == null || (str = c1895160zJ92.LIZIZ) == null) {
            str = "";
        }
        int iFe = interfaceC1891990zE2.Fe(str);
        if (receiverEmoji != null && receiverEmoji.isValid()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("won't play receiver animation for ");
            sb.append(receiverEmoji);
            sb.append(" invalid");
            ALogger.e("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb));
            LJI(this);
            LJIIZILJ(true);
            return;
        }
        if (iFe > 0) {
            InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE22);
            if (!interfaceC1891990zE22.M2(iFe)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("won't play receiver animation for seat ");
                sb2.append(iFe);
                sb2.append(" invalid");
                ALogger.e("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb2));
                LJI(this);
                LJIIZILJ(true);
                return;
            }
        }
        LJIIJ();
        ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(-1, receiverEmoji.dynamicImage());
        HSImageView hSImageView = this.LJI;
        Intrinsics.checkNotNull(hSImageView);
        UtilityKotlinExtentionsKt.LJIL(hSImageView);
        HSImageView hSImageView2 = this.LJI;
        Intrinsics.checkNotNull(hSImageView2);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
        HSImageView hSImageView3 = this.LJI;
        Intrinsics.checkNotNull(hSImageView3);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView3.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zIt
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("receiver emoji load failed ");
                sb3.append(th);
                ALogger.e("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb3));
                C1895020zIv c1895020zIv = this.LIZ;
                c1895020zIv.LJI(c1895020zIv);
                c1895020zIv.LJIIZILJ(false);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (animatable instanceof AnimatedDrawable2) {
                    final C1895020zIv c1895020zIv = this.LIZ;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0zIq
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                            ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", "receiver animation stop");
                            HSImageView hSImageView4 = c1895020zIv.LJI;
                            Intrinsics.checkNotNull(hSImageView4);
                            UtilityKotlinExtentionsKt.LJIJI(hSImageView4);
                            c1895020zIv.LJIIIZ();
                            C1895020zIv c1895020zIv2 = c1895020zIv;
                            InterfaceC1891990zE2 interfaceC1891990zE23 = c1895020zIv2.LIZLLL;
                            if (interfaceC1891990zE23 == null) {
                                return;
                            }
                            if (c1895020zIv2.LJIILL) {
                                c1895020zIv2.LJI(c1895020zIv2);
                                c1895020zIv2.LJIIZILJ(false);
                                return;
                            }
                            Intrinsics.checkNotNull(interfaceC1891990zE23);
                            int iFe2 = interfaceC1891990zE23.Fe(c1895020zIv.LJIIIZ);
                            InterfaceC1891990zE2 interfaceC1891990zE24 = c1895020zIv.LIZLLL;
                            Intrinsics.checkNotNull(interfaceC1891990zE24);
                            c1895020zIv.LJIILL(interfaceC1891990zE24.Fe(c1895020zIv.LJIIJ), iFe2, true);
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            if (i >= drawable.getFrameCount() - 1) {
                                drawable.stop();
                            }
                        }
                    });
                }
            }
        });
        hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    @Override // X.InterfaceC671790QGo
    public final void startAnimation() {
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex;
        ITalkRoomInteractEmoji iTalkRoomInteractEmojiInteractEmoji;
        IInteractEmojiAnim receiverEmoji;
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex2;
        ITalkRoomInteractEmoji iTalkRoomInteractEmojiInteractEmoji2;
        IInteractEmojiAnim senderEmoji;
        DraweeController controller;
        ITalkRoomInteractEmoji interactEmoji;
        this.LJIILIIL.add(Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 45), 13)));
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
        if (interfaceC1891990zE2 == null || this.LJIIJJI == null) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        int iFe = interfaceC1891990zE2.Fe(this.LJIIIZ);
        InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE22);
        int iFe2 = interfaceC1891990zE22.Fe(this.LJIIJ);
        if (iFe != iFe2 && iFe >= 0 && iFe2 >= 0) {
            ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex3 = this.LJIIJJI;
            if (iTalkRoomDynamicEmojiFlex3 != null && (interactEmoji = iTalkRoomDynamicEmojiFlex3.getInteractEmoji()) != null && !interactEmoji.isValid()) {
                ALogger.e("InteractAnimation.InteractRewardEmojiAnimationTask", "invalid emoji since data invalid");
                return;
            }
            InterfaceC1891990zE2 seatInfoProvider = this.LIZLLL;
            Intrinsics.checkNotNull(seatInfoProvider);
            Intrinsics.checkNotNullParameter(seatInfoProvider, "seatInfoProvider");
            if (C1895140zJ7.LIZIZ()) {
                this.LJFF = C1895140zJ7.LIZ();
            } else {
                this.LJFF = new HSImageView(seatInfoProvider.I4().getContext());
            }
            if (C1895140zJ7.LIZIZ()) {
                this.LJ = C1895140zJ7.LIZ();
            } else {
                this.LJ = new HSImageView(seatInfoProvider.I4().getContext());
            }
            if (C1895140zJ7.LIZIZ()) {
                this.LJI = C1895140zJ7.LIZ();
            } else {
                this.LJI = new HSImageView(seatInfoProvider.I4().getContext());
            }
            if (C1895140zJ7.LIZIZ()) {
                this.LJII = C1895140zJ7.LIZ();
            } else {
                this.LJII = new HSImageView(seatInfoProvider.I4().getContext());
            }
            if (C1895140zJ7.LIZIZ()) {
                this.LJIIIIZZ = C1895140zJ7.LIZ();
            } else {
                this.LJIIIIZZ = new HSImageView(seatInfoProvider.I4().getContext());
            }
            seatInfoProvider.I4().addView(this.LJFF);
            seatInfoProvider.I4().addView(this.LJ);
            seatInfoProvider.I4().addView(this.LJI);
            seatInfoProvider.I4().addView(this.LJII);
            seatInfoProvider.I4().addView(this.LJIIIIZZ);
            InterfaceC1891990zE2 interfaceC1891990zE23 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE23);
            if (interfaceC1891990zE23.ua(this.LJIIIZ)) {
                C0Q4S.LIZIZ(iFe, true);
                InterfaceC1891990zE2 interfaceC1891990zE24 = this.LIZLLL;
                Intrinsics.checkNotNull(interfaceC1891990zE24);
                interfaceC1891990zE24.yf(this.LJIIIZ);
            }
            InterfaceC1891990zE2 interfaceC1891990zE25 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE25);
            if (interfaceC1891990zE25.ua(this.LJIIJ)) {
                C0Q4S.LIZIZ(iFe2, false);
                InterfaceC1891990zE2 interfaceC1891990zE26 = this.LIZLLL;
                Intrinsics.checkNotNull(interfaceC1891990zE26);
                interfaceC1891990zE26.yf(this.LJIIJ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play ");
            ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex4 = this.LJIIJJI;
            Intrinsics.checkNotNull(iTalkRoomDynamicEmojiFlex4);
            sb.append(iTalkRoomDynamicEmojiFlex4.getEmojiName());
            sb.append(" from{");
            sb.append(this.LJIIIZ);
            sb.append(", ");
            sb.append(iFe);
            sb.append("} to{");
            sb.append(this.LJIIJ);
            sb.append(", ");
            sb.append(iFe2);
            sb.append('}');
            ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb));
            String str = this.LJIIIZ;
            String str2 = this.LJIIJ;
            InterfaceC1891990zE2 interfaceC1891990zE27 = this.LIZLLL;
            if (interfaceC1891990zE27 != null && this.LJFF != null && this.LJIIJJI != null) {
                Intrinsics.checkNotNull(interfaceC1891990zE27);
                if (interfaceC1891990zE27.Qb(iFe2)) {
                    InterfaceC1891990zE2 interfaceC1891990zE28 = this.LIZLLL;
                    Intrinsics.checkNotNull(interfaceC1891990zE28);
                    EPointF ePointFK8 = interfaceC1891990zE28.k8(iFe, iFe2);
                    InterfaceC1891990zE2 interfaceC1891990zE29 = this.LIZLLL;
                    Intrinsics.checkNotNull(interfaceC1891990zE29);
                    EPointF ePointFOe = interfaceC1891990zE29.Oe(iFe, iFe2);
                    ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex5 = this.LJIIJJI;
                    Intrinsics.checkNotNull(iTalkRoomDynamicEmojiFlex5);
                    System.currentTimeMillis();
                    this.LJIILJJIL = new C1895160zJ9(iTalkRoomDynamicEmojiFlex5, str, str2, false);
                    InterfaceC1891990zE2 interfaceC1891990zE210 = this.LIZLLL;
                    Intrinsics.checkNotNull(interfaceC1891990zE210);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(interfaceC1891990zE210.I4(), new int[2]);
                    Intrinsics.checkNotNull(ePointFK8);
                    ((PointF) ePointFK8).x -= r8[0];
                    ((PointF) ePointFK8).y -= r8[1];
                    Intrinsics.checkNotNull(ePointFOe);
                    ((PointF) ePointFOe).x -= r8[0];
                    ((PointF) ePointFOe).y -= r8[1];
                    HSImageView hSImageView = this.LJII;
                    ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex6 = this.LJIIJJI;
                    Intrinsics.checkNotNull(iTalkRoomDynamicEmojiFlex6);
                    LJIIJJI(iFe, iTalkRoomDynamicEmojiFlex6.getEmojiCategory(), hSImageView);
                    HSImageView hSImageView2 = this.LJIIIIZZ;
                    ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex7 = this.LJIIJJI;
                    Intrinsics.checkNotNull(iTalkRoomDynamicEmojiFlex7);
                    LJIIJJI(iFe2, iTalkRoomDynamicEmojiFlex7.getEmojiCategory(), hSImageView2);
                    HSImageView hSImageView3 = this.LJII;
                    if (hSImageView3 != null) {
                        LJIIL(hSImageView3, ePointFK8);
                    }
                    HSImageView hSImageView4 = this.LJIIIIZZ;
                    if (hSImageView4 != null) {
                        LJIIL(hSImageView4, ePointFOe);
                    }
                    DraweeController controller2 = null;
                    if (this.LIZLLL != null && this.LJII != null && (iTalkRoomDynamicEmojiFlex2 = this.LJIIJJI) != null && (iTalkRoomInteractEmojiInteractEmoji2 = iTalkRoomDynamicEmojiFlex2.interactEmoji()) != null && (senderEmoji = iTalkRoomInteractEmojiInteractEmoji2.getSenderEmoji()) != null) {
                        ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(-1, senderEmoji.extraDynamicImage());
                        HSImageView hSImageView5 = this.LJII;
                        if (hSImageView5 != null) {
                            UtilityKotlinExtentionsKt.LJIL(hSImageView5);
                        }
                        HSImageView hSImageView6 = this.LJII;
                        if (hSImageView6 != null) {
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
                            HSImageView hSImageView7 = this.LJII;
                            if (hSImageView7 != null) {
                                controller = hSImageView7.getController();
                            } else {
                                controller = null;
                            }
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QH4
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFailure(String str3, Throwable th) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("sender extra emoji load failed ");
                                    sb2.append(th);
                                    ALogger.e("interact_emoji", StringBuilderCache.release(sb2));
                                }

                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                                    Intrinsics.checkNotNullParameter(id, "id");
                                    if (animatable instanceof AnimatedDrawable2) {
                                        final C1895020zIv c1895020zIv = this.LIZ;
                                        ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0QH5
                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                                ALogger.i("interact_emoji", "receiver animation stop");
                                                HSImageView hSImageView8 = c1895020zIv.LJII;
                                                if (hSImageView8 != null) {
                                                    UtilityKotlinExtentionsKt.LJIJI(hSImageView8);
                                                }
                                            }

                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                                if (i >= drawable.getFrameCount() - 1) {
                                                    drawable.stop();
                                                }
                                            }
                                        });
                                    }
                                }
                            });
                            hSImageView6.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        }
                    }
                    if (this.LIZLLL != null && this.LJIIIIZZ != null && (iTalkRoomDynamicEmojiFlex = this.LJIIJJI) != null && (iTalkRoomInteractEmojiInteractEmoji = iTalkRoomDynamicEmojiFlex.interactEmoji()) != null && (receiverEmoji = iTalkRoomInteractEmojiInteractEmoji.getReceiverEmoji()) != null) {
                        ImageRequest[] imageRequestArrLIZIZ2 = LiveImageUtils.LIZIZ(-1, receiverEmoji.extraDynamicImage());
                        HSImageView hSImageView8 = this.LJIIIIZZ;
                        if (hSImageView8 != null) {
                            UtilityKotlinExtentionsKt.LJIL(hSImageView8);
                        }
                        HSImageView hSImageView9 = this.LJIIIIZZ;
                        if (hSImageView9 != null) {
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests(imageRequestArrLIZIZ2);
                            HSImageView hSImageView10 = this.LJIIIIZZ;
                            if (hSImageView10 != null) {
                                controller2 = hSImageView10.getController();
                            }
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(controller2);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QH7
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFailure(String str3, Throwable th) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("receiver extra emoji load failed ");
                                    sb2.append(th);
                                    ALogger.e("interact_emoji", StringBuilderCache.release(sb2));
                                }

                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                                    Intrinsics.checkNotNullParameter(id, "id");
                                    if (animatable instanceof AnimatedDrawable2) {
                                        final C1895020zIv c1895020zIv = this.LIZ;
                                        ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0QH6
                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                                ALogger.i("interact_emoji", "receiver animation stop");
                                                HSImageView hSImageView11 = c1895020zIv.LJIIIIZZ;
                                                if (hSImageView11 != null) {
                                                    UtilityKotlinExtentionsKt.LJIJI(hSImageView11);
                                                }
                                            }

                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                                if (i >= drawable.getFrameCount() - 1) {
                                                    drawable.stop();
                                                }
                                            }
                                        });
                                    }
                                }
                            });
                            hSImageView9.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                        }
                    }
                    LJIILL(iFe, iFe2, false);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid emoji since from=");
        sb2.append(iFe);
        sb2.append(" to=");
        sb2.append(iFe2);
        ALogger.e("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC671790QGo
    public final void LJ(InterfaceC1891990zE2 interfaceC1891990zE2) {
        if (interfaceC1891990zE2 == null) {
            return;
        }
        this.LIZLLL = interfaceC1891990zE2;
    }

    @Override // X.InterfaceC671790QGo
    public final boolean LIZLLL(InteractAnimationController interactAnimationController) {
        Intrinsics.checkNotNullParameter(interactAnimationController, "interactAnimationController");
        if (interactAnimationController.LJIIJ(2) || interactAnimationController.LJIIJ(1) || interactAnimationController.LJIIJ(3)) {
            return false;
        }
        C0QGB.LJJJI.getClass();
        C0QGB c0qgbLIZ = C0QGC.LIZ();
        if (c0qgbLIZ != null && c0qgbLIZ.P3("")) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL(int i) {
        HSImageView hSImageView = this.LJ;
        if (hSImageView == null || this.LIZLLL == null) {
            return;
        }
        Intrinsics.checkNotNull(hSImageView);
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        layoutParams.width = interfaceC1891990zE2.p7(i);
        InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE22);
        layoutParams.height = interfaceC1891990zE22.p7(i);
        HSImageView hSImageView2 = this.LJ;
        Intrinsics.checkNotNull(hSImageView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams);
    }

    public final void LJIIZILJ(boolean z) {
        Animator animator;
        if (this.LJIILJJIL == null) {
            return;
        }
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIILJJIL = null;
        HSImageView hSImageView = this.LJ;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        HSImageView hSImageView2 = this.LJFF;
        if (hSImageView2 != null) {
            hSImageView2.setController(null);
        }
        HSImageView hSImageView3 = this.LJI;
        if (hSImageView3 != null) {
            hSImageView3.setController(null);
        }
        HSImageView hSImageView4 = this.LJII;
        if (hSImageView4 != null) {
            hSImageView4.setController(null);
        }
        HSImageView hSImageView5 = this.LJIIIIZZ;
        if (hSImageView5 != null) {
            hSImageView5.setController(null);
        }
        this.LJIILIIL.dispose();
        this.LIZJ.clear();
        HSImageView hSImageView6 = this.LJ;
        if (hSImageView6 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView6);
        }
        HSImageView hSImageView7 = this.LJFF;
        if (hSImageView7 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView7);
        }
        HSImageView hSImageView8 = this.LJI;
        if (hSImageView8 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView8);
        }
        HSImageView hSImageView9 = this.LJII;
        if (hSImageView9 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView9);
        }
        HSImageView hSImageView10 = this.LJIIIIZZ;
        if (hSImageView10 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView10);
        }
        Animator animator2 = this.LJIIL;
        if (animator2 != null && animator2.isRunning() && (animator = this.LJIIL) != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1895020zIv(String taskID, int i) {
        super(taskID, i);
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIILIIL = new CompositeDisposable();
    }

    public final void LJIIL(HSImageView hSImageView, EPointF ePointF) {
        hSImageView.setX(((PointF) ePointF).x - (hSImageView.getLayoutParams().width / 2));
        hSImageView.setY(((PointF) ePointF).y - (hSImageView.getLayoutParams().height / 2));
    }

    public final void LJIIJJI(int i, int i2, HSImageView hSImageView) {
        if (this.LIZLLL != null && hSImageView != null) {
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            if (layoutParams != null) {
                InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
                Intrinsics.checkNotNull(interfaceC1891990zE2);
                layoutParams.width = interfaceC1891990zE2.m9(i, i2);
                InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
                Intrinsics.checkNotNull(interfaceC1891990zE22);
                layoutParams.height = interfaceC1891990zE22.m9(i, i2);
            }
            if (hSImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.android.live.liveinteract.utils.EPointF] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.android.live.liveinteract.utils.EPointF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r20, int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1895020zIv.LJIILL(int, int, boolean):void");
    }

    public final void LJIILLIIL(final IInteractEmojiAnim iInteractEmojiAnim, final EPointF ePointF, final EPointF ePointF2, final EPointF ePointF3, final int i) {
        if (this.LJ == null) {
            return;
        }
        ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(-1, iInteractEmojiAnim.dynamicImage());
        LJIIIIZZ();
        HSImageView hSImageView = this.LJ;
        Intrinsics.checkNotNull(hSImageView);
        UtilityKotlinExtentionsKt.LJIL(hSImageView);
        HSImageView hSImageView2 = this.LJ;
        Intrinsics.checkNotNull(hSImageView2);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
        HSImageView hSImageView3 = this.LJ;
        Intrinsics.checkNotNull(hSImageView3);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView3.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zIm
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("path emoji load failed ");
                sb.append(th);
                ALogger.e("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb));
                C1895020zIv c1895020zIv = this.LIZ;
                c1895020zIv.LJI(c1895020zIv);
                c1895020zIv.LJIIZILJ(false);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (animatable instanceof AnimatedDrawable2) {
                    final C1895020zIv c1895020zIv = this.LIZ;
                    final AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    long duration = iInteractEmojiAnim.getDuration();
                    final EPointF ePointF4 = ePointF;
                    final EPointF ePointF5 = ePointF2;
                    EPointF ePointF6 = ePointF3;
                    final int i2 = i;
                    if (c1895020zIv.LIZLLL != null && c1895020zIv.LJ != null) {
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        InterfaceC1891990zE2 interfaceC1891990zE2 = c1895020zIv.LIZLLL;
                        Intrinsics.checkNotNull(interfaceC1891990zE2);
                        booleanRef.element = interfaceC1891990zE2.md();
                        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C662650PsC(ePointF6), ePointF4, ePointF5);
                        if (duration <= 0) {
                            duration = 1200;
                        }
                        valueAnimatorOfObject.setDuration(duration);
                        valueAnimatorOfObject.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                        valueAnimatorOfObject.addUpdateListener(new AUListenerS7S0401000_37(c1895020zIv, i2, ePointF4, ePointF5, booleanRef, 1));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0zIp
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                animatedDrawable2.start();
                                InterfaceC1891990zE2 interfaceC1891990zE22 = c1895020zIv.LIZLLL;
                                if (interfaceC1891990zE22 == null) {
                                    return;
                                }
                                Intrinsics.checkNotNull(interfaceC1891990zE22);
                                EPointF ePointF7 = ePointF4;
                                boolean zJ5 = interfaceC1891990zE22.j5(ePointF7, ePointF7, ePointF5);
                                if (!zJ5) {
                                    C1895020zIv c1895020zIv2 = c1895020zIv;
                                    HSImageView hSImageView4 = c1895020zIv2.LJ;
                                    if (hSImageView4 != null) {
                                        Intrinsics.checkNotNull(hSImageView4);
                                        ViewGroup.LayoutParams layoutParams = hSImageView4.getLayoutParams();
                                        layoutParams.width = 1;
                                        layoutParams.height = 1;
                                        HSImageView hSImageView5 = c1895020zIv2.LJ;
                                        Intrinsics.checkNotNull(hSImageView5);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView5, layoutParams);
                                    }
                                } else {
                                    c1895020zIv.LJIILJJIL(i2);
                                }
                                C1895160zJ9 c1895160zJ9 = c1895020zIv.LJIILJJIL;
                                if (c1895160zJ9 != null) {
                                    c1895160zJ9.LIZJ = zJ5;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("path emoji showWhenStart=");
                                sb.append(zJ5);
                                ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb));
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                ITalkRoomInteractEmoji iTalkRoomInteractEmojiInteractEmoji;
                                IInteractEmojiAnim receiverEmoji;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (c1895020zIv.LJIILJJIL == null) {
                                    ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", "path animation end since emoji cleared");
                                    return;
                                }
                                animatedDrawable2.stop();
                                HSImageView hSImageView4 = c1895020zIv.LJ;
                                Intrinsics.checkNotNull(hSImageView4);
                                UtilityKotlinExtentionsKt.LJIJJ(hSImageView4);
                                C1895020zIv c1895020zIv2 = c1895020zIv;
                                C1895160zJ9 c1895160zJ9 = c1895020zIv2.LJIILJJIL;
                                if (c1895160zJ9 != null && c1895160zJ9.LIZLLL) {
                                    return;
                                }
                                c1895020zIv2.LJII();
                                C1895020zIv c1895020zIv3 = c1895020zIv;
                                if (c1895020zIv3.LIZLLL == null) {
                                    return;
                                }
                                ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = c1895020zIv3.LJIIJJI;
                                if (iTalkRoomDynamicEmojiFlex != null && (iTalkRoomInteractEmojiInteractEmoji = iTalkRoomDynamicEmojiFlex.interactEmoji()) != null && (receiverEmoji = iTalkRoomInteractEmojiInteractEmoji.getReceiverEmoji()) != null && receiverEmoji.isValid()) {
                                    c1895020zIv.LJIILIIL();
                                    return;
                                }
                                C1895020zIv c1895020zIv4 = c1895020zIv;
                                if (c1895020zIv4.LJIILL) {
                                    c1895020zIv4.LJI(c1895020zIv4);
                                    c1895020zIv4.LJIIZILJ(false);
                                    return;
                                }
                                InterfaceC1891990zE2 interfaceC1891990zE22 = c1895020zIv4.LIZLLL;
                                Intrinsics.checkNotNull(interfaceC1891990zE22);
                                int iFe = interfaceC1891990zE22.Fe(c1895020zIv.LJIIIZ);
                                InterfaceC1891990zE2 interfaceC1891990zE23 = c1895020zIv.LIZLLL;
                                Intrinsics.checkNotNull(interfaceC1891990zE23);
                                c1895020zIv.LJIILL(interfaceC1891990zE23.Fe(c1895020zIv.LJIIJ), iFe, true);
                            }
                        });
                        c1895020zIv.LJIIL = valueAnimatorOfObject;
                        valueAnimatorOfObject.start();
                    }
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ylc
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i3) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            if (i3 >= drawable.getFrameCount() - 1) {
                                drawable.stop();
                            }
                        }
                    });
                }
            }
        });
        hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
