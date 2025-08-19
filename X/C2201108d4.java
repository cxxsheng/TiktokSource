package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeGuideEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.08d4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2201108d4 extends AbstractC1309630k4k {
    public View j;
    public SmartImageView k;
    public AnimationImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f1292m;
    public CircleOptions n;
    public boolean o;
    public Disposable p;
    public final /* synthetic */ C2201408d7 q;

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        Disposable disposable;
        EventBusWrapper.unregister(this);
        Disposable disposable2 = this.p;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.p) != null) {
            disposable.dispose();
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008e A[PHI: r1
      0x008e: PHI (r1v13 java.lang.String) = (r1v11 java.lang.String), (r1v14 java.lang.String) binds: [B:37:0x008c, B:35:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2201108d4.LJIILIIL():void");
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        Aweme aweme;
        boolean z;
        boolean z2;
        String uid;
        super.LJII(c1309640k4l);
        if (c1309640k4l != null && (aweme = c1309640k4l.LIZ) != null) {
            User author = aweme.getAuthor();
            if (author == null) {
                author = new User();
            }
            if (author.getAuthorSourceType() == 2 && ((uid = author.getUid()) == null || uid.length() == 0)) {
                View view = this.j;
                if (view != null) {
                    view.setVisibility(4);
                    return;
                }
                return;
            }
            View view2 = this.j;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (author.getMinorSubscribeStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (author.getAuthorSourceType() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            LJIILJJIL(this, z, false, z2, 2);
            SmartImageView smartImageView = this.k;
            if (smartImageView != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(ModelExtKt.LIZIZ(1, author));
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f085d50);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f085d50;
                lightenImageRequestBuilderLoad.callerId("TeenAvatarWidget");
                lightenImageRequestBuilderLoad.circle(this.n);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        String uid;
        boolean z;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        String uid2 = event.getUid();
        Aweme aweme = this.d;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid2, uid) && this.o != event.getSubscribe()) {
            boolean subscribe = event.getSubscribe();
            if (!Intrinsics.areEqual(event.getSubscribeScenesType(), "teen_feed_guide_follow_button") && !Intrinsics.areEqual(event.getSubscribeScenesType(), "teen_feed_follow_icon")) {
                z = false;
            } else {
                z = true;
            }
            LJIILJJIL(this, subscribe, z, false, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        if (view instanceof FrameLayout) {
            if (this.n == null) {
                float fDip2Px = UIUtils.dip2Px(view.getContext(), 2.0f);
                float fDip2Px2 = UIUtils.dip2Px(view.getContext(), 26.0f);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.LIZJ = -1;
                builderNewBuilder.LIZIZ = fDip2Px;
                builderNewBuilder.cornersRadius(fDip2Px2);
                this.n = builderNewBuilder.build();
            }
            EventBusWrapper.register(this);
            ViewGroup viewGroup = (ViewGroup) view;
            T t2 = 0;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d3654, (ViewGroup) null);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_8_res_0x7f0aaaf1);
            this.k = smartImageView;
            if (smartImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS18S0200000_4(this, this.q, 340));
            }
            this.f1292m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z___res_0x7f0aaaf4);
            this.l = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z___res_0x7f0aaaf3);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                AnimationImageView animationImageView = this.l;
                if (animationImageView != null) {
                    animationImageView.setAnimation("anim_follow_people_style_new.json");
                    t2 = Unit.INSTANCE;
                }
                callResult.value = t2;
            }
            callScope.getCallResult();
            AnimationImageView animationImageView2 = this.l;
            if (animationImageView2 != null) {
                animationImageView2.setProgress(0.0f);
            }
            if (this.q.i != 3) {
                AnimationImageView animationImageView3 = this.l;
                if (animationImageView3 != null) {
                    animationImageView3.setVisibility(0);
                }
            } else {
                AnimationImageView animationImageView4 = this.l;
                if (animationImageView4 != null) {
                    animationImageView4.setVisibility(8);
                }
            }
            AnimationImageView animationImageView5 = this.l;
            if (animationImageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(animationImageView5, new ACListenerS42S0100000_4(this, 544));
            }
            this.j = viewInflate;
            viewGroup.addView(viewInflate);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeGuideEvent(SubscribeGuideEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.q.i == 0) {
            String aid2 = event.getAid();
            Aweme aweme = this.d;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                C2201408d7 c2201408d7 = this.q;
                Activity activityLJIILL = c2201408d7.LJIILL();
                Intrinsics.checkNotNull(activityLJIILL, "null cannot be cast to non-null type android.app.Activity");
                DuxPopover.Builder builder = new DuxPopover.Builder(activityLJIILL);
                String string = this.q.LJIILL().getString(R.string.__res_0x7f118a4c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                builder.setBubbleText(string);
                builder.setOutSideTouchable(true);
                builder.setAutoDismissDelayMillis(5000L);
                builder.setTextSize(13.0f);
                builder.getClass();
                builder.setBgColor(UiExtKt.LJII(R.color.__res_0x7f061b32));
                c2201408d7.j = builder.build();
                int iDip2Px = (int) UIUtils.dip2Px(this.q.LJIILL(), 4.0f);
                DuxPopover duxPopover = this.q.j;
                if (duxPopover != null) {
                    duxPopover.show(this.k, 3, true, 0.0f, -iDip2Px, 0);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2201108d4(View view, C2201408d7 c2201408d7) {
        super(view);
        this.q = c2201408d7;
    }

    public static void LJIILJJIL(final C2201108d4 c2201108d4, boolean z, boolean z2, boolean z3, int i) {
        AnimationImageView animationImageView;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if (z3) {
            ImageView imageView = c2201108d4.f1292m;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            AnimationImageView animationImageView2 = c2201108d4.l;
            if (animationImageView2 != null) {
                animationImageView2.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = c2201108d4.f1292m;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        c2201108d4.o = z;
        if (z) {
            if (z2) {
                AnimationImageView animationImageView3 = c2201108d4.l;
                if (animationImageView3 != null) {
                    animationImageView3.setVisibility(0);
                }
                AnimationImageView animationImageView4 = c2201108d4.l;
                if (animationImageView4 != null) {
                    animationImageView4.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.08d5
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
                            C2201108d4 c2201108d42 = this.a;
                            if (c2201108d42.o) {
                                AnimationImageView animationImageView5 = c2201108d42.l;
                                if (animationImageView5 != null) {
                                    animationImageView5.setVisibility(4);
                                    return;
                                }
                                return;
                            }
                            AnimationImageView animationImageView6 = c2201108d42.l;
                            if (animationImageView6 != null) {
                                animationImageView6.setProgress(0.0f);
                            }
                            AnimationImageView animationImageView7 = this.a.l;
                            if (animationImageView7 == null) {
                                return;
                            }
                            animationImageView7.setVisibility(0);
                        }
                    });
                }
                AnimationImageView animationImageView5 = c2201108d4.l;
                if (animationImageView5 == null) {
                    return;
                }
                animationImageView5.playAnimation();
                return;
            }
            AnimationImageView animationImageView6 = c2201108d4.l;
            if (animationImageView6 != null) {
                animationImageView6.setProgress(1.0f);
            }
            AnimationImageView animationImageView7 = c2201108d4.l;
            if (animationImageView7 == null) {
                return;
            }
            animationImageView7.setVisibility(4);
            return;
        }
        AnimationImageView animationImageView8 = c2201108d4.l;
        if (animationImageView8 != null && animationImageView8.isAnimating() && (animationImageView = c2201108d4.l) != null) {
            animationImageView.cancelAnimation();
        }
        AnimationImageView animationImageView9 = c2201108d4.l;
        if (animationImageView9 != null) {
            animationImageView9.setProgress(0.0f);
        }
        AnimationImageView animationImageView10 = c2201108d4.l;
        if (animationImageView10 == null) {
            return;
        }
        animationImageView10.setVisibility(0);
    }
}
