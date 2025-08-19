package com.bytedance.android.live.profile.seeselftransition;

import X.C957030au2;
import X.InterfaceC2244641CmZ;
import X.InterfaceC957380aub;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.seeselftransition.NewProfileTransitionDialogManager;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.gecko.offline.OfflineFactory;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class NewProfileTransitionDialogManager implements InterfaceC957380aub, ByteXGenericLifecycleObserver {
    public Function0<Unit> a;
    public int b;
    public boolean c;
    public InterfaceC2244641CmZ d;
    public InterfaceC2244641CmZ e;
    public FragmentManager f;
    public ValueAnimator g;
    public int h;
    public Disposable i;
    public Disposable j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(34));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dismiss();
        }
    }

    public final boolean isShowing() {
        if (this.b < 4) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void dismiss() {
        ALogger.i("TransitionDialogManager", "dismiss");
        InterfaceC2244641CmZ interfaceC2244641CmZ = this.d;
        if (interfaceC2244641CmZ != null) {
            interfaceC2244641CmZ.normalDismiss();
        }
        InterfaceC2244641CmZ interfaceC2244641CmZ2 = this.e;
        if (interfaceC2244641CmZ2 != null) {
            interfaceC2244641CmZ2.normalDismiss();
        }
        destroy();
    }

    public final void LJII() {
        ALogger.i("TransitionDialogManager", "open dialog");
        if (this.b == 4) {
            return;
        }
        this.c = true;
        if (LJI()) {
            LJIIIZ(this.f);
        } else {
            LJIIIIZZ(this.f);
        }
    }

    public final void destroy() {
        ValueAnimator valueAnimator;
        Function0<Unit> function0 = this.a;
        if (function0 != null) {
            function0.invoke();
        }
        this.a = null;
        this.b = 4;
        this.d = null;
        this.e = null;
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.g) != null) {
            valueAnimator.end();
        }
        this.g = null;
        this.h = 0;
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = null;
        this.c = false;
        this.f = null;
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.j = null;
    }

    public final Bitmap LJ(String str) {
        File bigFile = OfflineFactory.INSTANCE.getBigFile(OfflineImageUtils.INSTANCE.getRealKey(str));
        if (bigFile == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(bigFile.getAbsolutePath());
    }

    public static Observable LJFF(final String str) {
        Observable map = Observable.create(new ObservableOnSubscribe() { // from class: X.0s6V
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<AbstractC1443570nYm<String>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                final String str2 = str;
                OfflineImageUtils.loadAsyncGetResource(str2, new OfflineResourceClient.LiveOfflineResourceCallback() { // from class: X.0s6U
                    @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
                    public final void onSuccess(String str3) {
                        it.onNext(C1579790r6U.LIZ(str3));
                        it.onComplete();
                    }

                    @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
                    public final void onError(Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load file: ");
                        sb.append(str2);
                        sb.append(" error: ");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        ALogger.e("TransitionDialogManager", StringBuilderCache.release(sb));
                        it.onNext(C1443580nYn.LIZ);
                        it.onComplete();
                    }
                });
            }
        }).subscribeOn(Schedulers.io()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS369S0000000_15.get$arr$(85), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final void LJIIIZ(FragmentManager fragmentManager) {
        InterfaceC2244641CmZ interfaceC2244641CmZ;
        if (this.d != null && this.e != null) {
            this.b = 2;
            if (!this.c) {
                return;
            }
            ALogger.i("TransitionDialogManager", "show dialog");
            InterfaceC2244641CmZ interfaceC2244641CmZ2 = this.d;
            if (interfaceC2244641CmZ2 == null || (interfaceC2244641CmZ = this.e) == null) {
                return;
            }
            Observable observableOnErrorReturnItem = Observable.zip(LJFF("/profile/transition/ttlive_profile_transition_show_to_hide.png"), LJFF("/profile/transition/ttlive_profile_transition_hide_to_show.png"), new BiFunction() { // from class: X.06sw
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    AbstractC1443570nYm t1 = (AbstractC1443570nYm) obj;
                    AbstractC1443570nYm t2 = (AbstractC1443570nYm) obj2;
                    Intrinsics.checkNotNullParameter(t1, "t1");
                    Intrinsics.checkNotNullParameter(t2, "t2");
                    return TuplesKt.to(C1579790r6U.LIZIZ(t1), C1579790r6U.LIZIZ(t2));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).onErrorReturnItem(TuplesKt.to(null, null));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturnItem, "onErrorReturnItem(...)");
            this.j = observableOnErrorReturnItem.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS122S0400000_48(this, interfaceC2244641CmZ2, interfaceC2244641CmZ, fragmentManager, 0), 3));
        }
    }

    public final void LJIIIIZZ(FragmentManager fragmentManager) {
        InterfaceC2244641CmZ interfaceC2244641CmZ;
        if (this.d != null && this.e != null) {
            this.b = 2;
            if (!this.c) {
                return;
            }
            ALogger.i("TransitionDialogManager", "show dialog");
            InterfaceC2244641CmZ interfaceC2244641CmZ2 = this.d;
            if (interfaceC2244641CmZ2 == null || (interfaceC2244641CmZ = this.e) == null) {
                return;
            }
            Bitmap bitmapLJ = LJ("/profile/transition/ttlive_profile_transition_show_to_hide.png");
            if (bitmapLJ == null) {
                ALogger.e("TransitionDialogManager", "get show to hide bitmap error");
                destroy();
                return;
            }
            Bitmap bitmapLJ2 = LJ("/profile/transition/ttlive_profile_transition_hide_to_show.png");
            if (bitmapLJ2 == null) {
                ALogger.e("TransitionDialogManager", "get hide to show bitmap error");
                destroy();
                return;
            }
            interfaceC2244641CmZ2.setTransitionDialogInfo(new C957030au2(1, bitmapLJ));
            interfaceC2244641CmZ.setTransitionDialogInfo(new C957030au2(2, bitmapLJ2));
            interfaceC2244641CmZ.setSeeSelfTransitionManager(this, ProfileMode.USER_CURRENT);
            if (fragmentManager != null) {
                interfaceC2244641CmZ.show(fragmentManager, "SeeSelfTransitionDialogManager_Current");
            }
            interfaceC2244641CmZ2.setSeeSelfTransitionManager(this, ProfileMode.USER_BEFORE);
            if (fragmentManager != null) {
                interfaceC2244641CmZ2.show(fragmentManager, "SeeSelfTransitionDialogManager_Before");
            }
            this.b = 3;
            interfaceC2244641CmZ2.getLifecycleOwner().getLifecycle().addObserver(this);
            interfaceC2244641CmZ.getLifecycleOwner().getLifecycle().addObserver(this);
        }
    }

    @Override // X.InterfaceC957380aub
    public final void LIZIZ(ProfileMode dialogMode, NewLiveProfileDialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogMode, "dialogMode");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        ALogger.i("TransitionDialogManager", "user request exit");
        dismiss();
    }

    public final void LIZJ(InterfaceC2244641CmZ dialogFragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ALogger.i("TransitionDialogManager", "add before dialog");
        this.b = 1;
        this.d = dialogFragment;
        this.f = fragmentManager;
        if (LJI()) {
            LJIIIZ(fragmentManager);
        } else {
            LJIIIIZZ(fragmentManager);
        }
    }

    public final void LIZLLL(InterfaceC2244641CmZ dialogFragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ALogger.i("TransitionDialogManager", "add current dialog");
        this.b = 1;
        this.e = dialogFragment;
        this.f = fragmentManager;
        if (LJI()) {
            LJIIIZ(fragmentManager);
        } else {
            LJIIIIZZ(fragmentManager);
        }
    }

    @Override // X.InterfaceC957380aub
    public final void LIZ(ProfileMode dialogMode, NewLiveProfileDialogFragment dialogFragment) {
        final InterfaceC2244641CmZ interfaceC2244641CmZ;
        final InterfaceC2244641CmZ interfaceC2244641CmZ2;
        Intrinsics.checkNotNullParameter(dialogMode, "dialogMode");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("one dialog entered: mode: ");
        sb.append(dialogMode);
        ALogger.i("TransitionDialogManager", StringBuilderCache.release(sb));
        int i = this.h + 1;
        this.h = i;
        if (i == 2 && (interfaceC2244641CmZ = this.d) != null && (interfaceC2244641CmZ2 = this.e) != null) {
            PointF dressUpCardLocation = interfaceC2244641CmZ.getDressUpCardLocation();
            PointF dressUpCardLocation2 = interfaceC2244641CmZ2.getDressUpCardLocation();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDressUpCardLocation, before: ");
            sb2.append(dressUpCardLocation);
            sb2.append(", current: ");
            sb2.append(dressUpCardLocation2);
            ALogger.i("TransitionDialogManager", StringBuilderCache.release(sb2));
            interfaceC2244641CmZ.setDialogMarkStartPoint(dressUpCardLocation);
            interfaceC2244641CmZ2.setDialogMarkStartPoint(dressUpCardLocation);
            Pair<Integer, Integer> dialogWidthHeight = interfaceC2244641CmZ.getDialogWidthHeight();
            int iIntValue = dialogWidthHeight.getFirst().intValue();
            int iIntValue2 = dialogWidthHeight.getSecond().intValue();
            Pair<Integer, Integer> dialogWidthHeight2 = interfaceC2244641CmZ2.getDialogWidthHeight();
            int iMax = Math.max(Math.max(iIntValue, Math.max(iIntValue2, dialogWidthHeight2.getFirst().intValue())), dialogWidthHeight2.getSecond().intValue());
            float fSqrt = (float) (Math.sqrt(iMax * iMax * 2.0d) * 1.5d);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("markMaxOffset: ");
            sb3.append(fSqrt);
            ALogger.i("TransitionDialogManager", StringBuilderCache.release(sb3));
            double d = 1200L;
            float f = (float) (200 / d);
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("beforeIconScale", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(f, 0.4f), Keyframe.ofFloat(1.0f, 0.4f)), PropertyValuesHolder.ofKeyframe("currentIconScale", Keyframe.ofFloat(0.0f, 0.4f), Keyframe.ofFloat(f, 0.4f), Keyframe.ofFloat((float) (450 / d), 1.04f), Keyframe.ofFloat((float) (600 / d), 0.98f), Keyframe.ofFloat((float) (750 / d), 1.005f), Keyframe.ofFloat((float) (900 / d), 1.0f), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe("dialogMark", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(f, 0.0f), Keyframe.ofFloat((float) (d / d), fSqrt)));
            valueAnimatorOfPropertyValuesHolder.setDuration(1200L);
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1Cma
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    boolean z;
                    Float f2;
                    Float f3;
                    Float f4;
                    Intrinsics.checkNotNullParameter(it, "it");
                    long currentPlayTime = it.getCurrentPlayTime();
                    if (0 <= currentPlayTime && currentPlayTime < 201) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Object animatedValue = it.getAnimatedValue("beforeIconScale");
                        if ((animatedValue instanceof Float) && (f4 = (Float) animatedValue) != null) {
                            interfaceC2244641CmZ.setDressIconScale(f4.floatValue());
                        }
                    }
                    if (200 <= currentPlayTime) {
                        if (currentPlayTime < 901) {
                            Object animatedValue2 = it.getAnimatedValue("currentIconScale");
                            if ((animatedValue2 instanceof Float) && (f3 = (Float) animatedValue2) != null) {
                                interfaceC2244641CmZ2.setDressIconScale(f3.floatValue());
                            }
                            if (200 > currentPlayTime) {
                                return;
                            }
                        }
                        if (currentPlayTime < 1201) {
                            Object animatedValue3 = it.getAnimatedValue("dialogMark");
                            if ((animatedValue3 instanceof Float) && (f2 = (Float) animatedValue3) != null) {
                                InterfaceC2244641CmZ interfaceC2244641CmZ3 = interfaceC2244641CmZ;
                                InterfaceC2244641CmZ interfaceC2244641CmZ4 = interfaceC2244641CmZ2;
                                float fFloatValue = f2.floatValue();
                                interfaceC2244641CmZ3.setDialogMarkOffset(fFloatValue);
                                interfaceC2244641CmZ4.setDialogMarkOffset(fFloatValue + 220.0f);
                            }
                        }
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.1Cex
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    NewProfileTransitionDialogManager newProfileTransitionDialogManager = this.a;
                    newProfileTransitionDialogManager.getClass();
                    ALogger.i("TransitionDialogManager", "onAnimEnd");
                    Disposable disposable = newProfileTransitionDialogManager.i;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    newProfileTransitionDialogManager.i = Observable.timer(700L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(newProfileTransitionDialogManager, 16), 3));
                }
            });
            valueAnimatorOfPropertyValuesHolder.start();
            this.g = valueAnimatorOfPropertyValuesHolder;
        }
    }
}
