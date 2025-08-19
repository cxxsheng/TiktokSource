package androidx.compose.runtime;

import X.AbstractC2386651IOe;
import X.C0FO6;
import X.C0FQM;
import X.C0FQO;
import X.C0FQP;
import X.C0FQQ;
import X.C0FQS;
import X.C0FQT;
import X.C0FR4;
import X.C0FR5;
import X.C0FRF;
import X.C181N;
import X.C2386631IOc;
import X.C2386691IOi;
import X.C2386831IOw;
import X.C393450FOa;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class Recomposer extends AbstractC2386651IOe {
    public static final MutableStateFlow<C0FQM<C0FQO>> LJIJJLI = StateFlowKt.MutableStateFlow(C181N.d);
    public static final AtomicReference<Boolean> LJIL = new AtomicReference<>(Boolean.FALSE);
    public final C393450FOa LIZ;
    public final Object LIZIZ;
    public Job LIZJ;
    public Throwable LIZLLL;
    public final List<C0FQQ> LJ;
    public List<? extends C0FQQ> LJFF;
    public IdentityArraySet<Object> LJI;
    public final List<C0FQQ> LJII;
    public final List<C0FQQ> LJIIIIZZ;
    public final List<C2386831IOw> LJIIIZ;
    public final Map<C0FQT<Object>, List<C2386831IOw>> LJIIJ;
    public final Map<C2386831IOw, C2386631IOc> LJIIJJI;
    public List<C0FQQ> LJIIL;
    public Set<C0FQQ> LJIILIIL;
    public CancellableContinuationImpl LJIILJJIL;
    public C0FQS LJIILL;
    public boolean LJIILLIIL;
    public final MutableStateFlow<State> LJIIZILJ;
    public final CompletableJob LJIJ;
    public final CoroutineContext LJIJI;
    public final C0FQO LJIJJ;

    public enum State {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork
    }

    @Override // X.AbstractC2386651IOe
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC2386651IOe
    public final boolean LJ() {
        return false;
    }

    @Override // X.AbstractC2386651IOe
    public final int LJI() {
        return 1000;
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIL(Set<Object> set) {
    }

    @Override // X.AbstractC2386651IOe
    public final CoroutineContext LJII() {
        return this.LJIJI;
    }

    public final boolean LJJ() {
        boolean zLJJI;
        synchronized (this.LIZIZ) {
            zLJJI = LJJI();
        }
        return zLJJI;
    }

    public final void LJJIIJ() {
        synchronized (this.LIZIZ) {
            this.LJIILLIIL = true;
        }
    }

    public final boolean LJJI() {
        boolean z;
        if (!this.LJIILLIIL) {
            C393450FOa c393450FOa = this.LIZ;
            synchronized (c393450FOa.b) {
                z = !c393450FOa.d.isEmpty();
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final List<C0FQQ> LJJII() {
        List arrayList = this.LJFF;
        if (arrayList == null) {
            ArrayList arrayList2 = (ArrayList) this.LJ;
            if (arrayList2.isEmpty()) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                arrayList = new ArrayList(arrayList2);
            }
            this.LJFF = arrayList;
        }
        return arrayList;
    }

    public final void LJJIJLIJ() {
        CancellableContinuation<Unit> cancellableContinuationLJIJJLI;
        synchronized (this.LIZIZ) {
            if (this.LJIILLIIL) {
                this.LJIILLIIL = false;
                cancellableContinuationLJIJJLI = LJIJJLI();
            } else {
                cancellableContinuationLJIJJLI = null;
            }
        }
        if (cancellableContinuationLJIJJLI != null) {
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuationLJIJJLI.resumeWith(unit);
        }
    }

    public final void LJIJJ() {
        synchronized (this.LIZIZ) {
            if (this.LJIIZILJ.getValue().compareTo(State.Idle) >= 0) {
                this.LJIIZILJ.setValue(State.ShuttingDown);
            }
        }
        Job.DefaultImpls.cancel$default((Job) this.LJIJ, (CancellationException) null, 1, (Object) null);
    }

    public final boolean LJJIFFI() {
        boolean z;
        synchronized (this.LIZIZ) {
            z = true;
            if (!this.LJI.LIZLLL() && !(!this.LJII.isEmpty())) {
                if (!LJJI()) {
                    z = false;
                }
            }
        }
        return z;
    }

    public final void LJIL() {
        int i;
        List listEmptyList;
        synchronized (this.LIZIZ) {
            if (!this.LJIIJ.isEmpty()) {
                List listFlatten = CollectionsKt__IterablesKt.flatten(((LinkedHashMap) this.LJIIJ).values());
                ((LinkedHashMap) this.LJIIJ).clear();
                ArrayList arrayList = new ArrayList(listFlatten.size());
                int size = listFlatten.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C2386831IOw c2386831IOw = (C2386831IOw) listFlatten.get(i2);
                    arrayList.add(TuplesKt.to(c2386831IOw, ((LinkedHashMap) this.LJIIJJI).get(c2386831IOw)));
                }
                ((LinkedHashMap) this.LJIIJJI).clear();
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        int size2 = listEmptyList.size();
        for (i = 0; i < size2; i++) {
            Pair pair = (Pair) listEmptyList.get(i);
            C2386831IOw c2386831IOw2 = (C2386831IOw) pair.getFirst();
            C2386631IOc c2386631IOc = (C2386631IOc) pair.getSecond();
            if (c2386631IOc != null) {
                c2386831IOw2.LIZJ.LJIJ(c2386631IOc);
            }
        }
    }

    public final CancellableContinuation<Unit> LJIJJLI() {
        State state;
        if (this.LJIIZILJ.getValue().compareTo(State.ShuttingDown) <= 0) {
            ((ArrayList) this.LJ).clear();
            this.LJFF = CollectionsKt__CollectionsKt.emptyList();
            this.LJI = new IdentityArraySet<>();
            ((ArrayList) this.LJII).clear();
            ((ArrayList) this.LJIIIIZZ).clear();
            ((ArrayList) this.LJIIIZ).clear();
            this.LJIIL = null;
            CancellableContinuationImpl cancellableContinuationImpl = this.LJIILJJIL;
            if (cancellableContinuationImpl != null) {
                CancellableContinuation.DefaultImpls.cancel$default(cancellableContinuationImpl, null, 1, null);
            }
            this.LJIILJJIL = null;
            this.LJIILL = null;
            return null;
        }
        if (this.LJIILL != null) {
            state = State.Inactive;
        } else if (this.LIZJ == null) {
            this.LJI = new IdentityArraySet<>();
            ((ArrayList) this.LJII).clear();
            if (LJJI()) {
                state = State.InactivePendingWork;
            } else {
                state = State.Inactive;
            }
        } else if (!(!((ArrayList) this.LJII).isEmpty()) && !this.LJI.LIZLLL() && !(!((ArrayList) this.LJIIIIZZ).isEmpty()) && !(!((ArrayList) this.LJIIIZ).isEmpty()) && !LJJI()) {
            state = State.Idle;
        } else {
            state = State.PendingWork;
        }
        this.LJIIZILJ.setValue(state);
        if (state != State.PendingWork) {
            return null;
        }
        CancellableContinuationImpl cancellableContinuationImpl2 = this.LJIILJJIL;
        this.LJIILJJIL = null;
        return cancellableContinuationImpl2;
    }

    public final boolean LJJIJIL() {
        List<C0FQQ> listLJJII;
        synchronized (this.LIZIZ) {
            boolean z = false;
            if (this.LJI.isEmpty()) {
                if ((!((ArrayList) this.LJII).isEmpty()) || LJJI()) {
                    z = true;
                }
                return z;
            }
            IdentityArraySet<Object> identityArraySet = this.LJI;
            this.LJI = new IdentityArraySet<>();
            synchronized (this.LIZIZ) {
                listLJJII = LJJII();
            }
            try {
                int size = listLJJII.size();
                for (int i = 0; i < size; i++) {
                    listLJJII.get(i).LJIILIIL(identityArraySet);
                    if (this.LJIIZILJ.getValue().compareTo(State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                this.LJI = new IdentityArraySet<>();
                synchronized (this.LIZIZ) {
                    if (LJIJJLI() == null) {
                        if ((!((ArrayList) this.LJII).isEmpty()) || LJJI()) {
                            z = true;
                        }
                    } else {
                        "called outside of runRecomposeAndApplyChanges".toString();
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                }
                return z;
            } catch (Throwable th) {
                synchronized (this.LIZIZ) {
                    this.LJI.addAll((Collection<? extends Object>) identityArraySet);
                    throw th;
                }
            }
        }
    }

    @Override // X.AbstractC2386651IOe
    public final C2386631IOc LJIIJJI(C2386831IOw c2386831IOw) {
        C2386631IOc c2386631IOcRemove;
        synchronized (this.LIZIZ) {
            c2386631IOcRemove = this.LJIIJJI.remove(c2386831IOw);
        }
        return c2386631IOcRemove;
    }

    public static void LJIJ(C0FR5 c0fr5) {
        try {
            if (!(c0fr5.LJIJJLI() instanceof C0FRF)) {
                return;
            }
            "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString();
            throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
        } finally {
            c0fr5.LIZJ();
        }
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIILJJIL(C0FQQ c0fqq) {
        synchronized (this.LIZIZ) {
            Set linkedHashSet = this.LJIILIIL;
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this.LJIILIIL = linkedHashSet;
            }
            linkedHashSet.add(c0fqq);
        }
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIZILJ(C0FQQ c0fqq) {
        synchronized (this.LIZIZ) {
            ((ArrayList) this.LJ).remove(c0fqq);
            this.LJFF = null;
            ((ArrayList) this.LJII).remove(c0fqq);
            ((ArrayList) this.LJIIIIZZ).remove(c0fqq);
        }
    }

    public final Object LJJIII(Continuation<? super Unit> continuation) {
        Object objFirst = FlowKt.first(this.LJIIZILJ, new Recomposer$join$2(null), continuation);
        if (objFirst == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objFirst;
        }
        return Unit.INSTANCE;
    }

    @Override // X.AbstractC2386651IOe
    public final void LIZIZ(C2386831IOw c2386831IOw) {
        synchronized (this.LIZIZ) {
            Map<C0FQT<Object>, List<C2386831IOw>> map = this.LJIIJ;
            C0FQT<Object> c0fqt = c2386831IOw.LIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object arrayList = linkedHashMap.get(c0fqt);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c0fqt, arrayList);
            }
            ((List) arrayList).add(c2386831IOw);
        }
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIIZ(C0FQQ c0fqq) {
        CancellableContinuation<Unit> cancellableContinuationLJIJJLI;
        synchronized (this.LIZIZ) {
            if (!((ArrayList) this.LJII).contains(c0fqq)) {
                ((ArrayList) this.LJII).add(c0fqq);
                cancellableContinuationLJIJJLI = LJIJJLI();
            } else {
                cancellableContinuationLJIJJLI = null;
            }
        }
        if (cancellableContinuationLJIJJLI != null) {
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuationLJIJJLI.resumeWith(unit);
        }
    }

    public final void LJJIIJZLJL(C0FQQ c0fqq) {
        synchronized (this.LIZIZ) {
            ArrayList arrayList = (ArrayList) this.LJIIIZ;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((C2386831IOw) arrayList.get(i)).LIZJ, c0fqq)) {
                    ArrayList arrayList2 = new ArrayList();
                    LJJIIZ(arrayList2, this, c0fqq);
                    while (!arrayList2.isEmpty()) {
                        LJJIIZI(arrayList2, null);
                        LJJIIZ(arrayList2, this, c0fqq);
                    }
                    return;
                }
            }
        }
    }

    public final void LJJIJL(Job job) {
        synchronized (this.LIZIZ) {
            Throwable th = this.LIZLLL;
            if (th == null) {
                if (this.LJIIZILJ.getValue().compareTo(State.ShuttingDown) > 0) {
                    if (this.LIZJ == null) {
                        this.LIZJ = job;
                        LJIJJLI();
                    } else {
                        "Recomposer already running".toString();
                        throw new IllegalStateException("Recomposer already running");
                    }
                } else {
                    "Recomposer shut down".toString();
                    throw new IllegalStateException("Recomposer shut down");
                }
            } else {
                throw th;
            }
        }
    }

    public final Object LJJIL(Continuation<? super Unit> continuation) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this, null);
        C0FO6 c0fo6 = (C0FO6) continuation.getContext().get(C0FO6.LIZLLL);
        if (c0fo6 != null) {
            Object objWithContext = BuildersKt.withContext(this.LIZ, new Recomposer$recompositionRunner$2(this, recomposer$runRecomposeAndApplyChanges$2, c0fo6, null), continuation);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
            return Unit.INSTANCE;
        }
        "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString();
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0FQO] */
    public Recomposer(CoroutineContext coroutineContext) {
        C393450FOa c393450FOa = new C393450FOa(new ALambdaS839S0100000_8(this, 35));
        this.LIZ = c393450FOa;
        this.LIZIZ = new Object();
        this.LJ = new ArrayList();
        this.LJI = new IdentityArraySet<>();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIZILJ = StateFlowKt.MutableStateFlow(State.Inactive);
        CompletableJob completableJobJob = JobKt.Job((Job) coroutineContext.get(Job.Key));
        completableJobJob.invokeOnCompletion(new ALambdaS892S0100000_8(this, 47));
        this.LJIJ = completableJobJob;
        this.LJIJI = coroutineContext.plus(c393450FOa).plus(completableJobJob);
        this.LJIJJ = new Object() { // from class: X.0FQO
        };
    }

    public final Object LJIJI(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl;
        if (!LJJIFFI()) {
            CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
            cancellableContinuationImpl2.initCancellability();
            synchronized (this.LIZIZ) {
                if (LJJIFFI()) {
                    cancellableContinuationImpl = cancellableContinuationImpl2;
                } else {
                    this.LJIILJJIL = cancellableContinuationImpl2;
                    cancellableContinuationImpl = null;
                }
            }
            if (cancellableContinuationImpl != null) {
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuationImpl.resumeWith(unit);
            }
            Object result = cancellableContinuationImpl2.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return result;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIJ(C2386831IOw c2386831IOw, C2386631IOc c2386631IOc) {
        synchronized (this.LIZIZ) {
            this.LJIIJJI.put(c2386831IOw, c2386631IOc);
        }
    }

    public final C0FQQ LJJIJ(C0FQQ c0fqq, IdentityArraySet<Object> identityArraySet) {
        Set<C0FQQ> set;
        if (c0fqq.LJIILJJIL() || c0fqq.isDisposed() || ((set = this.LJIILIIL) != null && set.contains(c0fqq))) {
            return null;
        }
        C0FR5 c0fr5LJ = C0FQP.LJ(new ALambdaS892S0100000_8(c0fqq, 48), new ALambdaS481S0200000_8(c0fqq, (C0FQQ) identityArraySet, (IdentityArraySet<Object>) 25));
        try {
            C0FR4 c0fr4LJIIIZ = c0fr5LJ.LJIIIZ();
            try {
                if (identityArraySet.LIZLLL()) {
                    c0fqq.LJII(new ALambdaS533S0200000_8((IdentityArraySet) identityArraySet, (IdentityArraySet<Object>) c0fqq, (C0FQQ) 5));
                }
                if (!c0fqq.LIZIZ()) {
                    return null;
                }
                return c0fqq;
            } finally {
                C0FR4.LJIILL(c0fr4LJIIIZ);
            }
        } finally {
            LJIJ(c0fr5LJ);
        }
    }

    @Override // X.AbstractC2386651IOe
    public final void LIZ(C0FQQ c0fqq, ComposableLambdaImpl composableLambdaImpl) throws Exception {
        boolean zLJIILJJIL = c0fqq.LJIILJJIL();
        try {
            C0FR5 c0fr5LJ = C0FQP.LJ(new ALambdaS892S0100000_8(c0fqq, 48), new ALambdaS481S0200000_8(c0fqq, (C0FQQ) null, (IdentityArraySet<Object>) 25));
            try {
                C0FR4 c0fr4LJIIIZ = c0fr5LJ.LJIIIZ();
                try {
                    c0fqq.LJFF(composableLambdaImpl);
                    if (!zLJIILJJIL) {
                        SnapshotKt.LJFF().LJIIL();
                    }
                    synchronized (this.LIZIZ) {
                        if (this.LJIIZILJ.getValue().compareTo(State.ShuttingDown) > 0 && !LJJII().contains(c0fqq)) {
                            ((ArrayList) this.LJ).add(c0fqq);
                            this.LJFF = null;
                        }
                    }
                    try {
                        LJJIIJZLJL(c0fqq);
                        try {
                            c0fqq.LJIIIIZZ();
                            c0fqq.LIZJ();
                            if (!zLJIILJJIL) {
                                SnapshotKt.LJFF().LJIIL();
                            }
                        } catch (Exception e) {
                            LJJIJIIJI(e, null, false);
                        }
                    } catch (Exception e2) {
                        LJJIJIIJI(e2, c0fqq, true);
                    }
                } finally {
                    C0FR4.LJIILL(c0fr4LJIIIZ);
                }
            } finally {
                LJIJ(c0fr5LJ);
            }
        } catch (Exception e3) {
            LJJIJIIJI(e3, c0fqq, true);
        }
    }

    public final List<C0FQQ> LJJIIZI(List<C2386831IOw> list, IdentityArraySet<Object> identityArraySet) {
        ArrayList arrayList;
        Object objRemoveFirst;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C2386831IOw c2386831IOw = list.get(i);
            C0FQQ c0fqq = c2386831IOw.LIZJ;
            Object arrayList2 = map.get(c0fqq);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(c0fqq, arrayList2);
            }
            ((ArrayList) arrayList2).add(c2386831IOw);
        }
        for (Map.Entry entry : map.entrySet()) {
            C0FQQ c0fqq2 = (C0FQQ) entry.getKey();
            List list2 = (List) entry.getValue();
            C2386691IOi.LJII(!c0fqq2.LJIILJJIL());
            C0FR5 c0fr5LJ = C0FQP.LJ(new ALambdaS892S0100000_8(c0fqq2, 48), new ALambdaS481S0200000_8(c0fqq2, (C0FQQ) identityArraySet, (IdentityArraySet<Object>) 25));
            try {
                C0FR4 c0fr4LJIIIZ = c0fr5LJ.LJIIIZ();
                try {
                    synchronized (this.LIZIZ) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            C2386831IOw c2386831IOw2 = (C2386831IOw) list2.get(i2);
                            Map<C0FQT<Object>, List<C2386831IOw>> map2 = this.LJIIJ;
                            C0FQT<Object> c0fqt = c2386831IOw2.LIZ;
                            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                            List list3 = (List) linkedHashMap.get(c0fqt);
                            if (list3 != null) {
                                objRemoveFirst = CollectionsKt__MutableCollectionsKt.removeFirst(list3);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(c0fqt);
                                }
                            } else {
                                objRemoveFirst = null;
                            }
                            arrayList.add(TuplesKt.to(c2386831IOw2, objRemoveFirst));
                        }
                    }
                    c0fqq2.LJIIL(arrayList);
                } finally {
                }
            } finally {
                LJIJ(c0fr5LJ);
            }
        }
        return CollectionsKt___CollectionsKt.toList(map.keySet());
    }

    public static final void LJJIIZ(List<C2386831IOw> list, Recomposer recomposer, C0FQQ c0fqq) {
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        synchronized (recomposer.LIZIZ) {
            Iterator it = ((ArrayList) recomposer.LJIIIZ).iterator();
            while (it.hasNext()) {
                C2386831IOw c2386831IOw = (C2386831IOw) it.next();
                if (Intrinsics.areEqual(c2386831IOw.LIZJ, c0fqq)) {
                    arrayList.add(c2386831IOw);
                    it.remove();
                }
            }
        }
    }

    public final void LJJIJIIJI(Exception exc, C0FQQ c0fqq, boolean z) throws Exception {
        if (LJIL.get().booleanValue() && !(exc instanceof ComposeRuntimeError)) {
            synchronized (this.LIZIZ) {
                Lazy lazy = ActualAndroid_androidKt.LIZ;
                ((ArrayList) this.LJIIIIZZ).clear();
                ((ArrayList) this.LJII).clear();
                this.LJI = new IdentityArraySet<>();
                ((ArrayList) this.LJIIIZ).clear();
                ((LinkedHashMap) this.LJIIJ).clear();
                ((LinkedHashMap) this.LJIIJJI).clear();
                this.LJIILL = new C0FQS(exc);
                if (c0fqq != null) {
                    List arrayList = this.LJIIL;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.LJIIL = arrayList;
                    }
                    if (!arrayList.contains(c0fqq)) {
                        arrayList.add(c0fqq);
                    }
                    ((ArrayList) this.LJ).remove(c0fqq);
                    this.LJFF = null;
                }
                LJIJJLI();
            }
            return;
        }
        synchronized (this.LIZIZ) {
            C0FQS c0fqs = this.LJIILL;
            if (c0fqs == null) {
                this.LJIILL = new C0FQS(exc);
            } else {
                throw c0fqs.LIZ;
            }
        }
        throw exc;
    }
}
