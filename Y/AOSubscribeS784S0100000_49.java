package Y;

import X.C2284821EOn;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* loaded from: classes46.dex */
public class AOSubscribeS784S0100000_49 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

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

    public AOSubscribeS784S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$2(AOSubscribeS784S0100000_49 aOSubscribeS784S0100000_49, ObservableEmitter observableEmitter) {
        ((IPluginService) aOSubscribeS784S0100000_49.l0).preload("com.bytedance.aweme.map.plugin");
    }

    public static final void subscribe$0(AOSubscribeS784S0100000_49 aOSubscribeS784S0100000_49, ObservableEmitter observableEmitter) {
        ((C2284821EOn) aOSubscribeS784S0100000_49.l0).LIZ.LJFF().subscribe(new AConsumerS99S0100000_12(observableEmitter, 4), new AConsumerS116S0100000_29(observableEmitter, 5));
    }

    public static final void subscribe$1(AOSubscribeS784S0100000_49 aOSubscribeS784S0100000_49, ObservableEmitter observableEmitter) {
        C2284821EOn c2284821EOn = (C2284821EOn) aOSubscribeS784S0100000_49.l0;
        c2284821EOn.LIZIZ.LIZ().map(new AFunctionS480S0100000_49(c2284821EOn, 4)).map(new AFunctionS480S0100000_49(c2284821EOn, 5)).subscribe(new AConsumerS293S0200000_49(c2284821EOn, observableEmitter, 3), new AConsumerS293S0200000_49(c2284821EOn, observableEmitter, 0));
    }
}
