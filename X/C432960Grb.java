package X;

import X.C0G9Z;
import X.C423120Gbj;
import Y.ACallableS396S0100000_9;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.template.IImuseTemplateService;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CollectResp;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Grb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432960Grb extends C2244551CmQ<C0G80<C423120Gbj>, InterfaceC432970Grc> {
    public C432960Grb() {
        bindModel(new C0G80<C423120Gbj>() { // from class: X.0G31
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                Function0<C423120Gbj> function0;
                Intrinsics.checkNotNullParameter(params, "params");
                if (!super.sendRequest(params)) {
                    return false;
                }
                C432960Grb c432960Grb = this.a;
                WeakHandler mHandler = this.mHandler;
                Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
                Object obj = params[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                final long jLongValue = ((Long) obj).longValue();
                Object obj2 = params[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                final int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = params[2];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                final boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                Object obj4 = params[3];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                final boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                c432960Grb.getClass();
                if (iIntValue != 12) {
                    if (iIntValue != 14) {
                        function0 = new Function0<C423120Gbj>() { // from class: com.ss.android.ugc.aweme.movie.presenter.MovieCollectPresenter$collectMv$callableOpt$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ C423120Gbj invoke() throws ExecutionException, InterruptedException {
                                String str = MovieDetailAPi.LIZ;
                                C423120Gbj c423120Gbj = ((MovieDetailAPi.MvDetail) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(MovieDetailAPi.LIZ, null).create(MovieDetailAPi.MvDetail.class)).collectTemplate(MapsKt__MapsKt.mutableMapOf(new Pair("template_id", Long.valueOf(jLongValue)), new Pair("template_type", Integer.valueOf(iIntValue)), new Pair("operate_type", Integer.valueOf(zBooleanValue ? 1 : 0)))).get();
                                Intrinsics.checkNotNull(c423120Gbj);
                                return c423120Gbj;
                            }
                        };
                    } else {
                        function0 = new Function0<C423120Gbj>() { // from class: com.ss.android.ugc.aweme.movie.presenter.MovieCollectPresenter$collectMv$callableOpt$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ C423120Gbj invoke() {
                                final long j = jLongValue;
                                final boolean z = zBooleanValue2;
                                final boolean z2 = zBooleanValue;
                                return (C423120Gbj) Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.movie.presenter.MovieCollectPresenter$collectMv$callableOpt$1.1
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(ObservableEmitter<C423120Gbj> emitter) {
                                        int i;
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        C0G9Z c0g9zCreativeCollectService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).creativeCollectService();
                                        String strValueOf = String.valueOf(j);
                                        if (z) {
                                            i = 5;
                                        } else {
                                            i = 4;
                                        }
                                        c0g9zCreativeCollectService.collectPixelPlasticTemplate(strValueOf, i, z2, new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 238), new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 239));
                                    }
                                }).toFuture().get();
                            }
                        };
                    }
                } else {
                    function0 = new Function0<C423120Gbj>() { // from class: com.ss.android.ugc.aweme.movie.presenter.MovieCollectPresenter$collectMv$callableOpt$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ C423120Gbj invoke() throws ExecutionException, InterruptedException {
                            ServiceManager serviceManager = ServiceManager.get();
                            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                            Observable<CollectResp> observableCollectTemplate = ((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class))).collectTemplate(String.valueOf(jLongValue), zBooleanValue);
                            final String mvId = String.valueOf(jLongValue);
                            final boolean z = zBooleanValue;
                            Intrinsics.checkNotNullParameter(observableCollectTemplate, "<this>");
                            Intrinsics.checkNotNullParameter(mvId, "mvId");
                            Observable<CollectResp> observableDoOnEach = observableCollectTemplate.doOnEach(new Observer<CollectResp>() { // from class: X.0GqZ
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
                                    C942770aX2.LIZIZ(false, mvId, z, -1, "network error", "");
                                }

                                @Override // io.reactivex.Observer
                                public final void onNext(CollectResp collectResp) {
                                    CollectResp t2 = collectResp;
                                    Intrinsics.checkNotNullParameter(t2, "t");
                                    if (t2.getStatus_code() != 0) {
                                        C942770aX2.LIZIZ(false, mvId, z, Integer.valueOf(t2.getStatus_code()), t2.getMessage(), t2.getLogId());
                                    } else {
                                        C942770aX2.LIZIZ(true, mvId, z, 0, "", "");
                                    }
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(observableDoOnEach, "doOnEach(...)");
                            CollectResp collectResp = observableDoOnEach.toFuture().get();
                            Intrinsics.checkNotNullExpressionValue(collectResp, "get(...)");
                            CollectResp collectResp2 = collectResp;
                            Intrinsics.checkNotNullParameter(collectResp2, "<this>");
                            return new C423120Gbj(collectResp2.getStatus_code(), collectResp2.getMessage(), null, null);
                        }
                    };
                }
                C1008460cEz.LIZIZ().LIZ(mHandler, new ACallableS396S0100000_9((Function0) function0, 14), 0);
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2;
        K k = this.mView;
        if (k != 0 && (t2 = this.mModel) != 0) {
            Object data = t2.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ((InterfaceC432970Grc) k).oU((C423120Gbj) data);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC432970Grc) k).u30(e);
        }
    }
}
