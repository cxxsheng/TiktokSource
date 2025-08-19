package com.bytedance.android.livesdk.ceremony.view;

import X.C1604210rjs;
import X.C1621630sBy;
import X.C1626720sKB;
import X.C1626780sKH;
import X.C2354331Gz6;
import X.C2354571GzU;
import X.InterfaceC1605650rmC;
import X.InterfaceC1626680sK7;
import X.InterfaceC1626810sKK;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class CeremonyPrizeNoticeWidget$startPlay$1$2 implements InterfaceC1626810sKK {
    public boolean LIZ;
    public final /* synthetic */ C1626720sKB LIZIZ;
    public final /* synthetic */ CeremonyPrizeNoticeWidget LIZJ;
    public final /* synthetic */ FrameLayout LIZLLL;
    public final /* synthetic */ boolean LJ;
    public final /* synthetic */ C1626780sKH LJFF;

    @Override // X.InterfaceC1626810sKK
    public final void onStop() {
        InterfaceC1626680sK7 videoCallback;
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        PrizeNoticeMessage prizeNoticeMessage = this.LIZIZ.h;
        if (prizeNoticeMessage != null && (videoCallback = prizeNoticeMessage.getVideoCallback()) != null) {
            videoCallback.LIZLLL();
        }
        this.LIZJ.Ig(this.LJ);
    }

    @Override // X.InterfaceC1626810sKK
    public final boolean needContinueLoop() {
        NextLiveData<C1626720sKB> nextLiveData;
        C1626720sKB value;
        NextLiveData<C1626720sKB> nextLiveData2;
        C1626720sKB value2;
        CeremonyViewModel ceremonyViewModel = this.LIZJ.a;
        if (ceremonyViewModel != null && (nextLiveData = ceremonyViewModel.f6246m) != null && (value = nextLiveData.getValue()) != null && value.e > TimeUtil.LIZJ() / 1000) {
            CeremonyViewModel ceremonyViewModel2 = this.LIZJ.a;
            if (ceremonyViewModel2 != null && (nextLiveData2 = ceremonyViewModel2.l) != null && (value2 = nextLiveData2.getValue()) != null) {
                this.LIZJ.getClass();
                return CeremonyPrizeNoticeWidget.Kg(value, value2);
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1626810sKK
    public final void onEnd() {
        if (this.LIZ) {
            return;
        }
        final CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget = this.LIZJ;
        final boolean z = this.LJ;
        final C1626720sKB c1626720sKB = this.LIZIZ;
        long j = c1626720sKB.g;
        final FrameLayout frameLayout = this.LIZLLL;
        final C1626780sKH c1626780sKH = this.LJFF;
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget$startPlay$1$2$onEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1626680sK7 videoCallback;
                InterfaceC1605650rmC interfaceC1605650rmC;
                C2354571GzU c2354571GzU;
                C1626780sKH c1626780sKH2 = c1626780sKH;
                if (c1626780sKH2 != null && (interfaceC1605650rmC = c1626780sKH2.LIZIZ) != null && (c2354571GzU = ((C2354331Gz6) interfaceC1605650rmC).LIZLLL) != null) {
                    c2354571GzU.cancel();
                }
                this.LIZ = true;
                frameLayout.setAlpha(1.0f);
                PrizeNoticeMessage prizeNoticeMessage = c1626720sKB.h;
                if (prizeNoticeMessage != null && (videoCallback = prizeNoticeMessage.getVideoCallback()) != null) {
                    videoCallback.LIZLLL();
                }
                ceremonyPrizeNoticeWidget.Ig(z);
                LayoutParamExtensionsKt.LJIIIZ(frameLayout, 17);
                LayoutParamExtensionsKt.LJIILL(frameLayout, C1621630sBy.LJJI());
                LayoutParamExtensionsKt.LJIIJ(frameLayout, C1621630sBy.LJIL());
                LayoutParamExtensionsKt.LJIIL(frameLayout, 0);
                LayoutParamExtensionsKt.LJIILJJIL(0, frameLayout);
                return Unit.INSTANCE;
            }
        };
        ceremonyPrizeNoticeWidget.getClass();
        if (j <= 0) {
            function0.invoke();
            return;
        }
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0QTi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                function0.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                function0.invoke();
            }
        };
        if (z) {
            ObjectAnimator objectAnimator = ceremonyPrizeNoticeWidget.l;
            if (objectAnimator != null && objectAnimator.isStarted()) {
                ObjectAnimator objectAnimator2 = ceremonyPrizeNoticeWidget.l;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator objectAnimator3 = ceremonyPrizeNoticeWidget.l;
                if (objectAnimator3 != null) {
                    objectAnimator3.removeAllListeners();
                }
            }
            frameLayout.setAlpha(1.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f);
            ceremonyPrizeNoticeWidget.l = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(j);
            }
            ObjectAnimator objectAnimator4 = ceremonyPrizeNoticeWidget.l;
            if (objectAnimator4 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator4, animatorListener);
            }
            ObjectAnimator objectAnimator5 = ceremonyPrizeNoticeWidget.l;
            if (objectAnimator5 == null) {
                return;
            }
            objectAnimator5.start();
            return;
        }
        ObjectAnimator objectAnimator6 = ceremonyPrizeNoticeWidget.f6245m;
        if (objectAnimator6 != null && objectAnimator6.isStarted()) {
            ObjectAnimator objectAnimator7 = ceremonyPrizeNoticeWidget.f6245m;
            if (objectAnimator7 != null) {
                objectAnimator7.cancel();
            }
            ObjectAnimator objectAnimator8 = ceremonyPrizeNoticeWidget.l;
            if (objectAnimator8 != null) {
                objectAnimator8.removeAllListeners();
            }
        }
        frameLayout.setAlpha(1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f);
        ceremonyPrizeNoticeWidget.f6245m = objectAnimatorOfFloat2;
        if (objectAnimatorOfFloat2 != null) {
            objectAnimatorOfFloat2.setDuration(j);
        }
        ObjectAnimator objectAnimator9 = ceremonyPrizeNoticeWidget.l;
        if (objectAnimator9 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator9, animatorListener);
        }
        ObjectAnimator objectAnimator10 = ceremonyPrizeNoticeWidget.f6245m;
        if (objectAnimator10 == null) {
            return;
        }
        objectAnimator10.start();
    }

    @Override // X.InterfaceC1626810sKK
    public final void onStart() {
        InterfaceC1626680sK7 videoCallback;
        PrizeNoticeMessage prizeNoticeMessage = this.LIZIZ.h;
        if (prizeNoticeMessage != null && (videoCallback = prizeNoticeMessage.getVideoCallback()) != null) {
            videoCallback.LIZ();
        }
        long j = this.LIZIZ.f;
        if (j > 0) {
            CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget = this.LIZJ;
            boolean z = this.LJ;
            final FrameLayout frameLayout = this.LIZLLL;
            ceremonyPrizeNoticeWidget.getClass();
            Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.03Z0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    frameLayout.setAlpha(1.0f);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    frameLayout.setAlpha(1.0f);
                }
            };
            if (z) {
                ObjectAnimator objectAnimator = ceremonyPrizeNoticeWidget.l;
                if (objectAnimator != null && objectAnimator.isStarted()) {
                    ObjectAnimator objectAnimator2 = ceremonyPrizeNoticeWidget.l;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                    }
                    ObjectAnimator objectAnimator3 = ceremonyPrizeNoticeWidget.l;
                    if (objectAnimator3 != null) {
                        objectAnimator3.removeAllListeners();
                    }
                }
                if (j > 0) {
                    frameLayout.setAlpha(0.0f);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f);
                    ceremonyPrizeNoticeWidget.l = objectAnimatorOfFloat;
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setDuration(j);
                    }
                    ObjectAnimator objectAnimator4 = ceremonyPrizeNoticeWidget.l;
                    if (objectAnimator4 != null) {
                        TimonTransmit.android_animation_Animator_addListener(objectAnimator4, animatorListener);
                    }
                    ObjectAnimator objectAnimator5 = ceremonyPrizeNoticeWidget.l;
                    if (objectAnimator5 != null) {
                        objectAnimator5.start();
                        return;
                    }
                    return;
                }
                return;
            }
            ObjectAnimator objectAnimator6 = ceremonyPrizeNoticeWidget.f6245m;
            if (objectAnimator6 != null && objectAnimator6.isStarted()) {
                ObjectAnimator objectAnimator7 = ceremonyPrizeNoticeWidget.f6245m;
                if (objectAnimator7 != null) {
                    objectAnimator7.cancel();
                }
                ObjectAnimator objectAnimator8 = ceremonyPrizeNoticeWidget.f6245m;
                if (objectAnimator8 != null) {
                    objectAnimator8.removeAllListeners();
                }
            }
            frameLayout.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f);
            ceremonyPrizeNoticeWidget.f6245m = objectAnimatorOfFloat2;
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setDuration(j);
            }
            ObjectAnimator objectAnimator9 = ceremonyPrizeNoticeWidget.f6245m;
            if (objectAnimator9 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator9, animatorListener);
            }
            ObjectAnimator objectAnimator10 = ceremonyPrizeNoticeWidget.f6245m;
            if (objectAnimator10 == null) {
                return;
            }
            objectAnimator10.start();
            return;
        }
        this.LIZLLL.setAlpha(1.0f);
    }

    @Override // X.InterfaceC1626810sKK
    public final void LIZ(int i, int i2) {
        InterfaceC1626680sK7 videoCallback;
        PrizeNoticeMessage prizeNoticeMessage = this.LIZIZ.h;
        if (prizeNoticeMessage != null && (videoCallback = prizeNoticeMessage.getVideoCallback()) != null) {
            videoCallback.LIZIZ(i, i2);
        }
    }

    @Override // X.InterfaceC1626810sKK
    public final void LIZIZ(float f, float f2, float f3, float f4) {
        InterfaceC1626680sK7 videoCallback;
        PrizeNoticeMessage.ImageInfo imageInfo = this.LIZIZ.c;
        if (imageInfo != null) {
            CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget = this.LIZJ;
            ceremonyPrizeNoticeWidget.getClass();
            if (imageInfo.img != null) {
                ViewGroup.LayoutParams layoutParams = ceremonyPrizeNoticeWidget.Jg().getLayoutParams();
                layoutParams.width = (int) (imageInfo.getWidthScale() * f);
                layoutParams.height = (int) (imageInfo.getHeightScale() * f2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ceremonyPrizeNoticeWidget.Jg(), layoutParams);
                ceremonyPrizeNoticeWidget.Jg().setX((imageInfo.getXScale() * f) + f3);
                ceremonyPrizeNoticeWidget.Jg().setY((imageInfo.getYScale() * f2) + f4);
                if (imageInfo.needCircle) {
                    ImageUtil.LJIIL(ceremonyPrizeNoticeWidget.Jg(), imageInfo.img);
                } else {
                    ImageUtil.LJ(ceremonyPrizeNoticeWidget.Jg(), imageInfo.img, 0);
                }
                long j = imageInfo.start;
                long j2 = imageInfo.duration;
                Disposable disposable = ceremonyPrizeNoticeWidget.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                ceremonyPrizeNoticeWidget.g = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(ceremonyPrizeNoticeWidget, j2, 8), 110), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(98), 110));
            }
        }
        PrizeNoticeMessage prizeNoticeMessage = this.LIZIZ.h;
        if (prizeNoticeMessage != null && (videoCallback = prizeNoticeMessage.getVideoCallback()) != null) {
            FrameLayout frameLayout = this.LIZLLL;
            C1604210rjs c1604210rjs = new C1604210rjs();
            c1604210rjs.LIZ = (int) f;
            c1604210rjs.LIZIZ = (int) f2;
            c1604210rjs.LIZJ = frameLayout.getLeft();
            c1604210rjs.LIZLLL = frameLayout.getTop();
            videoCallback.LIZJ(c1604210rjs);
            LayoutParamExtensionsKt.LJIIIZ(frameLayout, 51);
            LayoutParamExtensionsKt.LJIILL(frameLayout, c1604210rjs.LIZ);
            LayoutParamExtensionsKt.LJIIJ(frameLayout, c1604210rjs.LIZIZ);
            LayoutParamExtensionsKt.LJIIL(frameLayout, c1604210rjs.LIZJ);
            LayoutParamExtensionsKt.LJIILJJIL(c1604210rjs.LIZLLL, frameLayout);
        }
    }

    public CeremonyPrizeNoticeWidget$startPlay$1$2(C1626720sKB c1626720sKB, CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget, FrameLayout frameLayout, boolean z, C1626780sKH c1626780sKH) {
        this.LIZIZ = c1626720sKB;
        this.LIZJ = ceremonyPrizeNoticeWidget;
        this.LIZLLL = frameLayout;
        this.LJ = z;
        this.LJFF = c1626780sKH;
    }
}
