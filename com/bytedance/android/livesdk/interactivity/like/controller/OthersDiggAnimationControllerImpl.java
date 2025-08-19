package com.bytedance.android.livesdk.interactivity.like.controller;

import X.AbstractC1609430rsI;
import X.C1608900rrR;
import X.C1609440rsJ;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OthersDiggAnimationControllerImpl extends AbstractC1609430rsI {
    public Disposable LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final float LJ;

    @Override // X.AbstractC1609790rss
    public final void LIZJ() {
        throw null;
    }

    public final void LJ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OthersDiggAnimationControllerImpl(C1608900rrR initializer) {
        super(initializer);
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LJ = C1609440rsJ.LIZ.getValue().floatValue() * 100;
    }

    public final void LIZLLL(int i, long j) {
        this.LIZJ = i;
        if (this.LIZLLL && this.LIZIZ == null) {
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            this.LIZIZ = ObservableCompat.LIZJ(j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 781), 354));
        }
    }
}
