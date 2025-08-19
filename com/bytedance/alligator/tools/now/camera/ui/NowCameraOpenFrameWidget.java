package com.bytedance.alligator.tools.now.camera.ui;

import X.C1773090w8G;
import Y.AConsumerS122S0100000_35;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.runtime.util.MomentCameraEventBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowCameraOpenFrameWidget implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final ImageView b;
    public Disposable c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a.getLifecycle().removeObserver(this);
    }

    public final void LIZ() {
        ImageView imageView = this.b;
        if (imageView != null) {
            C1773090w8G.LIZ(imageView);
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = MomentCameraEventBus.LIZ(1).take(1L).onErrorReturnItem(Unit.INSTANCE).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 85), 6), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(18), 6));
    }

    public NowCameraOpenFrameWidget(LifecycleOwner lifecycleOwner, ImageView imageView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = imageView;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
