package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo;

import X.C040M;
import X.C0AJ7;
import X.C0AJ8;
import X.C0XNL;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1644710snC;
import X.C1645240so3;
import X.C1649330sue;
import X.C21223317um;
import X.InterfaceC1486810ogW;
import Y.AConsumerS124S0100000_37;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.ExtraComboHint;
import com.bytedance.android.livesdk.gift.model.ExtraComboHintData;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboProgressAnimationView;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ComboProgressAnimationView extends FrameLayout {
    public Map<Integer, View> a;
    public int b;
    public AnimatorSet c;
    public AnimatorSet d;
    public AnimatorSet e;
    public boolean f;
    public boolean g;
    public boolean h;
    public float i;
    public boolean j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<C1644710snC> f6488m;
    public ILiteGiftProtocol n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final Map<Integer, Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6489t;
    public ExtraComboHintData u;
    public ExtraComboHint v;
    public final HSImageView w;

    public final ILiteGiftProtocol getGift() {
        return this.n;
    }

    public final void LIZIZ() {
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.d;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.d = null;
    }

    public final void LIZJ() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.c;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.c;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.c = null;
    }

    public final void LIZLLL() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.e;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Long lValueOf;
        ILiteGiftProtocol iLiteGiftProtocol = this.n;
        if (iLiteGiftProtocol != null) {
            lValueOf = Long.valueOf(iLiteGiftProtocol.getId());
        } else {
            lValueOf = null;
        }
        LJIILLIIL(lValueOf);
        super.onDetachedFromWindow();
        Disposable disposable = this.f6489t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJIIIZ() {
        Disposable disposable = this.f6489t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f6489t = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 61), 17), new AConsumerS124S0100000_37((Function1) AFLambdaS383S0000000_25.get$arr$(129), 17));
    }

    public final void LJIIIIZZ() {
        long j;
        LIZJ();
        View viewLIZ = LIZ(R.id.d9i);
        if (viewLIZ != null) {
            viewLIZ.setScaleY(1.0f);
        }
        if (this.b > this.k && !this.l) {
            HSImageView hSImageView = this.w;
            if (hSImageView != null) {
                hSImageView.setTranslationY(this.i);
            }
            HSImageView hSImageView2 = this.w;
            if (hSImageView2 != null) {
                hSImageView2.setScaleX(1.0f);
            }
            HSImageView hSImageView3 = this.w;
            if (hSImageView3 != null) {
                hSImageView3.setScaleY(1.0f);
            }
            LJIILJJIL();
        }
        LJIIL();
        if (this.h) {
            j = 100;
        } else {
            j = 1800;
        }
        LJIIJJI(j);
        Object systemService = getContext().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(50L);
    }

    public final void LJIIJ() {
        View viewLIZ;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        C0AJ7 c0aj7LIZ;
        List<C0AJ8> list;
        C0AJ7 c0aj7LIZ2;
        ILiteGiftProtocol iLiteGiftProtocol = this.n;
        int i6 = 0;
        if (iLiteGiftProtocol != null && (c0aj7LIZ = C1645240so3.LIZ(iLiteGiftProtocol)) != null && (list = c0aj7LIZ.b) != null && list.size() > 0) {
            ILiteGiftProtocol iLiteGiftProtocol2 = this.n;
            if (iLiteGiftProtocol2 != null) {
                c0aj7LIZ2 = C1645240so3.LIZ(iLiteGiftProtocol2);
            } else {
                c0aj7LIZ2 = null;
            }
            LJIILL(c0aj7LIZ2);
        }
        LIZIZ();
        this.f6488m.size();
        float f = 1.0f;
        if (!this.j) {
            int size = this.f6488m.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    break;
                }
                C1644710snC c1644710snC = this.f6488m.get(i7);
                int i8 = this.b;
                if (c1644710snC != null) {
                    i2 = c1644710snC.LIZ;
                } else {
                    i2 = 0;
                }
                if (i8 < i2) {
                    if (i7 == 0) {
                        float f2 = i8;
                        if (c1644710snC != null) {
                            f = c1644710snC.LIZ;
                        }
                        f = f2 / f;
                    } else {
                        C1644710snC c1644710snC2 = this.f6488m.get(i7 - 1);
                        int i9 = this.b;
                        if (c1644710snC2 != null) {
                            i3 = c1644710snC2.LIZ;
                        } else {
                            i3 = 0;
                        }
                        float f3 = i9 - i3;
                        if (c1644710snC != null) {
                            i4 = c1644710snC.LIZ;
                        } else {
                            i4 = 0;
                        }
                        if (c1644710snC2 != null) {
                            i5 = c1644710snC2.LIZ;
                        } else {
                            i5 = 0;
                        }
                        f = f3 / (i4 - i5);
                    }
                } else {
                    i7++;
                }
            }
        }
        int size2 = GiftManagerKt.LJIILL().size();
        if (size2 > 0 && (viewLIZ = LIZ(R.id.d84)) != null) {
            int i10 = this.b;
            C1644710snC c1644710snC3 = GiftManagerKt.LJIILL().get(size2 - 1);
            if (c1644710snC3 != null) {
                i = c1644710snC3.LIZ;
            } else {
                i = 0;
            }
            if (i10 >= i) {
                i6 = 4;
            }
            viewLIZ.setVisibility(i6);
        }
        float fLIZIZ = C1621630sBy.LIZIZ(38.0f) * f;
        View viewLIZ2 = LIZ(R.id.d86);
        if (viewLIZ2 != null) {
            viewLIZ2.setTranslationY(-fLIZIZ);
        }
    }

    public final void LJIIL() {
        float height;
        LIZJ();
        this.c = new AnimatorSet();
        View viewLIZ = LIZ(R.id.d9i);
        if (viewLIZ != null) {
            View viewLIZ2 = LIZ(R.id.d9i);
            if (viewLIZ2 != null) {
                height = viewLIZ2.getHeight();
            } else {
                height = 0.0f;
            }
            viewLIZ.setPivotY(height);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZ(R.id.d9i), "scaleY", 1.0f, 0.2f);
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.playTogether(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null) {
            animatorSet2.setInterpolator(new PathInterpolator(0.66f, 0.0f, 0.86f, 0.0f));
        }
        AnimatorSet animatorSet3 = this.c;
        if (animatorSet3 != null) {
            animatorSet3.setDuration(1800L);
        }
        View viewLIZ3 = LIZ(R.id.d9i);
        if (viewLIZ3 != null) {
            viewLIZ3.setVisibility(0);
        }
        AnimatorSet animatorSet4 = this.c;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0zUF
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View viewLIZ4 = this.a.LIZ(R.id.d9i);
                    if (viewLIZ4 != null) {
                        viewLIZ4.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View viewLIZ4 = this.a.LIZ(R.id.d9i);
                    if (viewLIZ4 != null) {
                        viewLIZ4.setVisibility(8);
                    }
                }
            });
        }
        AnimatorSet animatorSet5 = this.c;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    public final void LJIILJJIL() {
        LIZLLL();
        this.l = false;
        this.e = new AnimatorSet();
        if (this.j) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.w, "translationY", this.i, C1621630sBy.LIZIZ(90.0f));
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 0.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            AnimatorSet animatorSet = this.e;
            if (animatorSet != null) {
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfPropertyValuesHolder);
            }
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 != null) {
                animatorSet2.setInterpolator(new PathInterpolator(0.66f, 0.0f, 0.86f, 0.0f));
            }
            AnimatorSet animatorSet3 = this.e;
            if (animatorSet3 != null) {
                animatorSet3.setDuration(1800L);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.w, "translationY", 0.0f, C1621630sBy.LIZIZ(50.0f));
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 0.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f));
            AnimatorSet animatorSet4 = this.e;
            if (animatorSet4 != null) {
                animatorSet4.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfPropertyValuesHolder2);
            }
        }
        AnimatorSet animatorSet5 = this.e;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new C040M() { // from class: X.0zUH
                public DelegateAnimatorListener _d_p;

                @Override // X.C040M, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ComboProgressAnimationView comboProgressAnimationView = this.a;
                    if (comboProgressAnimationView.j) {
                        comboProgressAnimationView.LJFF(false);
                    }
                }

                @Override // X.C040M, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ComboProgressAnimationView comboProgressAnimationView = this.a;
                    if (comboProgressAnimationView.j) {
                        comboProgressAnimationView.LJFF(false);
                    }
                }
            });
        }
        AnimatorSet animatorSet6 = this.e;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
        this.f = false;
    }

    public final void setGroupSend(boolean z) {
        this.o = z;
    }

    public final void setSeriesSend(boolean z) {
        this.p = z;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJFF(final boolean z) {
        int size = GiftManagerKt.LJIILL().size();
        if (size <= 0) {
            return;
        }
        ImageLoader.LJIIIIZZ(this.w, GiftManagerKt.LJIILL().get(size - 1).LIZIZ, new ImageLoadListener() { // from class: X.0szD
            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z2) {
                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z2);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                ImageLoadListener.CC.$default$onStarted(iImageModel, this);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onFailed(IImageModel iImageModel, Exception exc) {
                View viewLIZ = this.LIZ.LIZ(R.id.d86);
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(0);
                }
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z2) {
                float f;
                HSImageView hSImageView = this.LIZ.w;
                ViewGroup.LayoutParams layoutParams = null;
                if (hSImageView != null && hSImageView.getLayoutParams() != null) {
                    float f2 = i / i2;
                    HSImageView hSImageView2 = this.LIZ.w;
                    if (hSImageView2 != null && (layoutParams = hSImageView2.getLayoutParams()) != null) {
                        layoutParams.height = (int) this.LIZ.getContext().getResources().getDimension(R.dimen.__res_0x7f070bfb);
                        layoutParams.width = (int) (layoutParams.height * f2);
                    }
                    HSImageView hSImageView3 = this.LIZ.w;
                    if (hSImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                    }
                }
                if (new Random().nextInt(10) % 2 == 0) {
                    f = -5.0f;
                } else {
                    f = 5.0f;
                }
                HSImageView hSImageView4 = this.LIZ.w;
                if (hSImageView4 != null) {
                    hSImageView4.setRotation(f);
                }
                if (z) {
                    this.LIZ.LJIILIIL(false, false);
                }
            }
        });
    }

    public final void LJIILLIIL(Long l) {
        if (l != null) {
            long jLongValue = l.longValue();
            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserId);
            sb.append(jLongValue);
            String strRelease = StringBuilderCache.release(sb);
            HashMap<String, Boolean> mapLJIIIIZZ = C1649330sue.LJIIIIZZ();
            mapLJIIIIZZ.put(strRelease, Boolean.valueOf(this.q));
            C1649330sue.LJLI.setValue(null, C1649330sue.LIZ[75], mapLJIIIIZZ);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.com123.com326", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_combo_ComboProgressAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(long j) {
        LIZIZ();
        this.d = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZ(R.id.d86), "translationY", C1621630sBy.LIZIZ(32.0f));
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.playTogether(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet2 = this.d;
        if (animatorSet2 != null) {
            animatorSet2.setInterpolator(new PathInterpolator(0.66f, 0.0f, 0.86f, 0.0f));
        }
        AnimatorSet animatorSet3 = this.d;
        if (animatorSet3 != null) {
            animatorSet3.setDuration(j);
        }
        AnimatorSet animatorSet4 = this.d;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
        AnimatorSet animatorSet5 = this.d;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0zUE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View viewLIZ = this.a.LIZ(R.id.d86);
                    if (viewLIZ != null) {
                        viewLIZ.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View viewLIZ = this.a.LIZ(R.id.d86);
                    if (viewLIZ != null) {
                        viewLIZ.setVisibility(8);
                    }
                }
            });
        }
    }

    public final void setGift(ILiteGiftProtocol iLiteGiftProtocol) {
        Long lValueOf;
        boolean zBooleanValue;
        C0AJ7 c0aj7LIZ = null;
        if (iLiteGiftProtocol != null) {
            c0aj7LIZ = C1645240so3.LIZ(iLiteGiftProtocol);
        }
        LJIILL(c0aj7LIZ);
        if (iLiteGiftProtocol != null && (lValueOf = Long.valueOf(iLiteGiftProtocol.getId())) != null) {
            long jLongValue = lValueOf.longValue();
            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserId);
            sb.append(jLongValue);
            Boolean bool = C1649330sue.LJIIIIZZ().get(StringBuilderCache.release(sb));
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.q = zBooleanValue;
        }
        this.n = iLiteGiftProtocol;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x004d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C0AJ7 r8) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboProgressAnimationView.LJIILL(X.0AJ7):void");
    }

    public static int LJ(int i, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            int iMin = 99999;
            while (it.hasNext()) {
                ExtraComboHintData extraComboHintData = (ExtraComboHintData) it.next();
                if (extraComboHintData.getCount() > i) {
                    iMin = Math.min(iMin, ((int) extraComboHintData.getCount()) - i);
                }
            }
            if (iMin != 99999) {
                return iMin;
            }
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboProgressAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.f6488m = new ArrayList<>();
        this.s = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d380d, this);
        this.w = (HSImageView) LIZ(R.id.yrn);
        int size = GiftManagerKt.LJIILL().size();
        if (size > 0) {
            this.k = GiftManagerKt.LJIILL().get(size - 1).LIZ;
        }
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "font/ttlive_base_gift_combo_font.ttf");
            TextView textView = (TextView) LIZ(R.id.d88);
            if (textView != null) {
                textView.setTypeface(typefaceCreateFromAsset);
            }
            TextView textView2 = (TextView) LIZ(R.id.d8__res_0x7f0a1fa6);
            if (textView2 != null) {
                textView2.setTypeface(typefaceCreateFromAsset);
            }
            TextView textView3 = (TextView) LIZ(R.id.d8__res_0x7f0a1fa8);
            if (textView3 != null) {
                textView3.setTypeface(typefaceCreateFromAsset);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.com123.com326", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load font asset exception: ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "ComboProgressAnimationView", StringBuilderCache.release(sb), null);
        }
        if (this.f6488m.isEmpty()) {
            this.f6488m.addAll(GiftManagerKt.LJIILL());
        }
    }

    public final void LJIILIIL(final boolean z, final boolean z2) {
        float fLIZIZ;
        this.l = z;
        LIZLLL();
        this.e = new AnimatorSet();
        if (this.j && !z) {
            fLIZIZ = C1621630sBy.LIZIZ(36.0f);
        } else {
            fLIZIZ = 0.0f;
        }
        this.i = fLIZIZ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.w, "translationY", C1621630sBy.LIZIZ(90.0f), this.i);
        objectAnimatorOfFloat.setDuration(150L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.3f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.3f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfPropertyValuesHolder);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 1.3f, 0.9f), PropertyValuesHolder.ofFloat("scaleY", 1.3f, 0.9f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder2.setDuration(200L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 0.9f, 1.02f), PropertyValuesHolder.ofFloat("scaleY", 0.9f, 1.02f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder3.setDuration(250L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 1.02f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.02f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder4.setDuration(250L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder4);
        animatorSet2.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.w, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(800L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder(this.w, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder5, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder5.setDuration(250L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat2, objectAnimatorOfPropertyValuesHolder5);
        animatorSet3.setInterpolator(new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f));
        if (this.j && !z) {
            AnimatorSet animatorSet4 = this.e;
            if (animatorSet4 != null) {
                animatorSet4.playSequentially(animatorSet2);
            }
        } else {
            AnimatorSet animatorSet5 = this.e;
            if (animatorSet5 != null) {
                animatorSet5.playSequentially(animatorSet2, animatorSet3);
            }
        }
        AnimatorSet animatorSet6 = this.e;
        if (animatorSet6 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet6, new C040M() { // from class: X.0szy
                public DelegateAnimatorListener _d_p;

                @Override // X.C040M, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ComboProgressAnimationView comboProgressAnimationView = this.a;
                    if (comboProgressAnimationView.j) {
                        if (z) {
                            comboProgressAnimationView.LJFF(true);
                        }
                    } else {
                        comboProgressAnimationView.f = false;
                    }
                    if (z2) {
                        this.a.g = false;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z3) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z3);
                    ComboProgressAnimationView comboProgressAnimationView = this.a;
                    comboProgressAnimationView.f = true;
                    if (z2) {
                        comboProgressAnimationView.g = true;
                    }
                }
            });
        }
        AnimatorSet animatorSet7 = this.e;
        if (animatorSet7 != null) {
            animatorSet7.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03d7  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboProgressAnimationView.LJII(int, int):void");
    }

    public final void LJI(final ExtraComboHintData each, final int i, final int i2, final String showTime) {
        Intrinsics.checkNotNullParameter(each, "each");
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        View viewLIZ = LIZ(R.id.d86);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        ImageLoader.LJIIIIZZ(this.w, each.getHintImg(), new ImageLoadListener() { // from class: X.0sz6
            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onStarted(IImageModel iImageModel) {
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onFailed(IImageModel iImageModel, Exception exc) {
                View viewLIZ2 = this.LIZ.LIZ(R.id.d86);
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(0);
                }
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onSuccess(IImageModel iImageModel, int i3, int i4, boolean z) {
                float f;
                ViewGroup.LayoutParams layoutParams;
                HSImageView hSImageView = this.LIZ.w;
                Long lValueOf = null;
                if (hSImageView != null && hSImageView.getLayoutParams() != null) {
                    float f2 = i3 / i4;
                    HSImageView hSImageView2 = this.LIZ.w;
                    if (hSImageView2 != null) {
                        layoutParams = hSImageView2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = (int) this.LIZ.getContext().getResources().getDimension(R.dimen.__res_0x7f070bfa);
                            layoutParams.width = (int) (layoutParams.height * f2);
                        }
                    } else {
                        layoutParams = null;
                    }
                    HSImageView hSImageView3 = this.LIZ.w;
                    if (hSImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                    }
                }
                if (new Random().nextInt(10) % 2 == 0) {
                    f = -5.0f;
                } else {
                    f = 5.0f;
                }
                HSImageView hSImageView4 = this.LIZ.w;
                if (hSImageView4 != null) {
                    hSImageView4.setRotation(f);
                }
                this.LIZ.LJIILIIL(true, true);
                ILiteGiftProtocol gift = this.LIZ.getGift();
                if (gift != null) {
                    lValueOf = Long.valueOf(gift.getId());
                }
                C1645650soi.LJIILL(i, Integer.valueOf(i2), lValueOf, showTime, each.getName());
            }
        });
        LJIIJ();
    }
}
