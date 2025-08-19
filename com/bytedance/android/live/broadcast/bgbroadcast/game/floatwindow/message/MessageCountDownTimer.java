package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message;

import X.AbstractC1457100nub;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class MessageCountDownTimer {
    public static final /* synthetic */ int LIZJ = 0;
    public final AbstractC1457100nub LIZ;
    public final CompositeDisposable LIZIZ;

    public void LIZ(long j) {
    }

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public MessageCountDownTimer(AbstractC1457100nub lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = lifecycle;
        this.LIZIZ = new CompositeDisposable();
    }
}
