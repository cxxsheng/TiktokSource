package Y;

import X.C1407900mdF;
import X.C2381611I4u;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* loaded from: classes49.dex */
public class AOSubscribeS787S0100000_52 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    public static final void subscribe$0(AOSubscribeS787S0100000_52 aOSubscribeS787S0100000_52, ObservableEmitter observableEmitter) {
        RoomActionHandler.lambda$enterRoomAsyncForUserNew$12((C1407900mdF) aOSubscribeS787S0100000_52.l0, observableEmitter);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS787S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS787S0100000_52 aOSubscribeS787S0100000_52, ObservableEmitter observableEmitter) {
        observableEmitter.onNext(C2381611I4u.LJIIJ(((C2381611I4u) aOSubscribeS787S0100000_52.l0).s));
        observableEmitter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS787S0100000_52 aOSubscribeS787S0100000_52, ObservableEmitter observableEmitter) {
        observableEmitter.onNext(C2381611I4u.LJIIJ(((C2381611I4u) aOSubscribeS787S0100000_52.l0).f5017t));
        observableEmitter.onComplete();
    }
}
