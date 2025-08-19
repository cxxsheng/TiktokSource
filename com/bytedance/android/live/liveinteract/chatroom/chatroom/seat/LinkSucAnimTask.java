package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat;

import X.AbstractC667770Q1c;
import X.C307220BuH;
import X.C663190Pt4;
import X.C663200Pt5;
import X.InterfaceC663280PtD;
import X.InterfaceC667780Q1d;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkSucAnimationView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class LinkSucAnimTask extends AbstractC667770Q1c {
    public final InterfaceC667780Q1d LIZIZ;
    public final LinkSucAnimationView LIZJ;

    @Override // X.AbstractC667770Q1c
    public final void LIZIZ(C307220BuH event) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C663200Pt5) {
            C663200Pt5 c663200Pt5 = (C663200Pt5) event;
            Intrinsics.checkNotNullParameter(c663200Pt5, "<this>");
            C663190Pt4 c663190Pt4 = c663200Pt5.LIZIZ;
            if (c663190Pt4 != null && c663190Pt4.LIZLLL != null) {
                IMatchEffect iMatchEffect = c663190Pt4.LIZLLL;
                if (iMatchEffect != null) {
                    this.LIZIZ.LIZ(SeatAnimTaskState.LINK_SUC_ANIM);
                    final LinkSucAnimationView linkSucAnimationView = this.LIZJ;
                    if (linkSucAnimationView != null) {
                        String str = c663190Pt4.LIZIZ;
                        IImageModel iImageModel = c663190Pt4.LIZJ;
                        ALambdaS540S0200000_15 aLambdaS540S0200000_15 = new ALambdaS540S0200000_15(this, event, 11);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startAnimation, linkSucAnimationView=");
                        sb.append(linkSucAnimationView);
                        sb.append(", viewDetached=");
                        sb.append(linkSucAnimationView.h);
                        sb.append(", isLinkSucAnimFinished=");
                        sb.append(linkSucAnimationView.i);
                        sb.append(", guestName=");
                        sb.append(linkSucAnimationView.b);
                        ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb));
                        if (!linkSucAnimationView.h && !linkSucAnimationView.i && linkSucAnimationView.b != null) {
                            linkSucAnimationView.c = iMatchEffect;
                            if (str == null) {
                                str = "";
                            }
                            linkSucAnimationView.d = str;
                            linkSucAnimationView.e = iImageModel;
                            linkSucAnimationView.g = aLambdaS540S0200000_15;
                            InterfaceC663280PtD interfaceC663280PtD = linkSucAnimationView.f;
                            if (interfaceC663280PtD != null) {
                                interfaceC663280PtD.LJII();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("startMatchingAnimation, viewDetached=");
                            sb2.append(linkSucAnimationView.h);
                            sb2.append(", guestAvatar=");
                            sb2.append(linkSucAnimationView.a);
                            sb2.append(", matchEffect=");
                            sb2.append(linkSucAnimationView.c);
                            ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb2));
                            if (!linkSucAnimationView.h && (imageView = linkSucAnimationView.a) != null && linkSucAnimationView.c != null) {
                                imageView.setVisibility(4);
                                ImageView imageView2 = linkSucAnimationView.a;
                                if (imageView2 != null) {
                                    imageView2.setBackgroundResource(0);
                                }
                                ImageView imageView3 = linkSucAnimationView.a;
                                IImageModel matchEffect = null;
                                if (imageView3 != null) {
                                    imageView3.setBackground(null);
                                }
                                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                IMatchEffect iMatchEffect2 = linkSucAnimationView.c;
                                if (iMatchEffect2 != null) {
                                    matchEffect = iMatchEffect2.getMatchEffect();
                                }
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, matchEffect));
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0Q1Z
                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFinalImageSet(String id, Object obj, final Animatable animatable) {
                                        Intrinsics.checkNotNullParameter(id, "id");
                                        if (animatable instanceof AnimatedDrawable2) {
                                            final LinkSucAnimationView linkSucAnimationView2 = linkSucAnimationView;
                                            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0Q1W
                                                public int a = -1;

                                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                public final void onAnimationStop(AnimatedDrawable2 drawable) {
                                                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                                                    final LinkSucAnimationView linkSucAnimationView3 = linkSucAnimationView2;
                                                    linkSucAnimationView3.getClass();
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("startMatchFinishAnimation, viewDetached=");
                                                    sb3.append(linkSucAnimationView3.h);
                                                    sb3.append(", guestAvatar=");
                                                    sb3.append(linkSucAnimationView3.a);
                                                    ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb3));
                                                    if (!linkSucAnimationView3.h && linkSucAnimationView3.a != null) {
                                                        linkSucAnimationView3.setVisibility(8);
                                                        ImageView imageView4 = linkSucAnimationView3.a;
                                                        if (imageView4 != null) {
                                                            imageView4.setVisibility(0);
                                                        }
                                                        IImageModel iImageModel2 = linkSucAnimationView3.e;
                                                        if (iImageModel2 != null) {
                                                            ImageUtil.LJIIL(linkSucAnimationView3.a, iImageModel2);
                                                        }
                                                        ImageView imageView5 = linkSucAnimationView3.a;
                                                        if (imageView5 != null) {
                                                            Intrinsics.checkNotNull(imageView5);
                                                            imageView5.setPivotX(imageView5.getWidth() >> 1);
                                                        }
                                                        ImageView imageView6 = linkSucAnimationView3.a;
                                                        if (imageView6 != null) {
                                                            Intrinsics.checkNotNull(imageView6);
                                                            imageView6.setPivotY(imageView6.getHeight() >> 1);
                                                        }
                                                        ImageView imageView7 = linkSucAnimationView3.a;
                                                        Intrinsics.checkNotNull(imageView7);
                                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView7, "scaleX", 0.0f, 0.36f, 0.72f, 1.1f, 1.05f, 1.0f);
                                                        ImageView imageView8 = linkSucAnimationView3.a;
                                                        Intrinsics.checkNotNull(imageView8);
                                                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView8, "scaleY", 0.0f, 0.36f, 0.72f, 1.1f, 1.05f, 1.0f);
                                                        ImageView imageView9 = linkSucAnimationView3.a;
                                                        Intrinsics.checkNotNull(imageView9);
                                                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView9, "alpha", 0.2f, 0.5f, 1.0f);
                                                        AnimatorSet animatorSet = new AnimatorSet();
                                                        animatorSet.setDuration(500L);
                                                        animatorSet.setInterpolator(new DecelerateInterpolator());
                                                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                                                        animatorSet.start();
                                                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Q1a
                                                            public DelegateAnimatorListener _d_p;

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationCancel(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationRepeat(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationStart(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationEnd(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                                InterfaceC663280PtD interfaceC663280PtD2 = linkSucAnimationView3.f;
                                                                if (interfaceC663280PtD2 != null) {
                                                                    interfaceC663280PtD2.LJIIIIZZ();
                                                                }
                                                                Function0<Unit> function0 = linkSucAnimationView3.g;
                                                                if (function0 != null) {
                                                                    function0.invoke();
                                                                }
                                                                linkSucAnimationView3.i = true;
                                                            }
                                                        });
                                                    } else {
                                                        Function0<Unit> function0 = linkSucAnimationView3.g;
                                                        if (function0 != null) {
                                                            function0.invoke();
                                                        }
                                                        InterfaceC663280PtD interfaceC663280PtD2 = linkSucAnimationView3.f;
                                                        if (interfaceC663280PtD2 != null) {
                                                            interfaceC663280PtD2.LJIIIIZZ();
                                                        }
                                                    }
                                                    final LinkSucAnimationView linkSucAnimationView4 = linkSucAnimationView2;
                                                    linkSucAnimationView4.getClass();
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("startGuestNameAnimation, guestName=");
                                                    sb4.append(linkSucAnimationView4.b);
                                                    ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb4));
                                                    TextView textView = linkSucAnimationView4.b;
                                                    if (textView != null) {
                                                        Intrinsics.checkNotNull(textView);
                                                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.1f);
                                                        TextView textView2 = linkSucAnimationView4.b;
                                                        Intrinsics.checkNotNull(textView2);
                                                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView2, "translationY", 0.0f, 20.0f);
                                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                                        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                                                        animatorSet2.setDuration(150L);
                                                        animatorSet2.start();
                                                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0Q1X
                                                            public DelegateAnimatorListener _d_p;

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationCancel(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationRepeat(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationStart(Animator animation) {
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                            }

                                                            @Override // android.animation.Animator.AnimatorListener
                                                            public final void onAnimationEnd(Animator animation) {
                                                                TextView textView3;
                                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                                LinkSucAnimationView linkSucAnimationView5 = linkSucAnimationView4;
                                                                linkSucAnimationView5.getClass();
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("startUserNameAnimation, viewDetached=");
                                                                sb5.append(linkSucAnimationView5.h);
                                                                sb5.append(", guestName=");
                                                                sb5.append(linkSucAnimationView5.b);
                                                                ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb5));
                                                                if (!linkSucAnimationView5.h && linkSucAnimationView5.b != null) {
                                                                    String str2 = linkSucAnimationView5.d;
                                                                    if (str2 != null && str2.length() != 0 && (textView3 = linkSucAnimationView5.b) != null) {
                                                                        textView3.setText(ILinkPlayerInfoBridge.Companion.getUserNameWithCut(linkSucAnimationView5.d));
                                                                    }
                                                                    TextView textView4 = linkSucAnimationView5.b;
                                                                    Intrinsics.checkNotNull(textView4);
                                                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView4, "alpha", 0.1f, 1.0f);
                                                                    TextView textView5 = linkSucAnimationView5.b;
                                                                    Intrinsics.checkNotNull(textView5);
                                                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(textView5, "translationY", -10.0f, 0.0f);
                                                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                                                    animatorSet3.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                                                                    animatorSet3.setDuration(200L);
                                                                    animatorSet3.start();
                                                                    return;
                                                                }
                                                                Function0<Unit> function02 = linkSucAnimationView5.g;
                                                                if (function02 != null) {
                                                                    function02.invoke();
                                                                }
                                                                InterfaceC663280PtD interfaceC663280PtD3 = linkSucAnimationView5.f;
                                                                if (interfaceC663280PtD3 == null) {
                                                                    return;
                                                                }
                                                                interfaceC663280PtD3.LJIIIIZZ();
                                                            }
                                                        });
                                                    }
                                                }

                                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                                                    if (i < this.a) {
                                                        ((AnimatedDrawable2) animatable).stop();
                                                    }
                                                    this.a = i;
                                                }
                                            });
                                        }
                                    }
                                });
                                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                                linkSucAnimationView.setController(abstractDraweeControllerBuild);
                                linkSucAnimationView.setVisibility(0);
                            } else {
                                Function0<Unit> function0 = linkSucAnimationView.g;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                InterfaceC663280PtD interfaceC663280PtD2 = linkSucAnimationView.f;
                                if (interfaceC663280PtD2 != null) {
                                    interfaceC663280PtD2.LJIIIIZZ();
                                }
                            }
                            TextView textView = linkSucAnimationView.b;
                            if (textView != null) {
                                textView.setText(R.string.__res_0x7f11a425);
                            }
                            TextView textView2 = linkSucAnimationView.b;
                            Intrinsics.checkNotNull(textView2);
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, "alpha", 0.5f, 0.0f);
                            TextView textView3 = linkSucAnimationView.b;
                            Intrinsics.checkNotNull(textView3);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView3, "translationY", 0.0f, 30.0f);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.setDuration(300L);
                            animatorSet.start();
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Q1Y
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    TextView textView4;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LinkSucAnimationView linkSucAnimationView2 = linkSucAnimationView;
                                    linkSucAnimationView2.getClass();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("prepareMatchAnimation2, viewDetached=");
                                    sb3.append(linkSucAnimationView2.h);
                                    sb3.append(", guestName=");
                                    sb3.append(linkSucAnimationView2.b);
                                    ALogger.i("LinkSucAnimationView", StringBuilderCache.release(sb3));
                                    if (!linkSucAnimationView2.h && (textView4 = linkSucAnimationView2.b) != null) {
                                        Intrinsics.checkNotNull(textView4);
                                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView4, "alpha", 0.0f, 1.0f);
                                        TextView textView5 = linkSucAnimationView2.b;
                                        Intrinsics.checkNotNull(textView5);
                                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView5, "translationY", -20.0f, 0.0f);
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                                        animatorSet2.setDuration(100L);
                                        animatorSet2.start();
                                        return;
                                    }
                                    Function0<Unit> function02 = linkSucAnimationView2.g;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    InterfaceC663280PtD interfaceC663280PtD3 = linkSucAnimationView2.f;
                                    if (interfaceC663280PtD3 == null) {
                                        return;
                                    }
                                    interfaceC663280PtD3.LJIIIIZZ();
                                }
                            });
                            return;
                        }
                        aLambdaS540S0200000_15.invoke();
                        InterfaceC663280PtD interfaceC663280PtD3 = linkSucAnimationView.f;
                        if (interfaceC663280PtD3 == null) {
                            return;
                        }
                        interfaceC663280PtD3.LJIIIIZZ();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        AbstractC667770Q1c abstractC667770Q1c = this.LIZ;
        if (abstractC667770Q1c == null) {
            return;
        }
        abstractC667770Q1c.LIZIZ(event);
    }

    public LinkSucAnimTask(InterfaceC667780Q1d taskStateListener, LinkSucAnimationView linkSucAnimationView) {
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        this.LIZIZ = taskStateListener;
        this.LIZJ = linkSucAnimationView;
    }
}
