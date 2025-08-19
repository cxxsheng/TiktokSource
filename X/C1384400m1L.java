package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ordershow.api.OrderShowInfoUploadApi;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384400m1L {
    public static final /* synthetic */ C1384400m1L LIZ = new C1384400m1L();
    public static final OrderShowInfoUploadApi LIZIZ;

    static {
        OrderShowInfoUploadApi orderShowInfoUploadApi;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://ec.snssdk.com")) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null) {
            orderShowInfoUploadApi = (OrderShowInfoUploadApi) iRetrofitBuild.create(OrderShowInfoUploadApi.class);
        } else {
            orderShowInfoUploadApi = null;
        }
        LIZIZ = orderShowInfoUploadApi;
    }

    public static void LIZ(String itemId, String str, String str2, final Function0 function0, final Function1 function1) {
        Observable<C1358730lLw> observableUploadOrderInfo;
        Observable<C1358730lLw> observableSubscribeOn;
        Observable<C1358730lLw> observableObserveOn;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        OrderShowInfoUploadApi orderShowInfoUploadApi = LIZIZ;
        if (orderShowInfoUploadApi != null && (observableUploadOrderInfo = orderShowInfoUploadApi.uploadOrderInfo(itemId, str, str2)) != null && (observableSubscribeOn = observableUploadOrderInfo.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<C1358730lLw>() { // from class: X.0lLv
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(C1358730lLw c1358730lLw) {
                    Function1<Integer, Unit> function12;
                    int iLIZ;
                    C1358730lLw t2 = c1358730lLw;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.LIZIZ() == 0 && (function12 = function1) != null) {
                        C1358740lLx c1358740lLxLIZ = t2.LIZ();
                        if (c1358740lLxLIZ != null) {
                            iLIZ = c1358740lLxLIZ.LIZ();
                        } else {
                            iLIZ = 0;
                        }
                        function12.invoke(Integer.valueOf(iLIZ));
                    }
                }
            });
        }
    }
}
