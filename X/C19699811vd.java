package X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19699811vd extends AbstractC19701411vt {
    public final int LJI;
    public Animation LJII;
    public Animation LJIIIIZZ;

    @Override // X.InterfaceC19703611wF
    public final void cancelAnimation() {
        Animation animation = this.LJII;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.LJIIIIZZ;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    public final void LIZJ() {
        CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZJ;
        InterfaceC19700111vg interfaceC19700111vgLIZJ = cardAnimationControllerPreView.LIZJ();
        if (interfaceC19700111vgLIZJ == null) {
            CardAnimationEvent cardAnimationEvent = cardAnimationControllerPreView.LJIILJJIL;
            if (cardAnimationEvent != null) {
                cardAnimationEvent.LIZJ(CardAnimationEvent.State.EVENT_END);
            }
            cardAnimationControllerPreView.LJIILIIL(true);
            return;
        }
        InterfaceC2344361Gj1 interfaceC2344361Gj1LIZLLL = cardAnimationControllerPreView.LIZLLL();
        if (interfaceC2344361Gj1LIZLLL != null) {
            interfaceC2344361Gj1LIZLLL.requestDismiss(interfaceC19700111vgLIZJ);
        }
        cardAnimationControllerPreView.LJIIJ();
        LIZIZ();
    }

    @Override // X.InterfaceC19703611wF
    public final void LIZ() {
        ScaleAnimation scaleAnimation;
        if (C19699311vY.LIZ(this.LJI, this.LJFF)) {
            if (C19650311ne.LIZIZ(this.LIZJ.LIZJ)) {
                CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZJ;
                GamePromoteRoomController gamePromoteRoomControllerLIZ = C19650311ne.LIZ(cardAnimationControllerPreView.LIZ, cardAnimationControllerPreView.LIZIZ, cardAnimationControllerPreView.LIZJ);
                if (gamePromoteRoomControllerLIZ != null && !gamePromoteRoomControllerLIZ.z) {
                    LIZJ();
                    return;
                }
            }
            final CardAnimationControllerPreView cardAnimationControllerPreView2 = this.LIZJ;
            InterfaceC19700111vg interfaceC19700111vgLIZJ = cardAnimationControllerPreView2.LIZJ();
            if (interfaceC19700111vgLIZJ != null) {
                View view = interfaceC19700111vgLIZJ.getView();
                if (this.LIZJ.LIZJ == ILiveRoomControllerProvider.ProviderSource.DEFAULT) {
                    scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.0f, 1, 1.0f);
                } else {
                    scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 1.0f, 1, 1.0f);
                }
                this.LJII = scaleAnimation;
                scaleAnimation.setInterpolator(new Interpolator() { // from class: X.11wA
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        return f > 0.42857143f ? 1.03f - (((f - 0.42857143f) * 1.03f) / (1 - 0.42857143f)) : 1 + ((f * 0.03f) / 0.42857143f);
                    }
                });
                Animation animation = this.LJII;
                if (animation != null) {
                    animation.setFillAfter(true);
                }
                Animation animation2 = this.LJII;
                if (animation2 != null) {
                    animation2.setDuration(280L);
                }
                Animation animation3 = this.LJII;
                if (animation3 != null) {
                    animation3.setAnimationListener(new Animation.AnimationListener() { // from class: X.11vf
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation4) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation4) {
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r5
                          0x003a: PHI (r5v1 com.bytedance.android.gamecp.common.ui.HSImageView) = (r5v0 com.bytedance.android.gamecp.common.ui.HSImageView), (r5v2 com.bytedance.android.gamecp.common.ui.HSImageView) binds: [B:28:0x0058, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // android.view.animation.Animation.AnimationListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onAnimationEnd(android.view.animation.Animation r9) {
                            /*
                                r8 = this;
                                com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r1
                                X.11vg r1 = r0.LIZJ()
                                if (r1 != 0) goto L9
                                return
                            L9:
                                com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r1
                                X.1Gj1 r0 = r0.LIZLLL()
                                if (r0 == 0) goto L14
                                r0.requestDismiss(r1)
                            L14:
                                com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r1
                                r0.LJIIJ()
                                X.11vd r7 = r2
                                com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r2 = r7.LIZJ
                                com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider$ProviderSource r1 = r2.LIZJ
                                com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider$ProviderSource r0 = com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider.ProviderSource.DEFAULT
                                if (r1 != r0) goto L5f
                                java.lang.ref.WeakReference<com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView> r0 = r2.LJIIIIZZ
                                r6 = 0
                                if (r0 == 0) goto L5b
                                java.lang.Object r1 = r0.get()
                                com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView r1 = (com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView) r1
                                if (r1 == 0) goto L5b
                                com.bytedance.android.gamecp.live_impl.animation.AudienceToolbarAnimHelper r0 = r1.getToolbarAnimHelper()
                                if (r0 == 0) goto L57
                                com.bytedance.android.gamecp.common.ui.HSImageView r5 = r0.LJI
                                if (r5 == 0) goto L57
                            L3a:
                                com.bytedance.android.gamecp.live_impl.animation.AudienceToolbarAnimHelper r0 = r1.getToolbarAnimHelper()
                                if (r0 == 0) goto L45
                                android.widget.ImageView r0 = r0.LJ
                                if (r0 == 0) goto L45
                                r6 = r0
                            L45:
                                if (r5 == 0) goto L5b
                                if (r6 == 0) goto L5b
                                r3 = 0
                                r2 = 0
                                kotlin.jvm.internal.ALambdaS313S0300000_39 r1 = new kotlin.jvm.internal.ALambdaS313S0300000_39
                                r0 = 22
                                r1.<init>(r7, r5, r6, r0)
                                com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt.LJI(r3, r2, r2, r1)
                                return
                            L57:
                                r5 = r6
                                if (r1 == 0) goto L5b
                                goto L3a
                            L5b:
                                r7.LIZIZ()
                                return
                            L5f:
                                r7.LIZIZ()
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.AnimationAnimationListenerC19700011vf.onAnimationEnd(android.view.animation.Animation):void");
                        }
                    });
                }
                Animation animation4 = this.LJII;
                if (animation4 != null) {
                    view.startAnimation(animation4);
                    return;
                }
                return;
            }
            return;
        }
        LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19699811vd(int i, Function0 function0, CardAnimationControllerPreView controller) {
        super(null, function0, controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LJI = i;
    }
}
