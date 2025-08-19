package Y;

import com.ss.android.ugc.aweme.shortvideo.scan.base.BasePreloadAction;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AOSubscribeS785S0100000_50 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<T> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS785S0100000_50(BasePreloadAction basePreloadAction, BasePreloadAction<T> basePreloadAction2) {
        this.$t = basePreloadAction2;
        this.l0 = basePreloadAction;
    }

    public static final void subscribe$0(AOSubscribeS785S0100000_50 aOSubscribeS785S0100000_50, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ((BasePreloadAction) aOSubscribeS785S0100000_50.l0).LIZIZ(emitter);
    }

    public static final void subscribe$1(AOSubscribeS785S0100000_50 aOSubscribeS785S0100000_50, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ((BasePreloadAction) aOSubscribeS785S0100000_50.l0).LIZIZ(emitter);
    }
}
