package Y;

import X.C975320bNX;
import X.C975330bNY;
import X.C976780bPt;
import X.C976830bPy;
import X.C976860bQ1;
import X.C977360bQp;
import X.C990220blZ;
import android.text.TextUtils;
import bytekn.foundation.logger.Log;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.collect.PoiCollectRequest;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AOSubscribeS771S0100000_23 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<GuessLikePageViewModel> observableEmitter) {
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
        }
    }

    public AOSubscribeS771S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$2(AOSubscribeS771S0100000_23 aOSubscribeS771S0100000_23, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ((DitoViewModel) aOSubscribeS771S0100000_23.l0).g.LJJLIIIJJI().observeForever(new AObserverS242S0100000_12(emitter, 12));
    }

    public static final void subscribe$1(AOSubscribeS771S0100000_23 aOSubscribeS771S0100000_23, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj = ((PoiCollectRequest) aOSubscribeS771S0100000_23.l0).LIZ.z.get("should_post_location");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (!companion.isLocationEnabled()) {
                it.onNext(new Pair(null, Boolean.FALSE));
                return;
            }
            SimpleLocationHelper instance = companion.getINSTANCE();
            TokenCert.Companion companion2 = TokenCert.Companion;
            LocationResult locationFromCache = instance.getLocationFromCache(companion2.with("bpea-poi_collect_cache"));
            if (locationFromCache != null) {
                it.onNext(new Pair(locationFromCache, bool));
                return;
            } else {
                companion.getINSTANCE().tryToLocate(companion2.with("bpea-poi_collect_nearby_distance_sort"), new LocationCallback() { // from class: X.0cOW
                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationSuccess(final LocationResult locationResult) {
                        final ObservableEmitter<Pair<LocationResult, Boolean>> observableEmitter = it;
                        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.04S4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                observableEmitter.onNext(new Pair<>(locationResult, Boolean.TRUE));
                            }
                        }));
                    }

                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationError(LocationException locationException) {
                        Intrinsics.checkNotNullParameter(locationException, "locationException");
                        final ObservableEmitter<Pair<LocationResult, Boolean>> observableEmitter = it;
                        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.04S3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                observableEmitter.onNext(new Pair<>(null, Boolean.FALSE));
                            }
                        }));
                    }
                });
                return;
            }
        }
        it.onNext(new Pair(null, Boolean.FALSE));
    }

    public static final void subscribe$0(AOSubscribeS771S0100000_23 aOSubscribeS771S0100000_23, ObservableEmitter it) {
        C975330bNY c975330bNYLIZJ;
        C976860bQ1 c976860bQ1LIZ;
        C976830bPy c976830bPy;
        String strLIZLLL;
        long jLongValue;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C977360bQp c977360bQp = ((GuessLikeRepository) aOSubscribeS771S0100000_23.l0).LIZ.v;
        GuessLikeDitoResponse guessLikeDitoResponse = null;
        if (c977360bQp != null && (c976860bQ1LIZ = c977360bQp.LIZ()) != null && c976860bQ1LIZ.LIZIZ.LIZIZ() == 1) {
            C976780bPt c976780bPt = C976780bPt.LIZ;
            String scene = c976860bQ1LIZ.LIZ.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Map<String, Pair<C976830bPy, GuessLikeDitoResponse>> map = C976780bPt.LIZJ;
            if (!map.containsKey(scene)) {
                c976780bPt.LIZIZ(scene);
            }
            Pair pair = (Pair) ((LinkedHashMap) map).get(scene);
            if (pair != null && ((pair.getFirst() != null || pair.getSecond() != null) && ((pair.getFirst() == null || pair.getSecond() != null) && (c976830bPy = (C976830bPy) pair.getFirst()) != null && Intrinsics.areEqual(c976830bPy.LIZJ(), Boolean.valueOf(C990220blZ.LIZ()))))) {
                String curUserId = AccountProxyService.userService().getCurUserId();
                C976830bPy c976830bPy2 = (C976830bPy) pair.getFirst();
                if (c976830bPy2 != null) {
                    strLIZLLL = c976830bPy2.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (TextUtils.equals(curUserId, strLIZLLL)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C976830bPy c976830bPy3 = (C976830bPy) pair.getFirst();
                    if (c976830bPy3 != null && (lLIZ = c976830bPy3.LIZ()) != null) {
                        jLongValue = lLIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jCurrentTimeMillis - jLongValue <= c976860bQ1LIZ.LIZIZ.LIZ()) {
                        guessLikeDitoResponse = (GuessLikeDitoResponse) pair.getSecond();
                    }
                }
            }
        }
        if (guessLikeDitoResponse != null) {
            C975320bNX ditoPage = guessLikeDitoResponse.getDitoPage();
            if (ditoPage != null && (c975330bNYLIZJ = ditoPage.LIZJ()) != null) {
                c975330bNYLIZJ.LJIILIIL();
            }
            GuessLikeRepository guessLikeRepository = (GuessLikeRepository) aOSubscribeS771S0100000_23.l0;
            GuessLikePageViewModel guessLikePageViewModelLIZIZ = guessLikeRepository.LIZIZ(guessLikeRepository.LIZLLL, guessLikeDitoResponse.getDitoPage());
            if (guessLikePageViewModelLIZIZ != null) {
                it.onNext(guessLikePageViewModelLIZIZ);
                it.onComplete();
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadCacheDataInternal-thread-");
                sb.append(ThreadMethodProxy.currentThread());
                sb.append(": has data");
                log.d("CacheRenderAbility", StringBuilderCache.release(sb));
                return;
            }
            it.onError(new Throwable("parse failed"));
            Log log2 = Log.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadCacheDataInternal-thread-");
            sb2.append(ThreadMethodProxy.currentThread());
            sb2.append(": parse failed");
            log2.d("CacheRenderAbility", StringBuilderCache.release(sb2));
            return;
        }
        it.onError(new Throwable("data is null"));
        Log log3 = Log.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadCacheDataInternal-thread-");
        sb3.append(ThreadMethodProxy.currentThread());
        sb3.append(": data is null");
        log3.d("CacheRenderAbility", StringBuilderCache.release(sb3));
    }
}
