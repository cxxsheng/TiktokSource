package X;

import Y.AConsumerS105S0100000_18;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.editframe.InfiniPerformanceMonitorAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761740Tnd {
    public static final void LIZ(ProgressPerformanceMonitor progressPerformanceMonitor, AbstractC761690TnY node) {
        Intrinsics.checkNotNullParameter(progressPerformanceMonitor, "<this>");
        Intrinsics.checkNotNullParameter(node, "node");
        LIZIZ(progressPerformanceMonitor, node);
    }

    public static final void LIZLLL(ProgressPerformanceMonitor progressPerformanceMonitor, AbstractC761690TnY... nodes) {
        Intrinsics.checkNotNullParameter(progressPerformanceMonitor, "<this>");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        for (AbstractC761690TnY abstractC761690TnY : nodes) {
            LIZJ(progressPerformanceMonitor, abstractC761690TnY);
        }
    }

    public static final void LIZJ(final ProgressPerformanceMonitor progressPerformanceMonitor, final AbstractC761690TnY node) {
        Intrinsics.checkNotNullParameter(progressPerformanceMonitor, "<this>");
        Intrinsics.checkNotNullParameter(node, "node");
        final ArrayList arrayList = new ArrayList();
        if (((Boolean) InfiniPerformanceMonitorAB.LIZ.getValue()).booleanValue()) {
            if (progressPerformanceMonitor.LJ.get(node) == null) {
                progressPerformanceMonitor.LJ.put(node, new C711460Roj(System.currentTimeMillis()));
            } else {
                C711460Roj c711460Roj = progressPerformanceMonitor.LJ.get(node);
                if (c711460Roj != null) {
                    c711460Roj.LIZ = System.currentTimeMillis();
                }
            }
            progressPerformanceMonitor.LIZJ.submit(new Runnable() { // from class: X.0Tna
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    progressPerformanceMonitor.LIZ().LIZLLL(node.LIZ, new C0T42(arrayList));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, io.reactivex.disposables.Disposable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException$UnknownException] */
    public static void LIZIZ(final ProgressPerformanceMonitor progressPerformanceMonitor, final AbstractC761690TnY node) {
        C711460Roj c711460RojRemove;
        ?? Subscribe;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        AFLambdaS316S0000000_18 checkLogic = AFLambdaS316S0000000_18.get$arr$(916);
        Intrinsics.checkNotNullParameter(progressPerformanceMonitor, "<this>");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(checkLogic, "checkLogic");
        if (((Boolean) InfiniPerformanceMonitorAB.LIZ.getValue()).booleanValue() && (c711460RojRemove = progressPerformanceMonitor.LJ.remove(node)) != null) {
            c711460RojRemove.LIZIZ = System.currentTimeMillis();
            final int i = (int) (c711460RojRemove.LIZIZ - c711460RojRemove.LIZ);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (i == -1) {
                objectRef.element = new JumpProgressRuntimeException.UnknownException("time parse error");
            }
            if (checkLogic.invoke() == null) {
                progressPerformanceMonitor.LIZJ.submit(new Runnable() { // from class: X.0Tnf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (objectRef.element == null) {
                            PerformanceMonitor performanceMonitorLIZ = progressPerformanceMonitor.LIZ();
                            String str = node.LIZ;
                            int i2 = i;
                            performanceMonitorLIZ.LJ(i2, i2, str, null, false);
                            return;
                        }
                        progressPerformanceMonitor.LJIIIIZZ.lock();
                        JumpProgressRuntimeException.UnknownException unknownException = objectRef.element;
                        if (unknownException != null) {
                            ProgressPerformanceMonitor progressPerformanceMonitor2 = progressPerformanceMonitor;
                            AbstractC761690TnY abstractC761690TnY = node;
                            int i3 = i;
                            progressPerformanceMonitor2.LIZ().LIZJ(abstractC761690TnY.LIZ, new WaveException(abstractC761690TnY.LIZ, unknownException, unknownException.getCode(), unknownException.getMsg()), i3, i3);
                        }
                        progressPerformanceMonitor.LJIIIIZZ.unlock();
                    }
                });
                return;
            }
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            Observable observable = (Observable) checkLogic.invoke();
            if (observable != null && (observableSubscribeOn = observable.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(Schedulers.io())) != null) {
                Subscribe = observableObserveOn.subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS69S0201000_18(progressPerformanceMonitor, node, i, 10), 76), new AConsumerS105S0100000_18((Function1) new ALambdaS69S0201000_18(progressPerformanceMonitor, node, i, 11), 76), new Action() { // from class: X.0Tne
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        progressPerformanceMonitor.LJIIIIZZ.lock();
                        JumpProgressRuntimeException.UnknownException unknownException = objectRef.element;
                        if (unknownException != null) {
                            ProgressPerformanceMonitor progressPerformanceMonitor2 = progressPerformanceMonitor;
                            AbstractC761690TnY abstractC761690TnY = node;
                            int i2 = i;
                            PerformanceMonitor performanceMonitorLIZ = progressPerformanceMonitor2.LIZ();
                            String str = abstractC761690TnY.LIZ;
                            String str2 = abstractC761690TnY.LIZ;
                            Throwable thFillInStackTrace = unknownException.fillInStackTrace();
                            Intrinsics.checkNotNullExpressionValue(thFillInStackTrace, "fillInStackTrace(...)");
                            performanceMonitorLIZ.LIZJ(str, new WaveException(str2, thFillInStackTrace, unknownException.getCode(), unknownException.getMsg()), i2, i2);
                        }
                        Disposable disposable = objectRef2.element;
                        if (disposable != null) {
                            progressPerformanceMonitor.LJII.remove(disposable);
                        }
                        progressPerformanceMonitor.LJIIIIZZ.unlock();
                    }
                });
            } else {
                Subscribe = 0;
            }
            objectRef2.element = Subscribe;
            if (Subscribe == 0) {
                return;
            }
            progressPerformanceMonitor.LJII.add(Subscribe);
        }
    }
}
