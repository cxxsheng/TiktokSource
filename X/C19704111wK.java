package X;

import Y.AConsumerS126S0100000_39;
import android.graphics.drawable.Animatable;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.AnimationStatus;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.11wK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19704111wK {
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.android.gamecp.common.utils.AnimationStatus] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0sJz] */
    public static final C1626600sJz LIZ(final Function0 onStart, final Function0 onEnd, final Function1 function1, final Function0 onFailure, final HSImageView hSImageView, CompositeDisposable compositeDisposable, Function1 function12) {
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AnimationStatus.IDLE;
        Long value = new SettingKey<Long>() { // from class: X.0Znz
        }.getValue();
        if (compositeDisposable != null) {
            Intrinsics.checkNotNull(value);
            AnonymousClass1208.LIZ(Observable.timer(value.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS492S0200000_19(objectRef, (Ref.ObjectRef<AnimationStatus>) function12, (Function1<? super String, Unit>) 2), 68)), compositeDisposable);
        }
        return new BaseControllerListener<Object>() { // from class: X.0sJz
            /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.gamecp.common.utils.AnimationStatus] */
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                objectRef.element = AnimationStatus.FAIL;
                HSImageView hSImageView2 = hSImageView;
                if (hSImageView2 != null) {
                    hSImageView2.setController(null);
                }
                onFailure.invoke();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                if (animatable instanceof AnimatedDrawable2) {
                    final Ref.ObjectRef<AnimationStatus> objectRef2 = objectRef;
                    final Function0<Unit> function0 = onStart;
                    final HSImageView hSImageView2 = hSImageView;
                    final Function0<Unit> function02 = onEnd;
                    final Function1<Integer, Unit> function13 = function1;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0sJy
                        public int a = -1;

                        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.gamecp.common.utils.AnimationStatus] */
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                            objectRef2.element = AnimationStatus.START;
                            function0.invoke();
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.gamecp.common.utils.AnimationStatus] */
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                            objectRef2.element = AnimationStatus.END;
                            HSImageView hSImageView3 = hSImageView2;
                            if (hSImageView3 != null) {
                                hSImageView3.setController(null);
                            }
                            function02.invoke();
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.gamecp.common.utils.AnimationStatus] */
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                            objectRef2.element = AnimationStatus.ANIMATION;
                            if (i < this.a) {
                                ((AnimatedDrawable2) animatable).stop();
                            }
                            Function1<Integer, Unit> function14 = function13;
                            if (function14 != null) {
                                function14.invoke(Integer.valueOf(i));
                            }
                            this.a = i;
                        }
                    });
                }
                if (animatable != null) {
                    animatable.start();
                }
            }
        };
    }
}
