package com.bytedance.android.livesdk.chatroom.vs.video;

import X.C06ZL;
import X.C1637570sbg;
import X.C945080aal;
import Y.ACListenerS41S0100000_3;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VideoPlayControlVisibilityWidget extends LiveRecyclableWidget {
    public final C06ZL a;
    public Observable<Long> b;
    public Disposable c;
    public boolean d;
    public AnimatorSet e;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        zB();
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.e = null;
    }

    public final void zB() {
        Disposable disposable = this.c;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.c = null;
    }

    public final void Ig() {
        List<View> listLx = this.a.lx();
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLx.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.setDuration(300L);
        AnimatorUtilsKt.doOnEnd(animatorSet2, new ALambdaS885S0100000_1(listLx, (List<Long>) 15));
        animatorSet2.playTogether(arrayList);
        animatorSet2.start();
        this.d = false;
    }

    public VideoPlayControlVisibilityWidget(C06ZL callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.d = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Jg(false);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(this, 157));
        }
    }

    public final void Jg(boolean z) {
        List<View> listLx = this.a.lx();
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLx.iterator();
            while (it.hasNext()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), "alpha", 0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.e = animatorSet2;
            animatorSet2.setDuration(300L);
            AnimatorUtilsKt.doOnEnd(animatorSet2, new ALambdaS885S0100000_1(listLx, (List<Long>) 16));
            animatorSet2.playTogether(arrayList);
            animatorSet2.start();
        } else {
            for (View view : listLx) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
            }
        }
        this.d = true;
        Disposable disposableLJII = null;
        this.b = null;
        Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.b = observableTimer.compose(new C945080aal());
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observable = this.b;
        if (observable != null) {
            disposableLJII = RxUtilKt.LJII(observable, new ALambdaS887S0100000_3(this, 661));
        }
        this.c = disposableLJII;
    }
}
