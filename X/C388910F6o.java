package X;

import androidx.compose.runtime.ActualAndroid_androidKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.0F6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388910F6o {
    public static final void LJI() {
        Intrinsics.checkNotNull(C0F0U.LIZ, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
    }

    public static final void LJIIJ() {
        Intrinsics.checkNotNull(C0F7U.LIZ, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy>");
    }

    public static final void LJIILIIL() {
        Intrinsics.checkNotNull(C385960Exz.LIZ, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
    }

    public static final C392820FLp<InterfaceC394000FQd> LIZIZ() {
        C0FOF<C392820FLp<InterfaceC394000FQd>> c0fof = C0F7M.LIZIZ;
        C392820FLp<InterfaceC394000FQd> c392820FLpLIZ = c0fof.LIZ();
        if (c392820FLpLIZ == null) {
            C392820FLp<InterfaceC394000FQd> c392820FLp = new C392820FLp<>(new InterfaceC394000FQd[0]);
            c0fof.LIZIZ(c392820FLp);
            return c392820FLp;
        }
        return c392820FLpLIZ;
    }

    public static final DerivedSnapshotState LIZJ(Function0 function0) {
        return new DerivedSnapshotState(null, function0);
    }

    public static final DerivedSnapshotState LIZLLL(Function0 function0) {
        return new DerivedSnapshotState(C0F7U.LIZ, function0);
    }

    public static final <T> Flow<T> LJIIL(Function0<? extends T> function0) {
        return FlowKt.flow(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, null));
    }

    public static final ParcelableSnapshotMutableState LJ(Object obj, C0FOO c0foo) {
        Lazy lazy = ActualAndroid_androidKt.LIZ;
        return new ParcelableSnapshotMutableState(obj, c0foo);
    }

    public static final AnonymousClass0974 LIZ(StateFlow stateFlow, C0F5S c0f5s) {
        c0f5s.LJIILJJIL(-1439883919);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Object value = stateFlow.getValue();
        c0f5s.LJIILJJIL(-606625098);
        AnonymousClass0974 anonymousClass0974LJII = LJII(value, stateFlow, emptyCoroutineContext, new SnapshotStateKt__SnapshotFlowKt$collectAsState$1(emptyCoroutineContext, stateFlow, null), c0f5s);
        c0f5s.LJJIJIIJI();
        c0f5s.LJJIJIIJI();
        return anonymousClass0974LJII;
    }

    public static final AnonymousClass0974 LJIIJJI(Object obj, C0F5S c0f5s) {
        c0f5s.LJIILJJIL(-1058319986);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            LJIILIIL();
            objLJII = LJ(obj, C385960Exz.LIZ);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
        anonymousClass0974.setValue(obj);
        c0f5s.LJJIJIIJI();
        return anonymousClass0974;
    }

    public static final AnonymousClass0974 LJIIIIZZ(Object obj, Function2 function2, C0F5S c0f5s) {
        c0f5s.LJIILJJIL(10454275);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            LJIILIIL();
            objLJII = LJ(obj, C385960Exz.LIZ);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
        C385290Ewu.LIZLLL(Unit.INSTANCE, new SnapshotStateKt__ProduceStateKt$produceState$1(function2, anonymousClass0974, null), c0f5s);
        c0f5s.LJJIJIIJI();
        return anonymousClass0974;
    }

    public static final AnonymousClass0974 LJIIIZ(Object obj, Object[] objArr, Function2 function2, C0F5S c0f5s) {
        c0f5s.LJIILJJIL(490154582);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            LJIILIIL();
            objLJII = LJ(obj, C385960Exz.LIZ);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
        C385290Ewu.LJ(Arrays.copyOf(objArr, objArr.length), new SnapshotStateKt__ProduceStateKt$produceState$5(function2, anonymousClass0974, null), c0f5s);
        c0f5s.LJJIJIIJI();
        return anonymousClass0974;
    }

    public static final AnonymousClass0974 LJII(Object obj, Object obj2, Object obj3, Function2 function2, C0F5S c0f5s) {
        c0f5s.LJIILJJIL(-1703169085);
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            LJIILIIL();
            objLJII = LJ(obj, C385960Exz.LIZ);
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
        C385290Ewu.LIZJ(obj2, obj3, new SnapshotStateKt__ProduceStateKt$produceState$3(function2, anonymousClass0974, null), c0f5s);
        c0f5s.LJJIJIIJI();
        return anonymousClass0974;
    }
}
