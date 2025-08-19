package com.bytedance.android.live.messagewindow.framework.trigger;

import X.AbstractC1626100sJB;
import X.C1637570sbg;
import X.C945080aal;
import X.C959440axv;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.api.messagewindow.trigger.TriggerId;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CARD_MULTI_SHOW_OPT;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class CycleDisplayTrigger extends AbstractC1626100sJB {
    @Override // X.InterfaceC1626220sJN
    public final TriggerId LIZ() {
        return TriggerId.CYCLE_DISPLAY_WITH_LIMITED_TIMES_TRIGGER;
    }

    @Override // X.AbstractC1626100sJB, X.InterfaceC1626220sJN
    public final void startObserve() {
        super.startObserve();
        LIZLLL();
    }

    public final void LIZLLL() {
        long jLongValue;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        if (LIVE_WELFARE_CARD_MULTI_SHOW_OPT.INSTANCE.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C959440axv(this.LIZJ));
        }
        Long l = this.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 60000;
        }
        Observable<Long> observableTimer = Observable.timer(jLongValue, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZLLL = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 53), 41));
    }

    public CycleDisplayTrigger(DataCenter dataCenter, Long l, int i) {
        super(dataCenter, l, i);
    }
}
