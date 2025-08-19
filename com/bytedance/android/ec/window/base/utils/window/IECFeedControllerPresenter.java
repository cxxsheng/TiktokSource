package com.bytedance.android.ec.window.base.utils.window;

import X.C612100Nsr;
import X.C983203m7;
import android.content.Context;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class IECFeedControllerPresenter {
    public final C612100Nsr LIZ = new C612100Nsr();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 99));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 100));

    public abstract Context LIZIZ();

    public abstract C983203m7 LIZJ();

    public abstract LifecycleOwner LIZLLL();

    public abstract boolean LJ();

    public abstract boolean LJFF();

    public final void LIZ() {
        LIZJ().observe(LIZLLL(), (Observer) this.LIZIZ.getValue());
        LIZLLL().getLifecycle().addObserver((LifecycleObserver) this.LIZJ.getValue());
    }
}
