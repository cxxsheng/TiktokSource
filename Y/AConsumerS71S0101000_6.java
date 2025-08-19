package Y;

import X.C278660ApJ;
import X.C279570Aqm;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.functions.Consumer;

/* loaded from: classes52.dex */
public class AConsumerS71S0101000_6 implements Consumer {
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
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS71S0101000_6 aConsumerS71S0101000_6, Object obj) {
        C278660ApJ c278660ApJ = (C278660ApJ) aConsumerS71S0101000_6.l0;
        int i = aConsumerS71S0101000_6.i1;
        Throwable th = (Throwable) obj;
        int i2 = c278660ApJ.r;
        if (i2 > 0) {
            c278660ApJ.r = i2 - 1;
            c278660ApJ.LJJIJ(i);
        }
        ALogger.e("MultiRoomIdListProvider", th);
    }

    public static final void accept$1(AConsumerS71S0101000_6 aConsumerS71S0101000_6, Object obj) {
        C279570Aqm c279570Aqm = (C279570Aqm) aConsumerS71S0101000_6.l0;
        int i = aConsumerS71S0101000_6.i1;
        Throwable th = (Throwable) obj;
        int i2 = c279570Aqm.o;
        if (i2 > 0) {
            c279570Aqm.o = i2 - 1;
            c279570Aqm.LJJIJ(i);
        }
        c279570Aqm.s = true;
        ALogger.e("RandomAccessRoomListProvider", th);
    }

    public static final void accept$2(AConsumerS71S0101000_6 aConsumerS71S0101000_6, Object obj) {
        Handler handler = (Handler) aConsumerS71S0101000_6.l0;
        int i = aConsumerS71S0101000_6.i1;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(i);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$3(AConsumerS71S0101000_6 aConsumerS71S0101000_6, Object obj) {
        Handler handler = (Handler) aConsumerS71S0101000_6.l0;
        int i = aConsumerS71S0101000_6.i1;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(i);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public static final void accept$4(AConsumerS71S0101000_6 aConsumerS71S0101000_6, Object obj) {
        Handler handler = (Handler) aConsumerS71S0101000_6.l0;
        int i = aConsumerS71S0101000_6.i1;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(i);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
    }

    public AConsumerS71S0101000_6(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
