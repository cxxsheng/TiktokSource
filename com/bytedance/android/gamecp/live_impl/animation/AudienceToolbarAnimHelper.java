package com.bytedance.android.gamecp.live_impl.animation;

import X.AnonymousClass1208;
import X.C1791270wba;
import X.C19650511ng;
import X.C19693111uY;
import X.C19699211vX;
import X.C19702811w7;
import X.C965620b7t;
import X.InterfaceC1162204Zt;
import Y.AConsumerS126S0100000_39;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AudienceToolbarAnimHelper {
    public final View LIZ;
    public final String LIZIZ;
    public final ILiveRoomControllerProvider.ProviderSource LIZJ;
    public final String LIZLLL;
    public ImageView LJ;
    public HSImageView LJFF;
    public HSImageView LJI;
    public HSImageView LJII;
    public C19699211vX LJIIIIZZ;
    public final CardAnimationControllerPreView LJIIIZ;
    public Disposable LJIIJ;
    public final CompositeDisposable LJIIJJI;

    public static boolean LIZ() {
        if (C19702811w7.LIZ.getValue().LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (!HostProxy.getHostService().getLiveService().shouldRegisterAnimationListener(this.LIZIZ, this.LIZJ.name())) {
            this.LJIIJJI.add(Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 343), 79)));
        }
    }

    public final void LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        if (LIZ() && C1791270wba.LIZ()) {
            LIZIZ();
        }
        C19699211vX c19699211vX = this.LJIIIIZZ;
        if (c19699211vX != null && (interfaceC1162204ZtEl1 = c19699211vX.el1()) != null && (observableOnValueChanged = interfaceC1162204ZtEl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 346), 79))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.LJIIJJI);
        }
    }

    public final void LIZLLL() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -8.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -8.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(434L);
        rotateAnimation.setStartOffset(150L);
        rotateAnimation.setInterpolator(new Interpolator() { // from class: X.11wE
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2;
                float f3;
                if (0.0f <= f && f <= 0.26958525f) {
                    return (f * 434.0f) / 117;
                }
                if (0.26958525f <= f && f <= 0.5391705f) {
                    f2 = 3;
                    f3 = (f * 868.0f) / 117;
                } else {
                    if (0.5391705f <= f && f <= 0.76958525f) {
                        return (f * 8.68f) - 5.68f;
                    }
                    f2 = 4.34f;
                    f3 = f * 4.34f;
                }
                return f2 - f3;
            }
        });
        rotateAnimation.setFillAfter(true);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, 8.0f);
        translateAnimation2.setDuration(183L);
        translateAnimation2.setStartOffset(500L);
        translateAnimation2.setFillAfter(true);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(rotateAnimation);
        animationSet.addAnimation(translateAnimation2);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.11vp
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                C19699211vX c19699211vX;
                InterfaceC1162304Zu interfaceC1162304Zu;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C19699211vX c19699211vX2 = this.a.LJIIIIZZ;
                if (c19699211vX2 != null && !c19699211vX2.isCleared() && (c19699211vX = this.a.LJIIIIZZ) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c19699211vX.n.LIZ(c19699211vX, C19699211vX.V0[10])) != null) {
                    interfaceC1162304Zu.setValue(Boolean.FALSE);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                C19699211vX c19699211vX;
                InterfaceC1162304Zu interfaceC1162304Zu;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C19699211vX c19699211vX2 = this.a.LJIIIIZZ;
                if (c19699211vX2 != null && !c19699211vX2.isCleared() && (c19699211vX = this.a.LJIIIIZZ) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c19699211vX.n.LIZ(c19699211vX, C19699211vX.V0[10])) != null) {
                    interfaceC1162304Zu.setValue(Boolean.TRUE);
                }
            }
        });
        ImageView imageView = this.LJ;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvStatic");
            imageView = null;
        }
        imageView.startAnimation(animationSet);
    }

    public final void LIZJ() {
        Boolean boolValueOf;
        long jLIZ;
        if (!LIZ()) {
            LIZLLL();
            return;
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.LIZLLL;
        String str2 = this.LIZIZ;
        String strName = this.LIZJ.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null) {
            boolValueOf = Boolean.valueOf(roomContextLIZIZ.A);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            roomContextLIZIZ.A = true;
        }
        C965620b7t value = new SettingKey<C965620b7t>() { // from class: X.11w6
            {
                new C965620b7t(0, 0, true);
                new C965620b7t(0, 0, true);
            }
        }.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startEnterAnimaInterval config:");
        sb.append(value);
        ALogger.d("degrade_opt", StringBuilderCache.release(sb));
        if (value.LIZIZ()) {
            int iLIZ = C19702811w7.LIZ.getValue().LIZ();
            if (value.LIZJ() > 0) {
                iLIZ = value.LIZJ();
            }
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                jLIZ = value.LIZ();
            } else {
                jLIZ = iLIZ;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startEnterAnimaInterval initialDelay:");
            sb2.append(jLIZ);
            sb2.append(",timeSpan:");
            sb2.append(iLIZ);
            ALogger.d("degrade_opt", StringBuilderCache.release(sb2));
            if (this.LJIIJ == null) {
                Observable<Long> observableObserveOn = Observable.interval(jLIZ, iLIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
                final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 344);
                this.LJIIJ = observableObserveOn.filter(new Predicate(aLambdaS923S0100000_39) { // from class: X.11w3
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS923S0100000_39, "function");
                        this.a = aLambdaS923S0100000_39;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 345), 79), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(148), 79));
            }
        }
    }

    public AudienceToolbarAnimHelper(View itemView, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source, String roomId) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = itemView;
        this.LIZIZ = uniqueKey;
        this.LIZJ = source;
        this.LIZLLL = roomId;
        this.LJIIIZ = C19693111uY.LIZ.LIZ(this.LIZLLL, this.LIZIZ, this.LIZJ);
        this.LJIIJJI = new CompositeDisposable();
    }
}
