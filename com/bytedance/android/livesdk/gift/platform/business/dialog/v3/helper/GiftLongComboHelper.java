package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import Y.AConsumerS128S0100000_41;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.gift.model.IGift;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class GiftLongComboHelper {
    public IGift LIZ;
    public long LIZIZ;
    public int LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;

    public final void LIZ() {
        this.LIZ = null;
        this.LIZJ = 0;
        this.LIZIZ = 0L;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void LIZIZ(boolean z) {
        if (!z) {
            this.LIZIZ = 0L;
        }
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.LIZLLL = ObservableCompat.LIZ(0L, 1000L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS916S0100000_32(this, 311), 8), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(124), 8), new Action() { // from class: X.0t4d
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }
}
