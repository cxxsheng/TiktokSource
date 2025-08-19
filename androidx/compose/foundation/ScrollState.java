package androidx.compose.foundation;

import X.C0F07;
import X.C0FAH;
import X.C371090Ea0;
import X.C388910F6o;
import X.InterfaceC371170Ea8;
import X.InterfaceC371550Eak;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class ScrollState implements InterfaceC371170Ea8 {
    public static final C0FAH LJIIIIZZ = new C0FAH(AFLambdaS421S0000000_8.get$arr$(1), AFLambdaS360S0000000_8.get$arr$(34));
    public final ParcelableSnapshotMutableIntState LIZ;
    public float LJ;
    public final ParcelableSnapshotMutableIntState LIZIZ = C0F07.LIZ(0);
    public final C371090Ea0 LIZJ = new C371090Ea0();
    public final ParcelableSnapshotMutableIntState LIZLLL = C0F07.LIZ(UserPublishActiveness.INVALID_VALUE);
    public final DefaultScrollableState LJFF = new DefaultScrollableState(new ALambdaS892S0100000_8(this, 12));
    public final DerivedSnapshotState LJI = C388910F6o.LIZJ(new ALambdaS839S0100000_8(this, 13));
    public final DerivedSnapshotState LJII = C388910F6o.LIZJ(new ALambdaS839S0100000_8(this, 12));

    @Override // X.InterfaceC371170Ea8
    public final boolean LIZIZ() {
        return this.LJFF.LIZIZ();
    }

    public final int LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC371170Ea8
    public final boolean LIZ() {
        return ((Boolean) this.LJI.getValue()).booleanValue();
    }

    @Override // X.InterfaceC371170Ea8
    public final boolean LIZJ() {
        return ((Boolean) this.LJII.getValue()).booleanValue();
    }

    @Override // X.InterfaceC371170Ea8
    public final float LIZLLL(float f) {
        return this.LJFF.LIZLLL(f);
    }

    public ScrollState(int i) {
        this.LIZ = C0F07.LIZ(i);
    }

    @Override // X.InterfaceC371170Ea8
    public final Object LJ(MutatePriority mutatePriority, Function2<? super InterfaceC371550Eak, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objLJ = this.LJFF.LJ(mutatePriority, function2, continuation);
        if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJ;
        }
        return Unit.INSTANCE;
    }
}
