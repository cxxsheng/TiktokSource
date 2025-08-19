package X;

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
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0zIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895010zIu extends AbstractC1895050zIy {
    public InterfaceC1891990zE2 LIZLLL;
    public HSImageView LJ;
    public HSImageView LJFF;
    public HSImageView LJI;
    public String LJII;
    public String LJIIIIZZ;
    public ITalkRoomDynamicEmojiFlex LJIIIZ;
    public Animator LJIIJ;
    public final CompositeDisposable LJIIJJI;
    public C1895160zJ9 LJIIL;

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
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC671790QGo
    public final void recycle() {
        LJIILLIIL(false);
        this.LIZJ.clear();
        HSImageView hSImageView = this.LJFF;
        if (hSImageView != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView, new Runnable() { // from class: X.0zIz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView2 = this.a.LJFF;
                    if (hSImageView2 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView2)) != null) {
                        C1895010zIu c1895010zIu = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895010zIu.LJFF);
                        HSImageView hSImageView3 = c1895010zIu.LJFF;
                        Intrinsics.checkNotNull(hSImageView3);
                        C1895140zJ7.LIZJ(hSImageView3);
                    }
                }
            }, 100L);
        }
        HSImageView hSImageView2 = this.LJ;
        if (hSImageView2 != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView2, new Runnable() { // from class: X.0zJ0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView3 = this.a.LJ;
                    if (hSImageView3 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView3)) != null) {
                        C1895010zIu c1895010zIu = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895010zIu.LJ);
                        HSImageView hSImageView4 = c1895010zIu.LJ;
                        Intrinsics.checkNotNull(hSImageView4);
                        C1895140zJ7.LIZJ(hSImageView4);
                    }
                }
            }, 100L);
        }
        HSImageView hSImageView3 = this.LJI;
        if (hSImageView3 != null) {
            TimonTransmit.android_view_View_postDelayed(hSImageView3, new Runnable() { // from class: X.0zJ1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroupLJIILLIIL;
                    HSImageView hSImageView4 = this.a.LJI;
                    if (hSImageView4 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(hSImageView4)) != null) {
                        C1895010zIu c1895010zIu = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, c1895010zIu.LJI);
                        HSImageView hSImageView5 = c1895010zIu.LJI;
                        Intrinsics.checkNotNull(hSImageView5);
                        C1895140zJ7.LIZJ(hSImageView5);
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
        C1895160zJ9 c1895160zJ9 = this.LJIIL;
        if (c1895160zJ9 != null && (iTalkRoomDynamicEmojiFlex = c1895160zJ9.LIZ) != null && (iTalkRoomInteractEmojiInteractEmoji = iTalkRoomDynamicEmojiFlex.interactEmoji()) != null) {
            receiverEmoji = iTalkRoomInteractEmojiInteractEmoji.getReceiverEmoji();
        } else {
            receiverEmoji = null;
        }
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        C1895160zJ9 c1895160zJ92 = this.LJIIL;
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
            sb.append("InteractAnimation.InteractEmojiAnimationTask");
            sb.append(this.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("won't play receiver animation for ");
            sb2.append(receiverEmoji);
            sb2.append(" invalid");
            ALogger.e(strRelease, StringBuilderCache.release(sb2));
            LJI(this);
            LJIILLIIL(true);
            return;
        }
        if (iFe > 0) {
            InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE22);
            if (!interfaceC1891990zE22.M2(iFe)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("InteractAnimation.InteractEmojiAnimationTask");
                sb3.append(this.LIZ);
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("won't play receiver animation for seat ");
                sb4.append(iFe);
                sb4.append(" invalid");
                ALogger.e(strRelease2, StringBuilderCache.release(sb4));
                LJI(this);
                LJIILLIIL(true);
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
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zIs
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("InteractAnimation.InteractEmojiAnimationTask");
                sb5.append(this.LIZ.LIZ);
                String strRelease3 = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("receiver emoji load failed ");
                sb6.append(th);
                ALogger.e(strRelease3, StringBuilderCache.release(sb6));
                C1895010zIu c1895010zIu = this.LIZ;
                c1895010zIu.LJI(c1895010zIu);
                c1895010zIu.LJIILLIIL(false);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (animatable instanceof AnimatedDrawable2) {
                    final C1895010zIu c1895010zIu = this.LIZ;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0zIr
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("InteractAnimation.InteractEmojiAnimationTask");
                            sb5.append(c1895010zIu.LIZ);
                            ALogger.i(StringBuilderCache.release(sb5), "receiver animation stop");
                            HSImageView hSImageView4 = c1895010zIu.LJI;
                            Intrinsics.checkNotNull(hSImageView4);
                            UtilityKotlinExtentionsKt.LJIJI(hSImageView4);
                            c1895010zIu.LJIIIZ();
                            C1895010zIu c1895010zIu2 = c1895010zIu;
                            c1895010zIu2.LJI(c1895010zIu2);
                            c1895010zIu2.LJIILLIIL(false);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0380  */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, com.bytedance.android.live.liveinteract.utils.EPointF] */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, com.bytedance.android.live.liveinteract.utils.EPointF] */
    @Override // X.InterfaceC671790QGo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startAnimation() {
        /*
            Method dump skipped, instructions count: 1043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1895010zIu.startAnimation():void");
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

    public final void LJIILLIIL(boolean z) {
        Animator animator;
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex;
        String emojiSoundUrl;
        C1895160zJ9 c1895160zJ9 = this.LJIIL;
        if (c1895160zJ9 != null && (iTalkRoomDynamicEmojiFlex = c1895160zJ9.LIZ) != null && (emojiSoundUrl = iTalkRoomDynamicEmojiFlex.getEmojiSoundUrl()) != null && z) {
            RxBus.LIZJ().LIZ(new C668530Q4a(this.LIZ, emojiSoundUrl, z));
        }
        if (this.LJIIL == null) {
            return;
        }
        this.LJIIL = null;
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
        this.LJIIJJI.dispose();
        LJIILJJIL(0);
        HSImageView hSImageView4 = this.LJ;
        if (hSImageView4 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView4);
        }
        HSImageView hSImageView5 = this.LJFF;
        if (hSImageView5 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView5);
        }
        HSImageView hSImageView6 = this.LJI;
        if (hSImageView6 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView6);
        }
        Animator animator2 = this.LJIIJ;
        if (animator2 != null && animator2.isRunning() && (animator = this.LJIIJ) != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1895010zIu(String taskID, int i) {
        super(taskID, i);
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIJJI = new CompositeDisposable();
    }

    public final void LJIIJJI(HSImageView hSImageView, EPointF ePointF) {
        hSImageView.setX(((PointF) ePointF).x - (hSImageView.getLayoutParams().width / 2));
        hSImageView.setY(((PointF) ePointF).y - (hSImageView.getLayoutParams().height / 2));
    }

    public final void LJIILL(final IInteractEmojiAnim iInteractEmojiAnim, final EPointF ePointF, final EPointF ePointF2, final EPointF ePointF3, final int i) {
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
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zIn
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InteractAnimation.InteractEmojiAnimationTask");
                sb.append(this.LIZ.LIZ);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("path emoji load failed ");
                sb2.append(th);
                ALogger.e(strRelease, StringBuilderCache.release(sb2));
                C1895010zIu c1895010zIu = this.LIZ;
                c1895010zIu.LJI(c1895010zIu);
                c1895010zIu.LJIILLIIL(false);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (animatable instanceof AnimatedDrawable2) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    this.LIZ.LJIIL(animatedDrawable2, iInteractEmojiAnim.getDuration(), ePointF, ePointF2, ePointF3, i);
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0yld
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i2) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            if (i2 >= drawable.getFrameCount() - 1) {
                                drawable.stop();
                            }
                        }
                    });
                    return;
                }
                this.LIZ.LJIIL(null, iInteractEmojiAnim.getDuration(), ePointF, ePointF2, ePointF3, i);
            }
        });
        hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public final void LJIIL(final AnimatedDrawable2 animatedDrawable2, long j, final EPointF ePointF, final EPointF ePointF2, EPointF ePointF3, final int i) {
        long j2 = j;
        if (this.LIZLLL == null || this.LJ == null) {
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InterfaceC1891990zE2 interfaceC1891990zE2 = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        booleanRef.element = interfaceC1891990zE2.md();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C662650PsC(ePointF3), ePointF, ePointF2);
        if (j2 <= 0) {
            j2 = 1200;
        }
        valueAnimatorOfObject.setDuration(j2);
        valueAnimatorOfObject.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS7S0401000_37(this, i, ePointF, ePointF2, booleanRef, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0zIo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.LJIIL == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InteractAnimation.InteractEmojiAnimationTask");
                    sb.append(this.LIZ);
                    ALogger.i(StringBuilderCache.release(sb), "path animation end since emoji cleared");
                    return;
                }
                AnimatedDrawable2 animatedDrawable22 = animatedDrawable2;
                if (animatedDrawable22 != null) {
                    animatedDrawable22.stop();
                }
                HSImageView hSImageView = this.LJ;
                Intrinsics.checkNotNull(hSImageView);
                UtilityKotlinExtentionsKt.LJIJJ(hSImageView);
                C1895010zIu c1895010zIu = this;
                C1895160zJ9 c1895160zJ9 = c1895010zIu.LJIIL;
                if (c1895160zJ9 != null && c1895160zJ9.LIZLLL) {
                    return;
                }
                c1895010zIu.LJII();
                this.LJIILIIL();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatedDrawable2 animatedDrawable22 = animatedDrawable2;
                if (animatedDrawable22 != null) {
                    animatedDrawable22.start();
                }
                InterfaceC1891990zE2 interfaceC1891990zE22 = this.LIZLLL;
                if (interfaceC1891990zE22 == null) {
                    return;
                }
                Intrinsics.checkNotNull(interfaceC1891990zE22);
                EPointF ePointF4 = ePointF;
                boolean zJ5 = interfaceC1891990zE22.j5(ePointF4, ePointF4, ePointF2);
                if (!zJ5) {
                    C1895010zIu c1895010zIu = this;
                    HSImageView hSImageView = c1895010zIu.LJ;
                    if (hSImageView != null) {
                        Intrinsics.checkNotNull(hSImageView);
                        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                        layoutParams.width = 1;
                        layoutParams.height = 1;
                        HSImageView hSImageView2 = c1895010zIu.LJ;
                        Intrinsics.checkNotNull(hSImageView2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams);
                    }
                } else {
                    this.LJIILJJIL(i);
                }
                C1895160zJ9 c1895160zJ9 = this.LJIIL;
                if (c1895160zJ9 != null) {
                    c1895160zJ9.LIZJ = zJ5;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InteractAnimation.InteractEmojiAnimationTask");
                sb.append(this.LIZ);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("path emoji showWhenStart=");
                sb2.append(zJ5);
                ALogger.i(strRelease, StringBuilderCache.release(sb2));
            }
        });
        this.LJIIJ = valueAnimatorOfObject;
        valueAnimatorOfObject.start();
    }
}
