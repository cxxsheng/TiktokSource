package X;

import Y.AConsumerS114S0100000_27;
import Y.AOSubscribeS89S1100000_27;
import com.bytedance.frameworks.baselib.netx.cache.CacheSource;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294430jgE<T, R> implements Function {
    public final /* synthetic */ String a;

    public C1294430jgE(String str) {
        this.a = str;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        String key = this.a;
        Intrinsics.checkNotNullParameter(key, "key");
        Observable observableCreate = Observable.create(new AOSubscribeS89S1100000_27(obj, key, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "Observable.create {\n    …)\n            }\n        }");
        observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27(this, 3), new Consumer() { // from class: X.0jXa
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object it) {
                int i = C1289060jXZ.LIZ;
                Intrinsics.checkNotNullExpressionValue(it, "it");
            }
        });
        return new C1294450jgG(this.a, obj, CacheSource.FROM_NETWORK);
    }
}
