package Y;

import X.C0BVR;
import X.C2387151IQc;
import X.C2387161IQd;
import X.C2387261IQn;
import X.C941030aUE;
import X.InterfaceC2387311IQs;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.livesdk.schema.OfficialChannelRoomActionHandler;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import com.bytedance.android.livesdk.schema.model.OfficialRoomSchemaModel;
import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes49.dex */
public class AConsumerS150S0300000_52 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void accept$0(AConsumerS150S0300000_52 aConsumerS150S0300000_52, Object obj) throws Throwable {
        ((RoomActionHandler) aConsumerS150S0300000_52.l0).lambda$handle$0((RoomSchemaMode) aConsumerS150S0300000_52.l1, (Context) aConsumerS150S0300000_52.l2, (C0BVR) obj);
    }

    public static final void accept$1(AConsumerS150S0300000_52 aConsumerS150S0300000_52, Object obj) {
        ((OfficialChannelRoomActionHandler) aConsumerS150S0300000_52.l0).lambda$handle$0((Context) aConsumerS150S0300000_52.l1, (OfficialRoomSchemaModel) aConsumerS150S0300000_52.l2, (C941030aUE) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Throwable {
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
        }
    }

    public static final void accept$2(AConsumerS150S0300000_52 aConsumerS150S0300000_52, Object obj) {
        Disposable disposable = (Disposable) ((HashMap) ((C2387151IQc) aConsumerS150S0300000_52.l2).LIZ).get(((C2387261IQn) aConsumerS150S0300000_52.l0).LIZ.getIdentifier());
        if (disposable != null) {
            disposable.dispose();
        }
        ((HashMap) ((C2387151IQc) aConsumerS150S0300000_52.l2).LIZ).remove(((C2387261IQn) aConsumerS150S0300000_52.l0).LIZ.getIdentifier());
        C2387151IQc c2387151IQc = (C2387151IQc) aConsumerS150S0300000_52.l2;
        if (c2387151IQc.LIZJ) {
            ((InterfaceC2387311IQs) aConsumerS150S0300000_52.l1).retry(8);
            return;
        }
        ((LinkedList) c2387151IQc.LIZIZ).add(new Pair(((C2387261IQn) aConsumerS150S0300000_52.l0).LIZ.getIdentifier(), (InterfaceC2387311IQs) aConsumerS150S0300000_52.l1));
    }

    public static final void accept$3(AConsumerS150S0300000_52 aConsumerS150S0300000_52, Object obj) {
        Disposable disposable = (Disposable) ((HashMap) ((C2387161IQd) aConsumerS150S0300000_52.l2).LIZ).get(((C2387261IQn) aConsumerS150S0300000_52.l0).LIZ.getIdentifier());
        if (disposable != null) {
            disposable.dispose();
        }
        ((HashMap) ((C2387161IQd) aConsumerS150S0300000_52.l2).LIZ).remove(((C2387261IQn) aConsumerS150S0300000_52.l0).LIZ.getIdentifier());
        InterfaceC2387311IQs interfaceC2387311IQs = (InterfaceC2387311IQs) aConsumerS150S0300000_52.l1;
        ((C2387161IQd) aConsumerS150S0300000_52.l2).getClass();
        interfaceC2387311IQs.retry(1);
    }

    public AConsumerS150S0300000_52(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj3;
        this.l2 = obj;
    }
}
