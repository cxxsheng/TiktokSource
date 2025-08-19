package Y;

import com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo;
import com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.MixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AOSubscribeS91S0101000_33 implements ObservableOnSubscribe {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Aweme> observableEmitter) {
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

    public static final void subscribe$0(AOSubscribeS91S0101000_33 aOSubscribeS91S0101000_33, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = ArraysKt___ArraysKt.getOrNull(((AbsAggregatedRepo) aOSubscribeS91S0101000_33.l0).LJII, aOSubscribeS91S0101000_33.i1);
        if (orNull != null) {
            it.onNext(orNull);
        } else {
            it.onError(new Exception("load failed"));
        }
    }

    public static final void subscribe$1(AOSubscribeS91S0101000_33 aOSubscribeS91S0101000_33, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = ArraysKt___ArraysKt.getOrNull(((InfiniteMixFeedRepository) aOSubscribeS91S0101000_33.l0).LJIIJ, aOSubscribeS91S0101000_33.i1);
        if (orNull != null) {
            it.onNext(orNull);
        } else {
            it.onError(new Exception("load failed"));
        }
    }

    public static final void subscribe$2(AOSubscribeS91S0101000_33 aOSubscribeS91S0101000_33, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = ArraysKt___ArraysKt.getOrNull(((MixFeedRepository) aOSubscribeS91S0101000_33.l0).LJIIJ, aOSubscribeS91S0101000_33.i1);
        if (orNull != null) {
            it.onNext(orNull);
        } else {
            it.onError(new Exception("load failed"));
        }
    }

    public static final void subscribe$3(AOSubscribeS91S0101000_33 aOSubscribeS91S0101000_33, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object orNull = ArraysKt___ArraysKt.getOrNull(((PlayletFeedRepository) aOSubscribeS91S0101000_33.l0).LJIIJ, aOSubscribeS91S0101000_33.i1);
        if (orNull != null) {
            it.onNext(orNull);
        } else {
            it.onError(new Exception("load failed"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS91S0101000_33(Object obj, AbsAggregatedRepo<T> absAggregatedRepo, int i) {
        this.$t = i;
        this.l0 = obj;
        this.i1 = absAggregatedRepo;
    }
}
