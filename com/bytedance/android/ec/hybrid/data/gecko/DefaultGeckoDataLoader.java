package com.bytedance.android.ec.hybrid.data.gecko;

import X.C02SB;
import X.C587800Mul;
import X.C588510Mvu;
import X.C588520Mvv;
import X.InterfaceC587790Muk;
import X.InterfaceC587860Mur;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.charset.Charset;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes7.dex */
public final class DefaultGeckoDataLoader implements InterfaceC587790Muk {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(60));

    @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
    public final void release() {
        ((CompositeDisposable) this.a.getValue()).dispose();
    }

    @Override // X.InterfaceC587790Muk
    public final Observable<String> Nl(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Observable<String> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader$loadGeckoByUrl$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
                if (liveForest != null) {
                    liveForest.fetchResourceAsync(url, new RequestParams(null, 1, null), new Function1<Response, Unit>() { // from class: com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader$loadGeckoByUrl$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                            Response response2 = response;
                            Intrinsics.checkNotNullParameter(response2, "response");
                            byte[] bArrProvideBytes = response2.provideBytes();
                            if (bArrProvideBytes != null) {
                                Charset charsetForName = Charset.forName("utf-8");
                                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                                emitter.onNext(new String(bArrProvideBytes, charsetForName));
                                emitter.onComplete();
                            } else {
                                emitter.onError(new Throwable(response2.getErrorInfo().toString()));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC587790Muk
    public final void Ou(String url, final C588510Mvu c588510Mvu) {
        Intrinsics.checkNotNullParameter(url, "url");
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest != null) {
            liveForest.fetchResourceAsync(url, new RequestParams(null, 1, null), new Function1<Response, Unit>() { // from class: com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader$loadGeckoByteArrayByUrlDirectly$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                    Response response2 = response;
                    Intrinsics.checkNotNullParameter(response2, "response");
                    byte[] bArrProvideBytes = response2.provideBytes();
                    if (bArrProvideBytes == null) {
                        C02SB c02sb = c588510Mvu;
                        if (c02sb != null) {
                            byte[] bytes = response2.getErrorInfo().toString().getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            c02sb.LIZ(false, bytes, response2.getFrom());
                        }
                    } else {
                        C02SB c02sb2 = c588510Mvu;
                        if (c02sb2 != null) {
                            c02sb2.LIZ(true, bArrProvideBytes, response2.getFrom());
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC587790Muk
    public final /* bridge */ /* synthetic */ void Ci(String str, Boolean bool, RequestParams requestParams, C587800Mul c587800Mul) {
        LIZ(str, bool.booleanValue(), requestParams, c587800Mul);
    }

    public final void LIZ(final String url, boolean z, final RequestParams requestParams, InterfaceC587860Mur interfaceC587860Mur) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!z) {
            ((CompositeDisposable) this.a.getValue()).add(Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader$loadGeckoByUrl$2
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C588520Mvv> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
                    if (liveForest != null) {
                        String str = url;
                        RequestParams requestParams2 = requestParams;
                        if (requestParams2 == null) {
                            requestParams2 = new RequestParams(null, 1, null);
                        }
                        liveForest.fetchResourceAsync(str, requestParams2, new ALambdaS898S0100000_14(emitter, (ObservableEmitter<C588520Mvv>) 7));
                    }
                }
            }).map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(8), 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(interfaceC587860Mur, 8), 4), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(interfaceC587860Mur, 9), 4)));
            return;
        }
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest == null) {
            return;
        }
        if (requestParams == null) {
            requestParams = new RequestParams(null, 1, null);
        }
        liveForest.fetchResourceAsync(url, requestParams, new ALambdaS898S0100000_14(interfaceC587860Mur, 10));
    }
}
