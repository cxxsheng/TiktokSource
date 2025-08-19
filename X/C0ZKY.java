package X;

import android.os.CountDownTimer;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0ZKY, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZKY {
    public CountDownTimerC913260ZlR LIZ = new CountDownTimer() { // from class: X.0ZlR
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                if (C913290ZlU.LIZ.getValue().booleanValue()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b168);
                    C18501076i.LIZ(2);
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public CountDownTimerC913270ZlS LIZIZ = new CountDownTimer() { // from class: X.0ZlS
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                if (C913290ZlU.LIZ.getValue().booleanValue()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b169);
                    C18501076i.LIZ(3);
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public CountDownTimerC913280ZlT LIZJ = new CountDownTimer() { // from class: X.0ZlT
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                if (C913290ZlU.LIZ.getValue().booleanValue()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b16a);
                    C18501076i.LIZ(4);
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
}
