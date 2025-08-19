package X;

import Y.AFunctionS463S0100000_30;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1428650nAi<T> extends BaseDataObsProvider<T> {
    public final boolean b;

    public abstract Observable<T> LJIIIIZZ(String str);

    public AbstractC1428650nAi() {
        this(false);
    }

    public AbstractC1428650nAi(boolean z) {
        this.b = z;
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, X.InterfaceC1428420nAL
    public final Pair<String, Observable<JsonElement>> LJ(String path) {
        Observable observableSubscribeOn;
        Observable<R> map;
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key());
        sb.append(IDataProvider.CC.$default$split(this));
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        Observable<T> observableLJIIIIZZ = LJIIIIZZ(path);
        if (observableLJIIIIZZ != null && (map = observableLJIIIIZZ.map(new AFunctionS463S0100000_30(this, 2))) != 0) {
            observableSubscribeOn = map.subscribeOn(Schedulers.io());
        } else {
            observableSubscribeOn = null;
        }
        return new Pair<>(strRelease, observableSubscribeOn);
    }
}
