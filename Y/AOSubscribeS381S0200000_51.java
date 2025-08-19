package Y;

import X.C2352821Gwf;
import com.ixigua.videomanage.entity.CreateVideoItem;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* loaded from: classes48.dex */
public class AOSubscribeS381S0200000_51 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<CreateVideoItem> observableEmitter) {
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

    public static final void subscribe$0(AOSubscribeS381S0200000_51 aOSubscribeS381S0200000_51, ObservableEmitter observableEmitter) {
        C2352821Gwf c2352821Gwf = (C2352821Gwf) aOSubscribeS381S0200000_51.l1;
        CreateVideoItem createVideoItem = (CreateVideoItem) aOSubscribeS381S0200000_51.l0;
        c2352821Gwf.getClass();
        observableEmitter.onNext(C2352821Gwf.FV(createVideoItem));
        observableEmitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS381S0200000_51 aOSubscribeS381S0200000_51, ObservableEmitter observableEmitter) {
        C2352821Gwf c2352821Gwf = (C2352821Gwf) aOSubscribeS381S0200000_51.l1;
        CreateVideoItem createVideoItem = (CreateVideoItem) aOSubscribeS381S0200000_51.l0;
        c2352821Gwf.getClass();
        observableEmitter.onNext(C2352821Gwf.FV(createVideoItem));
        observableEmitter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS381S0200000_51 aOSubscribeS381S0200000_51, ObservableEmitter observableEmitter) {
        C2352821Gwf c2352821Gwf = (C2352821Gwf) aOSubscribeS381S0200000_51.l1;
        CreateVideoItem createVideoItem = (CreateVideoItem) aOSubscribeS381S0200000_51.l0;
        c2352821Gwf.getClass();
        observableEmitter.onNext(C2352821Gwf.FV(createVideoItem));
        observableEmitter.onComplete();
    }

    public AOSubscribeS381S0200000_51(C2352821Gwf c2352821Gwf, CreateVideoItem createVideoItem, int i) {
        this.$t = i;
        this.l1 = c2352821Gwf;
        this.l0 = createVideoItem;
    }
}
