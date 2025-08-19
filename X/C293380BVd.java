package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293380BVd extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public static final Long d = new SettingKey<Long>() { // from class: X.04Vt
        {
            Long.valueOf(PageSessionHandleDelay.DEFAULT);
        }
    }.getValue();
    public final DataCenter b;
    public HandlerC293390BVe c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_mention_chat_show_in_public_screen";
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return 0;
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        this.b.removeObserver(this);
        HandlerC293390BVe handlerC293390BVe = this.c;
        if (handlerC293390BVe != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC293390BVe, null);
        }
        this.c = null;
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0BVe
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
        QmiHandler.setName2(transmitHandler, "LiveShowMentionMessage_onBind");
        this.c = (HandlerC293390BVe) transmitHandler;
        this.b.observe("data_mention_message_show_in_public_screen", this);
    }

    public C293380BVd(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1342535624 && key.equals("data_mention_message_show_in_public_screen")) {
                LJFF(1);
                HandlerC293390BVe handlerC293390BVe = this.c;
                if (handlerC293390BVe != null) {
                    QmiHandler.removeMessages2(handlerC293390BVe, 1009);
                }
                HandlerC293390BVe handlerC293390BVe2 = this.c;
                if (handlerC293390BVe2 != null) {
                    Long DURATION_TIME_IN_MS = d;
                    Intrinsics.checkNotNullExpressionValue(DURATION_TIME_IN_MS, "DURATION_TIME_IN_MS");
                    handlerC293390BVe2.sendEmptyMessageDelayed(1009, DURATION_TIME_IN_MS.longValue());
                }
            }
        }
    }
}
