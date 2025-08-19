package com.bytedance.android.live.broadcast.preview.v2.scene;

import X.InterfaceC1447470nf4;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OthersComponentViewModel {
    public final Fragment LIZ;
    public final FragmentActivity LIZIZ;
    public final InterfaceC1447470nf4 LIZJ;
    public final CompositeDisposable LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public OthersComponentViewModel(Fragment sceneContext, FragmentActivity activity, InterfaceC1447470nf4 interfaceC1447470nf4) {
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = sceneContext;
        this.LIZIZ = activity;
        this.LIZJ = interfaceC1447470nf4;
        this.LIZLLL = new CompositeDisposable();
        Lazy lazyMainThreadLazy = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 203));
        this.LJ = lazyMainThreadLazy;
        Lazy lazyMainThreadLazy2 = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 206));
        this.LJFF = lazyMainThreadLazy2;
        Lazy lazyMainThreadLazy3 = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 204));
        this.LJI = lazyMainThreadLazy3;
        Lazy lazyMainThreadLazy4 = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 207));
        this.LJII = lazyMainThreadLazy4;
        Lazy lazyMainThreadLazy5 = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 205));
        this.LJIIIIZZ = lazyMainThreadLazy5;
        lazyMainThreadLazy.getValue();
        lazyMainThreadLazy2.getValue();
        lazyMainThreadLazy3.getValue();
        lazyMainThreadLazy4.getValue();
        lazyMainThreadLazy5.getValue();
    }
}
