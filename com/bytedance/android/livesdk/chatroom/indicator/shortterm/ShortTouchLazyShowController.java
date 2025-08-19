package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import X.C1627350sLC;
import X.C1627370sLE;
import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShortTouchLazyShowController {
    public final C1627350sLC LIZ;
    public final String LIZIZ;
    public final Vector<Integer> LIZJ;
    public final Vector<C1627370sLE> LIZLLL;

    public final void LIZ() {
        this.LIZJ.clear();
        if (this.LIZLLL.size() == 0) {
            return;
        }
        try {
            for (C1627370sLE c1627370sLE : this.LIZLLL) {
                C1627350sLC c1627350sLC = this.LIZ;
                Intrinsics.checkNotNull(c1627370sLE);
                c1627350sLC.Bx(c1627370sLE);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public ShortTouchLazyShowController(C1627350sLC shortTermIndicatorManager) {
        Intrinsics.checkNotNullParameter(shortTermIndicatorManager, "shortTermIndicatorManager");
        this.LIZ = shortTermIndicatorManager;
        this.LIZIZ = "ShortTouchLazyShowController";
        this.LIZJ = new Vector<>();
        this.LIZLLL = new Vector<>();
        new CompositeDisposable().add(Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 163), 114)));
    }
}
