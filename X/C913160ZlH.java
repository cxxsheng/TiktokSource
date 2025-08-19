package X;

import Y.AConsumerS109S0100000_22;
import android.graphics.drawable.Animatable;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.AnimationStatus;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ZlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913160ZlH {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.android.live.core.utils.AnimationStatus] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0ZlJ] */
    public static C913180ZlJ LIZ(final Function0 onStart, final Function0 onEnd, final Function0 onFailure) {
        final HSImageView hSImageView = null;
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AnimationStatus.IDLE;
        Long value = new SettingKey<Long>() { // from class: X.0ZlI
        }.getValue();
        Intrinsics.checkNotNull(value);
        RxUtilKt.LIZIZ(Observable.timer(value.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS492S0200000_19(objectRef, (Ref.ObjectRef<com.bytedance.android.gamecp.common.utils.AnimationStatus>) null, (Function1<? super String, Unit>) 5), 8)), null);
        final Object[] objArr = 0 == true ? 1 : 0;
        return new BaseControllerListener<Object>() { // from class: X.0ZlJ
            /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.live.core.utils.AnimationStatus] */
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
                    final Function1<Integer, Unit> function1 = objArr;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0ZlK
                        public int a = -1;

                        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.live.core.utils.AnimationStatus] */
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                            objectRef2.element = AnimationStatus.START;
                            function0.invoke();
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.live.core.utils.AnimationStatus] */
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                            objectRef2.element = AnimationStatus.END;
                            HSImageView hSImageView3 = hSImageView2;
                            if (hSImageView3 != null) {
                                hSImageView3.setController(null);
                            }
                            function02.invoke();
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.live.core.utils.AnimationStatus] */
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                            objectRef2.element = AnimationStatus.ANIMATION;
                            if (i < this.a) {
                                ((AnimatedDrawable2) animatable).stop();
                            }
                            Function1<Integer, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(Integer.valueOf(i));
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
