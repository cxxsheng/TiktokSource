package Y;

import X.C1449230nhu;
import android.os.Handler;
import android.os.Message;
import io.reactivex.functions.Consumer;

/* loaded from: classes16.dex */
public class AConsumerS72S0101000_22 implements Consumer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS72S0101000_22 aConsumerS72S0101000_22, Object obj) {
        Handler handler = (Handler) aConsumerS72S0101000_22.l0;
        int i = aConsumerS72S0101000_22.i1;
        C1449230nhu c1449230nhu = (C1449230nhu) obj;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(i);
            messageObtainMessage.obj = c1449230nhu.LIZIZ;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$1(AConsumerS72S0101000_22 aConsumerS72S0101000_22, Object obj) {
        Handler handler = (Handler) aConsumerS72S0101000_22.l0;
        int i = aConsumerS72S0101000_22.i1;
        C1449230nhu c1449230nhu = (C1449230nhu) obj;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(i);
            messageObtainMessage.obj = c1449230nhu.LIZIZ;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public AConsumerS72S0101000_22(Handler handler, int i, int i2) {
        this.$t = i2;
        this.l0 = handler;
        this.i1 = i;
    }
}
