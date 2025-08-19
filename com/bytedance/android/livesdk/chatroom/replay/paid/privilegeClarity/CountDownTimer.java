package com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity;

import X.C071I;
import X.C18365071c;
import X.InterfaceC1632220sT3;
import Y.AActionS606S0100000_48;
import Y.AConsumerS135S0100000_48;
import Y.AObjectS183S0100000_48;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CountDownTimer {
    public Function0<Unit> LIZIZ;
    public Disposable LIZJ;
    public boolean LIZLLL;
    public C071I LJ;
    public final MutableLiveData<Integer> LIZ = new MutableLiveData<>(0);
    public final AObjectS183S0100000_48 LJFF = new AObjectS183S0100000_48(this, 0);

    public final void LIZ() {
        C18365071c c18365071c;
        NextLiveData<Boolean> nextLiveData;
        C071I c071i = this.LJ;
        if (c071i != null && (c18365071c = c071i.LJIIIZ) != null && (nextLiveData = c18365071c.LJFF) != null) {
            nextLiveData.removeObserver(this.LJFF);
        }
        this.LJ = null;
        this.LIZ.setValue(0);
        this.LIZIZ = null;
        this.LIZLLL = false;
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
    }

    public final void LIZIZ() {
        Integer value = this.LIZ.getValue();
        if (value != null && value.intValue() >= 1 && !this.LIZLLL && this.LIZIZ != null) {
            Disposable disposable = this.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZJ = Observable.timer(1L, TimeUnit.SECONDS).repeatUntil(new InterfaceC1632220sT3() { // from class: X.1CdF
                @Override // X.InterfaceC1632220sT3
                public final boolean getAsBoolean() {
                    Integer value2 = this.a.LIZ.getValue();
                    if (value2 != null && value2.intValue() >= 1) {
                        return false;
                    }
                    return true;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 17), 4), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 18), 4), new AActionS606S0100000_48(this, 0));
            this.LIZLLL = true;
        }
    }

    public final void LIZJ(int i, C071I session, Function0<Unit> endTask) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(endTask, "endTask");
        LIZ();
        this.LIZ.setValue(Integer.valueOf(i));
        this.LIZIZ = endTask;
        this.LJ = session;
        session.LJIIIZ.LJFF.observeForever(this.LJFF);
        if (Intrinsics.areEqual(session.LJIIIZ.LJFF.getValue(), Boolean.TRUE)) {
            LIZIZ();
        }
    }
}
