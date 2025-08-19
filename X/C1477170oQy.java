package X;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.keva.Keva;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0oQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477170oQy {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva repo = Keva.getRepo("lynx_common_cache");
        long j = Keva.getRepo("lynx_cache_valid_time").getLong(key, 0L);
        if (j > System.currentTimeMillis() / 1000) {
            return TuplesKt.to(Boolean.TRUE, repo.getString(key, null));
        }
        if (j == 0) {
            return TuplesKt.to(Boolean.TRUE, null);
        }
        return TuplesKt.to(Boolean.FALSE, null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, io.reactivex.internal.disposables.EmptyDisposable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
    public static void LIZIZ(long j, String key, String data) throws Throwable {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Keva repo = Keva.getRepo("lynx_common_cache");
        Keva repo2 = Keva.getRepo("lynx_cache_valid_time");
        repo.storeString(key, data);
        if (j == 0) {
            j = 86400;
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        }
        repo2.storeLong(key, j + jCurrentTimeMillis);
        Keva repo3 = Keva.getRepo("lynx_cache_valid_time");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(r1, "disposed(...)");
        objectRef.element = r1;
        ?? Subscribe = Single.just(Long.valueOf(repo3.getLong("last_clean_timestamp", 0L))).flatMapCompletable(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(repo3, 1010), 37)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnComplete(new Action() { // from class: X.024u
            @Override // io.reactivex.functions.Action
            public final void run() {
                objectRef.element.dispose();
            }
        }).subscribe(new Action() { // from class: X.0oQz
            @Override // io.reactivex.functions.Action
            public final void run() {
                ALogger.i("LynxCacheHelper", "evict success");
            }
        }, new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(258), 439));
        Intrinsics.checkNotNullExpressionValue(Subscribe, "subscribe(...)");
        objectRef.element = Subscribe;
    }
}
