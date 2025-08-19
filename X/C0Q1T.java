package X;

import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.DynamicEmojiTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.GuestBattleSeatAnimTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.LinkSucAnimTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimTaskState;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.ThemedCompetitionSeatAnimTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.KtvSeatAnimationView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkSucAnimationView;
import com.bytedance.android.live.liveinteract.view.MicSeatSponsorView;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1T implements InterfaceC667780Q1d {
    public SeatAnimTaskState LIZ = SeatAnimTaskState.IDLE;
    public C667760Q1b LIZIZ = new C667760Q1b();

    @Override // X.InterfaceC667780Q1d
    public final void LIZ(SeatAnimTaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    public final void LIZJ(C307220BuH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.LIZIZ(event);
    }

    public final void LIZIZ(HSImageView hSImageView, MicSeatSponsorView micSeatSponsorView, HSImageView hSImageView2, LinkSucAnimationView linkSucAnimationView, final DynamicEmojiView dynamicEmojiView, HSImageView hSImageView3, final KtvSeatAnimationView ktvSeatAnimationView) {
        GuestBattleSeatAnimTask guestBattleSeatAnimTask = new GuestBattleSeatAnimTask(this, hSImageView, micSeatSponsorView);
        ThemedCompetitionSeatAnimTask themedCompetitionSeatAnimTask = new ThemedCompetitionSeatAnimTask(this, hSImageView2);
        LinkSucAnimTask linkSucAnimTask = new LinkSucAnimTask(this, linkSucAnimationView);
        DynamicEmojiTask dynamicEmojiTask = new DynamicEmojiTask(this, dynamicEmojiView, hSImageView3);
        AbstractC667770Q1c abstractC667770Q1c = new AbstractC667770Q1c(this, dynamicEmojiView) { // from class: X.0Q1S
            public final DynamicEmojiView LIZIZ;

            @Override // X.AbstractC667770Q1c
            public final void LIZIZ(C307220BuH event) {
                final HSImageView randomEmojiView;
                String strLJIIIIZZ;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C663210Pt6) {
                    DynamicEmojiView dynamicEmojiView2 = this.LIZIZ;
                    if (dynamicEmojiView2 != null && (randomEmojiView = dynamicEmojiView2.getRandomEmojiView()) != null && (strLJIIIIZZ = ((C663210Pt6) event).LIZ.LJIIIIZZ()) != null && (!TextUtils.isEmpty(strLJIIIIZZ))) {
                        randomEmojiView.setVisibility(0);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLJIIIIZZ);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Q1g
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                if (animatable instanceof AnimatedDrawable2) {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                    final HSImageView hSImageView4 = randomEmojiView;
                                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0Q1h
                                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                            hSImageView4.setVisibility(8);
                                        }
                                    });
                                    final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                                    if (animationBackend != null) {
                                        animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend) { // from class: X.0kre
                                            public final int LIZ = 1;

                                            @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                                            public final int getLoopCount() {
                                                return this.LIZ;
                                            }
                                        });
                                    }
                                }
                            }
                        });
                        randomEmojiView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        return;
                    }
                    return;
                }
                AbstractC667770Q1c abstractC667770Q1c2 = this.LIZ;
                if (abstractC667770Q1c2 == null) {
                    return;
                }
                abstractC667770Q1c2.LIZIZ(event);
            }

            {
                Intrinsics.checkNotNullParameter(this, "taskStateListener");
                this.LIZIZ = dynamicEmojiView;
            }
        };
        AbstractC667770Q1c abstractC667770Q1c2 = new AbstractC667770Q1c(this, ktvSeatAnimationView) { // from class: X.0Q1V
            public final InterfaceC667780Q1d LIZIZ;
            public final KtvSeatAnimationView LIZJ;

            @Override // X.AbstractC667770Q1c
            public final void LIZIZ(C307220BuH event) {
                KtvSeatAnimationView ktvSeatAnimationView2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C663220Pt7) {
                    if (((C663220Pt7) event).LIZ) {
                        this.LIZIZ.LIZ(SeatAnimTaskState.KTV_SINGER_ANIMA);
                        KtvSeatAnimationView ktvSeatAnimationView3 = this.LIZJ;
                        if ((ktvSeatAnimationView3 != null && ktvSeatAnimationView3.getVisibility() == 0) || (ktvSeatAnimationView2 = this.LIZJ) == null) {
                            return;
                        }
                        ktvSeatAnimationView2.setVisibility(0);
                        return;
                    }
                    KtvSeatAnimationView ktvSeatAnimationView4 = this.LIZJ;
                    if (ktvSeatAnimationView4 != null) {
                        ktvSeatAnimationView4.setVisibility(8);
                    }
                    this.LIZIZ.LIZ(SeatAnimTaskState.IDLE);
                    return;
                }
                AbstractC667770Q1c abstractC667770Q1c3 = this.LIZ;
                if (abstractC667770Q1c3 == null) {
                    return;
                }
                abstractC667770Q1c3.LIZIZ(event);
            }

            {
                Intrinsics.checkNotNullParameter(this, "taskStateListener");
                this.LIZIZ = this;
                this.LIZJ = ktvSeatAnimationView;
            }
        };
        C667760Q1b c667760Q1b = this.LIZIZ;
        c667760Q1b.LIZLLL(guestBattleSeatAnimTask);
        c667760Q1b.LIZLLL(themedCompetitionSeatAnimTask);
        c667760Q1b.LIZLLL(linkSucAnimTask);
        c667760Q1b.LIZLLL(dynamicEmojiTask);
        c667760Q1b.LIZLLL(abstractC667770Q1c2);
        c667760Q1b.LIZLLL(abstractC667770Q1c);
    }
}
