package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.dito.request.CustomHeaderRequestInterceptor;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908580zen {
    public static final /* synthetic */ C1908580zen LIZ = new C1908580zen();
    public static GoodsDetailRequestApi LIZIZ;

    public final GoodsDetailRequestApi LIZ() {
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    LIZIZ = (GoodsDetailRequestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new PoiConnectMonitorInterceptor()).build().create(GoodsDetailRequestApi.class);
                }
            }
        }
        GoodsDetailRequestApi goodsDetailRequestApi = LIZIZ;
        Intrinsics.checkNotNull(goodsDetailRequestApi);
        return goodsDetailRequestApi;
    }

    public static GoodsDetailRequestApi LIZJ(Map map) {
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new PoiConnectMonitorInterceptor());
        if (map != null && (!map.isEmpty())) {
            iBuilderAddInterceptor.addInterceptor(new CustomHeaderRequestInterceptor(map));
        }
        Object objCreate = iBuilderAddInterceptor.build().create(GoodsDetailRequestApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (GoodsDetailRequestApi) objCreate;
    }

    public static GoodsDetailRequestApi LIZIZ(final String uuid, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        final boolean z2 = false;
        if (C01BF.LIZ()) {
            C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
            String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
            C1908600zep c1908600zepLIZ = PrefetchManager.LIZ(API_URL_PREFIX_SI, z, new C1903660zWr("goods_detail_page"));
            c1908600zepLIZ.LIZ.addInterceptor(new Interceptor(uuid) { // from class: X.0zW8
                public final String a;

                {
                    Intrinsics.checkNotNullParameter(uuid, "uuid");
                    this.a = uuid;
                }

                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse<?> intercept(Interceptor.Chain chain) {
                    C1903340zWL.LIZIZ.set(this.a);
                    if (chain != null) {
                        return chain.proceed(chain.request());
                    }
                    return null;
                }
            });
            c1908600zepLIZ.LIZ.addInterceptor(new PoiConnectMonitorInterceptor());
            c1908600zepLIZ.LIZ.addInterceptor(new CustomHeaderRequestInterceptor(map));
            if (ABManager.getInstance().getIntValue(true, "dito_compress_data_goods_detail", 31744, 0) == 1) {
                z2 = true;
            }
            c1908600zepLIZ.LIZ.addInterceptor(new Interceptor(z2) { // from class: X.0jf9
                public final boolean a;

                {
                    this.a = z2;
                }

                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse<?> intercept(Interceptor.Chain chain) {
                    Request request;
                    Request requestLIZ;
                    if (this.a && !C1916620zrl.LIZIZ) {
                        if (chain != null) {
                            request = chain.request();
                        } else {
                            request = null;
                        }
                        if (request == null) {
                            requestLIZ = null;
                        } else {
                            MutableRequest mutableRequest = new MutableRequest(request);
                            try {
                                mutableRequest.LIZJ.LJFF("X-Dito-Use-Data-Compress", ProfileManager.VERSION);
                                mutableRequest.LIZJ.LJFF("X-Dito-Target-Compress-Version", "0.0.1");
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.req1.dit44", "hre", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            requestLIZ = mutableRequest.LIZ();
                        }
                        if (chain == null) {
                            return null;
                        }
                        return chain.proceed(requestLIZ);
                    }
                    AbstractC1913480zmh abstractC1913480zmh = C1916620zrl.LIZ;
                    if (chain == null) {
                        return null;
                    }
                    return chain.proceed(chain.request());
                }
            });
            IRetrofit iRetrofitBuild = c1908600zepLIZ.LIZ.build();
            Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "build(...)");
            return (GoodsDetailRequestApi) iRetrofitBuild.create(GoodsDetailRequestApi.class);
        }
        RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
        String API_URL_PREFIX_SI2 = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI2, "API_URL_PREFIX_SI");
        C1016710cSI c1016710cSILIZ = C1016680cSF.LIZ(API_URL_PREFIX_SI2, z);
        c1016710cSILIZ.LIZ.addInterceptor(new Interceptor(uuid) { // from class: X.0zW8
            public final String a;

            {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.a = uuid;
            }

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse<?> intercept(Interceptor.Chain chain) {
                C1903340zWL.LIZIZ.set(this.a);
                if (chain != null) {
                    return chain.proceed(chain.request());
                }
                return null;
            }
        });
        c1016710cSILIZ.LIZ.addInterceptor(new PoiConnectMonitorInterceptor());
        c1016710cSILIZ.LIZ.addInterceptor(new CustomHeaderRequestInterceptor(map));
        if (ABManager.getInstance().getIntValue(true, "dito_compress_data_goods_detail", 31744, 0) == 1) {
            z2 = true;
        }
        c1016710cSILIZ.LIZ.addInterceptor(new Interceptor(z2) { // from class: X.0jf9
            public final boolean a;

            {
                this.a = z2;
            }

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse<?> intercept(Interceptor.Chain chain) {
                Request request;
                Request requestLIZ;
                if (this.a && !C1916620zrl.LIZIZ) {
                    if (chain != null) {
                        request = chain.request();
                    } else {
                        request = null;
                    }
                    if (request == null) {
                        requestLIZ = null;
                    } else {
                        MutableRequest mutableRequest = new MutableRequest(request);
                        try {
                            mutableRequest.LIZJ.LJFF("X-Dito-Use-Data-Compress", ProfileManager.VERSION);
                            mutableRequest.LIZJ.LJFF("X-Dito-Target-Compress-Version", "0.0.1");
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.req1.dit44", "hre", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        requestLIZ = mutableRequest.LIZ();
                    }
                    if (chain == null) {
                        return null;
                    }
                    return chain.proceed(requestLIZ);
                }
                AbstractC1913480zmh abstractC1913480zmh = C1916620zrl.LIZ;
                if (chain == null) {
                    return null;
                }
                return chain.proceed(chain.request());
            }
        });
        return (GoodsDetailRequestApi) c1016710cSILIZ.LIZIZ().LIZ(GoodsDetailRequestApi.class);
    }
}
