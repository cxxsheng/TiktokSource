package Y;

import X.C904050ZRw;
import X.C921580Zyr;
import android.net.Uri;
import com.bytedance.android.live.broadcastgame.xplay.perf.XplayPerfPanelView;
import com.bytedance.android.livesdk.gecko.offline.OfflineFactory;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui.ChatCarnivalView;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AOSubscribeS770S0100000_22 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C904050ZRw> observableEmitter) {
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
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$3(AOSubscribeS770S0100000_22 aOSubscribeS770S0100000_22, ObservableEmitter observableEmitter) {
        ((C921580Zyr) aOSubscribeS770S0100000_22.l0).LIZIZ = observableEmitter;
    }

    public AOSubscribeS770S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS770S0100000_22 aOSubscribeS770S0100000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((XplayPerfPanelView) aOSubscribeS770S0100000_22.l0).getClass();
        throw null;
    }

    public static final void subscribe$1(AOSubscribeS770S0100000_22 aOSubscribeS770S0100000_22, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        File bigFile = OfflineFactory.INSTANCE.getBigFile(((ChatCarnivalView) aOSubscribeS770S0100000_22.l0).r);
        if (bigFile != null) {
            emitter.onNext(Uri.fromFile(bigFile));
        } else {
            emitter.onNext(Uri.parse(((ChatCarnivalView) aOSubscribeS770S0100000_22.l0).r));
        }
        emitter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS770S0100000_22 aOSubscribeS770S0100000_22, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        File bigFile = OfflineFactory.INSTANCE.getBigFile(((ChatCarnivalView) aOSubscribeS770S0100000_22.l0).q);
        if (bigFile != null) {
            emitter.onNext(Uri.fromFile(bigFile));
        } else {
            emitter.onNext(Uri.parse(((ChatCarnivalView) aOSubscribeS770S0100000_22.l0).q));
        }
        emitter.onComplete();
    }
}
