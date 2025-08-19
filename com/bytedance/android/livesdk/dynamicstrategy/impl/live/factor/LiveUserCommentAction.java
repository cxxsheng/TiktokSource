package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.HandlerC789750Uri;
import Y.AConsumerS106S0100000_19;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LiveUserCommentAction extends AbstractC1620380s9x<Integer> {
    public static final Long d = new SettingKey<Long>() { // from class: X.04Vx
        {
            Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }.getValue();
    public Disposable b;
    public HandlerC789750Uri c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_user_comment";
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return 0;
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        HandlerC789750Uri handlerC789750Uri = this.c;
        if (handlerC789750Uri != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC789750Uri, null);
        }
        this.c = null;
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0Uri
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1009) {
                        this.r.LJFF(0);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveUserCommentAction_onBind");
        this.c = (HandlerC789750Uri) transmitHandler;
        this.b = RxBus.LIZJ().LIZIZ(SendCommentResult.class).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 43), 16));
    }
}
