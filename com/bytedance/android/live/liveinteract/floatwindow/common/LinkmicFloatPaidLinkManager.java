package com.bytedance.android.live.liveinteract.floatwindow.common;

import X.C04OI;
import X.C0AZZ;
import X.InterfaceC315490CIe;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* loaded from: classes52.dex */
public final class LinkmicFloatPaidLinkManager {
    public long LIZ;
    public long LIZIZ;
    public Disposable LIZJ;
    public final CopyOnWriteArrayList<InterfaceC315490CIe> LIZLLL = new CopyOnWriteArrayList<>();

    public final void LIZ() {
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.LIZJ = ObservableCompat.LIZ(0L, 1000L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 126), 58));
    }

    public final void LIZIZ(Long l, boolean z) {
        long j = this.LIZIZ;
        if (j < 1000) {
            if (z) {
                C0AZZ.LIZIZ(j, this.LIZ);
            } else {
                C0AZZ.LIZ(j, this.LIZ, l);
            }
            String str = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LJLJI(0, Boolean.TRUE);
        }
    }
}
