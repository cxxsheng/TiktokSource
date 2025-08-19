package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.TrustedListenableFutureTask;
import com.ss.android.ugc.aweme.search.common.bean.AISugEntity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchAISugResponse;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190880gzD {
    public final C0G0C LIZ;
    public final ScheduledExecutorService LIZIZ;
    public final LruCache<String, String> LIZJ;
    public final ConcurrentHashMap<String, ListenableFuture<?>> LIZLLL;

    public C1190880gzD() {
        C0G0C c1218440hhf;
        C0G0C c0g0c;
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        if (executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool instanceof C0G0C) {
            c0g0c = (C0G0C) executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        } else {
            if (executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool instanceof ScheduledExecutorService) {
                c1218440hhf = new C1GG2((ScheduledExecutorService) executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool);
            } else {
                c1218440hhf = new C1218440hhf(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool);
            }
            c0g0c = c1218440hhf;
        }
        Intrinsics.checkNotNullExpressionValue(c0g0c, "listeningDecorator(...)");
        this.LIZ = c0g0c;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(2);
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "newScheduledThreadPool(...)");
        this.LIZIZ = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        this.LIZJ = new LruCache<>(50);
        this.LIZLLL = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gzE] */
    public static C0G4Q LIZ(final C1190880gzD c1190880gzD, final String str, final Function0 function0, final Function1 function1) {
        String str2 = c1190880gzD.LIZJ.get(str);
        if (str2 != null) {
            ECSearchAISugResponse eCSearchAISugResponse = new ECSearchAISugResponse();
            eCSearchAISugResponse.LJJLIIIJLLLLLLLZ(CollectionsKt__CollectionsJVMKt.listOf(new AISugEntity(str2)));
            C2333421GFl c2333421GFlLIZJ = Futures.LIZJ(eCSearchAISugResponse);
            Intrinsics.checkNotNullExpressionValue(c2333421GFlLIZJ, "immediateFuture(...)");
            return c2333421GFlLIZJ;
        }
        ?? r0 = new InterfaceC1190910gzG() { // from class: X.0gzE
            @Override // X.InterfaceC1190910gzG
            public final ListenableFuture<ECSearchAISugResponse> call() {
                if (!function1.invoke(str).booleanValue()) {
                    Throwable th = new Throwable("Invalid request, skip");
                    Preconditions.checkNotNull(th);
                    return new C2333391GFi(th);
                }
                ListenableFuture<ECSearchAISugResponse> listenableFutureInvoke = function0.invoke();
                final C1190880gzD c1190880gzD2 = c1190880gzD;
                final String str3 = str;
                Futures.addCallback(listenableFutureInvoke, new FutureCallback<ECSearchAISugResponse>() { // from class: X.0gwk
                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                    }

                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onSuccess(ECSearchAISugResponse eCSearchAISugResponse2) {
                        List<AISugEntity> listLJJLIIIJLJLI;
                        AISugEntity aISugEntity;
                        String word;
                        List<AISugEntity> listLJJLIIIJLJLI2;
                        AISugEntity aISugEntity2;
                        ECSearchAISugResponse eCSearchAISugResponse3 = eCSearchAISugResponse2;
                        String word2 = null;
                        if (eCSearchAISugResponse3 != null && (listLJJLIIIJLJLI2 = eCSearchAISugResponse3.LJJLIIIJLJLI()) != null && (aISugEntity2 = (AISugEntity) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI2)) != null) {
                            word2 = aISugEntity2.getWord();
                        }
                        if (StringExtKt.isNotNullOrEmpty(word2)) {
                            LruCache<String, String> lruCache = c1190880gzD2.LIZJ;
                            String str4 = str3;
                            if (eCSearchAISugResponse3 != null && (listLJJLIIIJLJLI = eCSearchAISugResponse3.LJJLIIIJLJLI()) != null && (aISugEntity = (AISugEntity) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI)) != null && (word = aISugEntity.getWord()) != null) {
                                lruCache.put(str4, word);
                            } else {
                                "Required value was null.".toString();
                                throw new IllegalArgumentException("Required value was null.");
                            }
                        }
                    }
                }, MoreExecutors.directExecutor());
                return listenableFutureInvoke;
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ScheduledExecutorService scheduledExecutorService = c1190880gzD.LIZIZ;
        TrustedListenableFutureTask trustedListenableFutureTask = new TrustedListenableFutureTask((C1190890gzE) r0);
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(trustedListenableFutureTask, 300L, timeUnit);
        trustedListenableFutureTask.LIZLLL(MoreExecutors.directExecutor(), new Runnable() { // from class: X.0gzF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                scheduledFutureSchedule.cancel(false);
            }
        });
        Futures.addCallback(trustedListenableFutureTask, new FutureCallback<ECSearchAISugResponse>() { // from class: X.0gwm
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.LIZ.LIZLLL.remove(str);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(ECSearchAISugResponse eCSearchAISugResponse2) {
                this.LIZ.LIZLLL.remove(str);
            }
        }, MoreExecutors.directExecutor());
        c1190880gzD.LIZLLL.put(str, trustedListenableFutureTask);
        Intrinsics.checkNotNull(trustedListenableFutureTask);
        return trustedListenableFutureTask;
    }
}
