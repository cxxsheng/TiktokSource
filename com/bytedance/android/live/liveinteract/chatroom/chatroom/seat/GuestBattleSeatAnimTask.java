package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat;

import X.AbstractC667770Q1c;
import X.C307220BuH;
import X.C665310PwU;
import X.C902903Ya;
import X.InterfaceC663260PtB;
import X.InterfaceC667780Q1d;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.animation.Animation;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.GuestBattleSeatAnimTask;
import com.bytedance.android.live.liveinteract.view.MicSeatSponsorView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class GuestBattleSeatAnimTask extends AbstractC667770Q1c {
    public final InterfaceC667780Q1d LIZIZ;
    public final HSImageView LIZJ;
    public final MicSeatSponsorView LIZLLL;
    public C665310PwU LJ;
    public InterfaceC663260PtB LJFF;

    @Override // X.AbstractC667770Q1c
    public final void LIZIZ(C307220BuH event) {
        String str;
        Function0<Unit> function0;
        Animation animation;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C665310PwU) {
            C665310PwU c665310PwU = (C665310PwU) event;
            if (c665310PwU.LJII) {
                HSImageView hSImageView = this.LIZJ;
                if (hSImageView != null && (animation = hSImageView.getAnimation()) != null) {
                    animation.cancel();
                }
                HSImageView hSImageView2 = this.LIZJ;
                if (hSImageView2 != null) {
                    hSImageView2.setVisibility(8);
                }
                MicSeatSponsorView micSeatSponsorView = this.LIZLLL;
                if (micSeatSponsorView != null) {
                    micSeatSponsorView.setVisibility(8);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#GuestBattleDebug# [cancelGuestBattleSeatAnimation] last ");
                sb.append(this.LJ);
                ALogger.e("GuestBattleSeatAnimTask", StringBuilderCache.release(sb), new Throwable());
                C665310PwU c665310PwU2 = this.LJ;
                if (c665310PwU2 != null && (function0 = c665310PwU2.LJI) != null) {
                    function0.invoke();
                }
                this.LJ = null;
                return;
            }
            InterfaceC663260PtB interfaceC663260PtB = this.LJFF;
            if (interfaceC663260PtB != null) {
                interfaceC663260PtB.LIZ(event);
            }
            Uri uri = c665310PwU.LIZLLL;
            final ALambdaS540S0200000_15 aLambdaS540S0200000_15 = new ALambdaS540S0200000_15(event, this, 9);
            HSImageView hSImageView3 = this.LIZJ;
            if (hSImageView3 != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Q1U
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str2, Throwable th) {
                        super.onFailure(str2, th);
                        ALogger.e("GuestBattleSeatAnimTask", "playGuestBattleSeatAnimation.onFailure:", th);
                        Function0<Unit> function02 = aLambdaS540S0200000_15;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                        super.onFinalImageSet(str2, obj, animatable);
                        if (animatable instanceof AnimatedDrawable2) {
                            C668790Q5a.LIZ((AnimatedDrawable2) animatable, new ALambdaS540S0200000_15((Function0) aLambdaS540S0200000_15, (Function0<Unit>) this, (GuestBattleSeatAnimTask) 10));
                        }
                    }
                });
                hSImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
            HSImageView hSImageView4 = this.LIZJ;
            if (hSImageView4 != null) {
                hSImageView4.setVisibility(0);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#GuestBattleDebug# [playGuestBattleSeatAnimation] ");
            sb2.append(this.LJ);
            ALogger.d("GuestBattleSeatAnimTask", StringBuilderCache.release(sb2));
            if (this.LIZLLL != null && (str = c665310PwU.LJ) != null && str.length() != 0) {
                this.LIZLLL.setVisibility(0);
                MicSeatSponsorView micSeatSponsorView2 = this.LIZLLL;
                String str2 = c665310PwU.LJ;
                if (str2 == null) {
                    str2 = "";
                }
                micSeatSponsorView2.LIZ(str2, c665310PwU.LJFF);
                AnimatorSet animatorSet = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                objectAnimatorOfFloat.setDuration(300L);
                arrayList.add(objectAnimatorOfFloat);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 1.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                objectAnimatorOfFloat2.setDuration(2400L);
                arrayList.add(objectAnimatorOfFloat2);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 1.0f, 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                objectAnimatorOfFloat3.setDuration(300L);
                C902903Ya.LIZ(objectAnimatorOfFloat3, new ALambdaS899S0100000_15(this, 116));
                arrayList.add(objectAnimatorOfFloat3);
                animatorSet.playSequentially(arrayList);
                animatorSet.start();
            }
            this.LJ = c665310PwU;
            this.LIZIZ.LIZ(SeatAnimTaskState.REVENUE_DRESS_ANIM);
            return;
        }
        AbstractC667770Q1c abstractC667770Q1c = this.LIZ;
        if (abstractC667770Q1c != null) {
            abstractC667770Q1c.LIZIZ(event);
        }
    }

    public GuestBattleSeatAnimTask(InterfaceC667780Q1d taskStateListener, HSImageView hSImageView, MicSeatSponsorView micSeatSponsorView) {
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        this.LIZIZ = taskStateListener;
        this.LIZJ = hSImageView;
        this.LIZLLL = micSeatSponsorView;
    }
}
