package androidx.compose.foundation.gestures;

import X.C371180Ea9;
import X.C385960Exz;
import X.C386730EzE;
import X.C388910F6o;
import X.InterfaceC371170Ea8;
import X.InterfaceC371550Eak;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class DefaultScrollableState implements InterfaceC371170Ea8 {
    public final Function1<Float, Float> LIZ;
    public final C371180Ea9 LIZIZ = new InterfaceC371550Eak() { // from class: X.0Ea9
        @Override // X.InterfaceC371550Eak
        public final float LIZ(float f) {
            if (Float.isNaN(f)) {
                return 0.0f;
            }
            return this.LIZ.LIZ.invoke(Float.valueOf(f)).floatValue();
        }
    };
    public final C386730EzE LIZJ = new C386730EzE();
    public final ParcelableSnapshotMutableState LIZLLL;

    @Override // X.InterfaceC371170Ea8
    public final /* synthetic */ boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC371170Ea8
    public final /* synthetic */ boolean LIZJ() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC371170Ea8
    public final boolean LIZIZ() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC371170Ea8
    public final float LIZLLL(float f) {
        return this.LIZ.invoke(Float.valueOf(f)).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ea9] */
    public DefaultScrollableState(Function1<? super Float, Float> function1) {
        this.LIZ = function1;
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(bool, C385960Exz.LIZ);
    }

    @Override // X.InterfaceC371170Ea8
    public final Object LJ(MutatePriority mutatePriority, Function2<? super InterfaceC371550Eak, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new DefaultScrollableState$scroll$2(this, mutatePriority, function2, null), continuation);
        if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCoroutineScope;
        }
        return Unit.INSTANCE;
    }
}
