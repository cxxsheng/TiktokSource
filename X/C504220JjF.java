package X;

import android.os.SystemClock;
import androidx.recyclerview.widget.DiffUtil;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504220JjF<T> {
    public final Function2<List<? extends T>, List<? extends T>, DiffUtil.Callback> LIZ;
    public final AtomicInteger LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C504220JjF(Function2<? super List<? extends T>, ? super List<? extends T>, ? extends DiffUtil.Callback> callbackProvider) {
        Intrinsics.checkNotNullParameter(callbackProvider, "callbackProvider");
        this.LIZ = callbackProvider;
        this.LIZIZ = new AtomicInteger(0);
    }

    public final void LIZ(final List<? extends T> oldData, final List<? extends T> newData, final TraceLog traceLog, final Function2<? super DiffUtil.DiffResult, ? super Integer, Unit> successCallback, final Function1<? super Integer, Unit> forceNotifyCallback) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        Intrinsics.checkNotNullParameter(newData, "newData");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(forceNotifyCallback, "forceNotifyCallback");
        final int iIncrementAndGet = this.LIZIZ.incrementAndGet();
        Task.call(new Callable(this) { // from class: X.0JjG
            public final /* synthetic */ C504220JjF<T> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Long lValueOf;
                C504220JjF<T> c504220JjF = this.a;
                Collection collection = oldData;
                List<T> list = newData;
                TraceLog traceLog2 = traceLog;
                c504220JjF.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(c504220JjF.LIZ.invoke(collection, list));
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                Long lValueOf2 = null;
                if (jUptimeMillis2 > 10) {
                    IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                    Pair[] pairArr = new Pair[3];
                    if (traceLog2 != null) {
                        lValueOf = Long.valueOf(traceLog2.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    pairArr[0] = TuplesKt.to("opID", lValueOf);
                    pairArr[1] = TuplesKt.to("time", Long.valueOf(jUptimeMillis2));
                    pairArr[2] = TuplesKt.to("sessionCount", Integer.valueOf(list.size()));
                    IMLog2.LJIIJ(iMModuleTag, "NewSessionListPartialRefreshHelper_calculateDiff cost too much time", MapsKt__MapsKt.mapOf(pairArr));
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr2 = new Pair[3];
                if (traceLog2 != null) {
                    lValueOf2 = Long.valueOf(traceLog2.LIZ);
                }
                pairArr2[0] = TuplesKt.to("opID", lValueOf2);
                pairArr2[1] = TuplesKt.to("time", Long.valueOf(jUptimeMillis2));
                pairArr2[2] = TuplesKt.to("sessionCount", Integer.valueOf(list.size()));
                IMLog2.LJIIJ(iMModuleTag2, "NewSessionListPartialRefreshHelper_calculateDiff cost", MapsKt__MapsKt.mapOf(pairArr2));
                return diffResultCalculateDiff;
            }
        }, ImThreadManager.LIZ()).continueWith(new Continuation() { // from class: X.0Jhf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Long lValueOf;
                Long lValueOf2 = null;
                if (task.isCompleted()) {
                    if (iIncrementAndGet == this.LIZIZ.get()) {
                        Function2<DiffUtil.DiffResult, Integer, Unit> function2 = successCallback;
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        function2.invoke(result, Integer.valueOf(iIncrementAndGet));
                    } else {
                        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                        Pair[] pairArr = new Pair[3];
                        TraceLog traceLog2 = traceLog;
                        if (traceLog2 != null) {
                            lValueOf2 = Long.valueOf(traceLog2.LIZ);
                        }
                        pairArr[0] = TuplesKt.to("opID", lValueOf2);
                        pairArr[1] = TuplesKt.to("runGeneration", Integer.valueOf(iIncrementAndGet));
                        pairArr[2] = TuplesKt.to("mMaxScheduledGeneration", Integer.valueOf(this.LIZIZ.get()));
                        IMLog2.LJIIJ(iMModuleTag, "NewSessionListPartialRefreshHelper_calculateSessionListDiff cancel data change", MapsKt__MapsKt.mapOf(pairArr));
                    }
                } else {
                    if (task.isFaulted()) {
                        IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                        Pair[] pairArr2 = new Pair[4];
                        TraceLog traceLog3 = traceLog;
                        if (traceLog3 != null) {
                            lValueOf = Long.valueOf(traceLog3.LIZ);
                        } else {
                            lValueOf = null;
                        }
                        pairArr2[0] = TuplesKt.to("opID", lValueOf);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(' ');
                        sb.append(task.getError());
                        pairArr2[1] = TuplesKt.to("error", StringBuilderCache.release(sb));
                        pairArr2[2] = TuplesKt.to("runGeneration", Integer.valueOf(iIncrementAndGet));
                        pairArr2[3] = TuplesKt.to("mMaxScheduledGeneration", Integer.valueOf(this.LIZIZ.get()));
                        IMLog2.LJIIJ(iMModuleTag2, "NewSessionListPartialRefreshHelper_calculateSessionListDiff failed", MapsKt__MapsKt.mapOf(pairArr2));
                    }
                    if (iIncrementAndGet == this.LIZIZ.get()) {
                        forceNotifyCallback.invoke(Integer.valueOf(iIncrementAndGet));
                    } else {
                        IMModuleTag iMModuleTag3 = IMModuleTag.SESSION_LIST;
                        Pair[] pairArr3 = new Pair[3];
                        TraceLog traceLog4 = traceLog;
                        if (traceLog4 != null) {
                            lValueOf2 = Long.valueOf(traceLog4.LIZ);
                        }
                        pairArr3[0] = TuplesKt.to("opID", lValueOf2);
                        pairArr3[1] = TuplesKt.to("runGeneration", Integer.valueOf(iIncrementAndGet));
                        pairArr3[2] = TuplesKt.to("mMaxScheduledGeneration", Integer.valueOf(this.LIZIZ.get()));
                        IMLog2.LJIIJ(iMModuleTag3, "NewSessionListPartialRefreshHelper_calculateSessionListDiff cancel", MapsKt__MapsKt.mapOf(pairArr3));
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
