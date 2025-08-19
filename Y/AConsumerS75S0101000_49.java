package Y;

import X.C2283401EJb;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import io.reactivex.functions.Consumer;

/* loaded from: classes46.dex */
public class AConsumerS75S0101000_49 implements Consumer {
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

    public static final void accept$0(AConsumerS75S0101000_49 aConsumerS75S0101000_49, Object obj) {
        WeakHandler weakHandler = ((C2283401EJb) aConsumerS75S0101000_49.l0).b;
        if (weakHandler != null) {
            ((C2283401EJb) aConsumerS75S0101000_49.l0).b.sendMessage(weakHandler.obtainMessage(aConsumerS75S0101000_49.i1));
        }
    }

    public static final void accept$1(AConsumerS75S0101000_49 aConsumerS75S0101000_49, Object obj) {
        WeakHandler weakHandler;
        if ((obj instanceof Exception) && (weakHandler = ((C2283401EJb) aConsumerS75S0101000_49.l0).b) != null) {
            Message messageObtainMessage = weakHandler.obtainMessage(aConsumerS75S0101000_49.i1);
            messageObtainMessage.obj = obj;
            ((C2283401EJb) aConsumerS75S0101000_49.l0).b.sendMessage(messageObtainMessage);
        }
    }

    public AConsumerS75S0101000_49(C2283401EJb c2283401EJb, int i, int i2) {
        this.$t = i2;
        this.l0 = c2283401EJb;
        this.i1 = i;
    }
}
