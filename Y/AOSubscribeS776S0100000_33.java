package Y;

import X.C1682310tlq;
import X.C1682330tls;
import X.C1682380tlx;
import X.C1682420tm1;
import X.C19343610fH;
import com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AOSubscribeS776S0100000_33 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1682330tls> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS776S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS776S0100000_33 aOSubscribeS776S0100000_33, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(new C1682330tls(((C1682380tlx) aOSubscribeS776S0100000_33.l0).getBusinessId()));
        it.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS776S0100000_33 aOSubscribeS776S0100000_33, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ArrayList arrayList = new ArrayList();
        FamiliarFeedCardInsertManager familiarFeedCardInsertManager = FamiliarFeedCardInsertManager.LIZ;
        if (FamiliarFeedCardInsertManager.LIZ(((C1682420tm1) aOSubscribeS776S0100000_33.l0).getBusinessId()) == 0) {
            C19343610fH c19343610fH = C19343610fH.LIZIZ;
            if (c19343610fH.LJIIJJI().isEnable()) {
                Aweme awemeLIZ = c19343610fH.LJIIJJI().LIZ();
                ((C1682420tm1) aOSubscribeS776S0100000_33.l0).getClass();
                C1682310tlq c1682310tlq = new C1682310tlq(awemeLIZ, 10000.0d, ((C1682420tm1) aOSubscribeS776S0100000_33.l0).getBusinessId(), false);
                IMLog.i("可以插入通讯录卡片");
                arrayList.add(c1682310tlq);
            }
        }
        emitter.onNext(new C1682330tls(arrayList, ((C1682420tm1) aOSubscribeS776S0100000_33.l0).getBusinessId()));
        emitter.onComplete();
    }
}
