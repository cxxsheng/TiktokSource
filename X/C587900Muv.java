package X;

import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Muv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587900Muv implements ECHybridNetworkTask.Callback {
    public final Long LIZ;
    public final /* synthetic */ ECMallFeedComponent LIZIZ;

    public C587900Muv(ECMallFeedComponent eCMallFeedComponent, Long l) {
        this.LIZIZ = eCMallFeedComponent;
        this.LIZ = l;
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        C582800Mmh.LIZJ(apiKey, result, requestVO);
        if (Intrinsics.areEqual(apiKey, "homepage")) {
            ((ArrayList) this.LIZIZ.H0).add(0);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        ECMallFeedComponent eCMallFeedComponent = this.LIZIZ;
        if (eCMallFeedComponent.y && ((ArrayList) eCMallFeedComponent.f7155J).contains(apiKey)) {
            this.LIZIZ.LJFF().LJ(apiKey, t2, eCHybridNetworkVO, z);
        } else {
            ((ArrayList) this.LIZIZ.K).add(apiKey);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, final String apiKey, final String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        RunnableC588080MvD runnableC588080MvD = this.LIZIZ.Z;
        if (runnableC588080MvD != null) {
            QmiHandler.removeCallbacks2(C0N3M.LIZIZ(), runnableC588080MvD);
        }
        ECMallFeedComponent eCMallFeedComponent = this.LIZIZ;
        eCMallFeedComponent.Z = null;
        if (eCMallFeedComponent.y && ((ArrayList) eCMallFeedComponent.f7155J).contains(apiKey)) {
            C587890Muu.LJIIIIZZ(this.LIZIZ.LJFF(), apiKey, C587940Muz.LIZ(result, this.LIZIZ.b.LIZIZ));
            return;
        }
        final ECMallFeedComponent eCMallFeedComponent2 = this.LIZIZ;
        Disposable disposableSubscribe = Single.fromCallable(new Callable() { // from class: X.0Muy
            /* JADX WARN: Type inference failed for: r0v7, types: [X.0MvD] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                HomePageDTO homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), result, HomePageDTO.class);
                if (homePageDTO != null) {
                    final ECMallFeedComponent eCMallFeedComponent3 = eCMallFeedComponent2;
                    String str = result;
                    C587900Muv c587900Muv = this;
                    final String str2 = apiKey;
                    if (((Boolean) eCMallFeedComponent3.P.getValue()).booleanValue()) {
                        eCMallFeedComponent3.f7156O = C587940Muz.LIZ(str, eCMallFeedComponent3.b.LIZIZ);
                    }
                    Long l = c587900Muv.LIZ;
                    if (l != null) {
                        l.longValue();
                        eCMallFeedComponent3.Z = new Runnable() { // from class: X.0MvD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ECHybridDataEngine eCHybridDataEngine;
                                eCMallFeedComponent3.f7156O = null;
                                DataEngineWrapper dataEngineWrapper = eCMallFeedComponent3.r;
                                if (dataEngineWrapper != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null) {
                                    eCHybridDataEngine.LIZLLL(str2);
                                }
                            }
                        };
                        C0N3M.LIZIZ().postDelayed(new Runnable() { // from class: X.0MvG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        }, c587900Muv.LIZ.longValue());
                    }
                    eCMallFeedComponent3.LJIILIIL(homePageDTO);
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this.LIZIZ, 236), 35), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this.LIZIZ, 237), 35));
        ECMallFeedComponent.FeedLifecycleObserver feedLifecycleObserver = this.LIZIZ.p;
        Intrinsics.checkNotNull(disposableSubscribe);
        feedLifecycleObserver.LIZ(disposableSubscribe);
    }
}
