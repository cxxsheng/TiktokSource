package com.bytedance.android.live.profile.usecase;

import X.C955110aqw;
import X.C955810as4;
import X.InterfaceC956700atV;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS143S0300000_22;
import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewProfileEnterExitUseCase {
    public final InterfaceC956700atV LIZ;
    public final PropertyOwner<C955810as4> LIZIZ;
    public View LIZJ;
    public ProfileCustomSkin.Panel LIZLLL;
    public final List<Observable<Object>> LJ;
    public Disposable LJFF;
    public Animator LJI;
    public Animator LJII;
    public final Lazy LJIIIIZZ;

    public final ProfileMonitor LJ() {
        return (ProfileMonitor) this.LJIIIIZZ.getValue();
    }

    public static List LJFF(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Double d = (Double) it.next();
                if (d != null) {
                    d.doubleValue();
                    arrayList.add(Float.valueOf((float) d.doubleValue()));
                }
            }
        }
        return arrayList;
    }

    public static Interpolator LIZLLL(List list) {
        boolean z;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        if (list.size() != 4) {
            return new AccelerateDecelerateInterpolator();
        }
        if (list.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            objValueOf = list.get(0);
        } else {
            objValueOf = Float.valueOf(0.0f);
        }
        float fFloatValue = ((Number) objValueOf).floatValue();
        if (1 < list.size()) {
            objValueOf2 = list.get(1);
        } else {
            objValueOf2 = Float.valueOf(0.0f);
        }
        float fFloatValue2 = ((Number) objValueOf2).floatValue();
        if (2 < list.size()) {
            objValueOf3 = list.get(2);
        } else {
            objValueOf3 = Float.valueOf(0.0f);
        }
        float fFloatValue3 = ((Number) objValueOf3).floatValue();
        if (3 < list.size()) {
            objValueOf4 = list.get(3);
        } else {
            objValueOf4 = Float.valueOf(0.0f);
        }
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(fFloatValue, fFloatValue2, fFloatValue3, ((Number) objValueOf4).floatValue());
        Intrinsics.checkNotNull(interpolatorCreate);
        return interpolatorCreate;
    }

    public NewProfileEnterExitUseCase(InterfaceC956700atV profileViewModel, PropertyOwner<C955810as4> enterExitState) {
        Intrinsics.checkNotNullParameter(profileViewModel, "profileViewModel");
        Intrinsics.checkNotNullParameter(enterExitState, "enterExitState");
        this.LIZ = profileViewModel;
        this.LIZIZ = enterExitState;
        this.LJ = new ArrayList();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 354));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.ValueAnimator LIZIZ(com.bytedance.android.live.base.model.user.ProfileCustomSkin.Panel r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.usecase.NewProfileEnterExitUseCase.LIZIZ(com.bytedance.android.live.base.model.user.ProfileCustomSkin$Panel, boolean):android.animation.ValueAnimator");
    }

    public final ValueAnimator LIZJ(boolean z, boolean z2) {
        float width;
        float height;
        float height2 = 0.0f;
        if (z) {
            if (this.LIZ.LLIIIL() && !z2) {
                ALogger.i("NewUserProfile", "默认，ofPropertyValuesHolder: 竖屏进场");
                PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[1];
                Keyframe[] keyframeArr = new Keyframe[2];
                View view = this.LIZJ;
                if (view != null) {
                    height = view.getHeight();
                } else {
                    height = 0.0f;
                }
                keyframeArr[0] = Keyframe.ofFloat(0.0f, height);
                Keyframe keyframeOfFloat = Keyframe.ofFloat(1.0f, 0.0f);
                keyframeOfFloat.setInterpolator(new DecelerateInterpolator());
                keyframeArr[1] = keyframeOfFloat;
                propertyValuesHolderArr[0] = PropertyValuesHolder.ofKeyframe("value", keyframeArr);
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderArr);
                if (valueAnimatorOfPropertyValuesHolder != null) {
                    valueAnimatorOfPropertyValuesHolder.setDuration(150L);
                }
                Intrinsics.checkNotNull(valueAnimatorOfPropertyValuesHolder);
                return valueAnimatorOfPropertyValuesHolder;
            }
        } else if (this.LIZ.LLIIIL() && !z2) {
            ALogger.i("NewUserProfile", "默认，ofPropertyValuesHolder: 竖屏出场");
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[1];
            Keyframe[] keyframeArr2 = new Keyframe[2];
            keyframeArr2[0] = Keyframe.ofFloat(0.0f, 0.0f);
            View view2 = this.LIZJ;
            if (view2 != null) {
                height2 = view2.getHeight();
            }
            Keyframe keyframeOfFloat2 = Keyframe.ofFloat(1.0f, height2);
            keyframeOfFloat2.setInterpolator(new DecelerateInterpolator());
            keyframeArr2[1] = keyframeOfFloat2;
            propertyValuesHolderArr2[0] = PropertyValuesHolder.ofKeyframe("value", keyframeArr2);
            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderArr2);
            if (valueAnimatorOfPropertyValuesHolder2 != null) {
                valueAnimatorOfPropertyValuesHolder2.setDuration(150L);
            }
            Intrinsics.checkNotNull(valueAnimatorOfPropertyValuesHolder2);
            return valueAnimatorOfPropertyValuesHolder2;
        }
        if (z) {
            if (!this.LIZ.LLIIIL() || z2) {
                ALogger.i("NewUserProfile", "默认，ofPropertyValuesHolder: 横屏进场");
                PropertyValuesHolder[] propertyValuesHolderArr3 = new PropertyValuesHolder[1];
                Keyframe[] keyframeArr3 = new Keyframe[2];
                View view3 = this.LIZJ;
                if (view3 != null) {
                    width = view3.getWidth();
                } else {
                    width = 0.0f;
                }
                keyframeArr3[0] = Keyframe.ofFloat(0.0f, width);
                Keyframe keyframeOfFloat3 = Keyframe.ofFloat(1.0f, 0.0f);
                keyframeOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
                keyframeArr3[1] = keyframeOfFloat3;
                propertyValuesHolderArr3[0] = PropertyValuesHolder.ofKeyframe("value", keyframeArr3);
                ValueAnimator valueAnimatorOfPropertyValuesHolder3 = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderArr3);
                if (valueAnimatorOfPropertyValuesHolder3 != null) {
                    valueAnimatorOfPropertyValuesHolder3.setDuration(300L);
                }
                Intrinsics.checkNotNull(valueAnimatorOfPropertyValuesHolder3);
                return valueAnimatorOfPropertyValuesHolder3;
            }
        } else if (!this.LIZ.LLIIIL() || z2) {
            ALogger.i("NewUserProfile", "默认，ofPropertyValuesHolder: 横屏出场");
            PropertyValuesHolder[] propertyValuesHolderArr4 = new PropertyValuesHolder[1];
            Keyframe[] keyframeArr4 = new Keyframe[2];
            keyframeArr4[0] = Keyframe.ofFloat(0.0f, 0.0f);
            View view4 = this.LIZJ;
            if (view4 != null) {
                height2 = view4.getWidth();
            }
            Keyframe keyframeOfFloat4 = Keyframe.ofFloat(1.0f, height2);
            keyframeOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
            keyframeArr4[1] = keyframeOfFloat4;
            propertyValuesHolderArr4[0] = PropertyValuesHolder.ofKeyframe("value", keyframeArr4);
            ValueAnimator valueAnimatorOfPropertyValuesHolder4 = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderArr4);
            if (valueAnimatorOfPropertyValuesHolder4 != null) {
                valueAnimatorOfPropertyValuesHolder4.setDuration(300L);
            }
            Intrinsics.checkNotNull(valueAnimatorOfPropertyValuesHolder4);
            return valueAnimatorOfPropertyValuesHolder4;
        }
        return new ValueAnimator();
    }

    public final void LIZ(View view, ProfileCustomSkin.Panel panel, Function0<Unit> function0) {
        ALogger.i("NewUserProfile", "profile enter");
        this.LIZJ = view;
        this.LIZLLL = panel;
        if (!C955110aqw.LIZ.getValue().LIZ()) {
            if (view != null) {
                view.setVisibility(0);
            }
            function0.invoke();
            return;
        }
        ProfileMonitor profileMonitorLJ = LJ();
        if (profileMonitorLJ != null) {
            profileMonitorLJ.LJIIIIZZ(TimeType.PrepareEnterAnim);
        }
        this.LIZIZ.LIZJ(new C955810as4(EnterExitStateType.WILL_ENTER));
        Single list = Observable.merge(this.LJ).toList();
        Long value = new SettingKey<Long>() { // from class: X.04SH
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJFF = list.timeout(Math.max(value.longValue(), 0L), TimeUnit.MILLISECONDS).doOnError(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 123), 36)).onErrorReturnItem(CollectionsKt__CollectionsKt.emptyList()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS143S0300000_22(view, this, function0, 0));
    }
}
