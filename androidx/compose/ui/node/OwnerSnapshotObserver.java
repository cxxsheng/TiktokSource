package androidx.compose.ui.node;

import X.C0FOK;
import X.C392820FLp;
import X.InterfaceC392770FLk;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class OwnerSnapshotObserver {
    public final SnapshotStateObserver LIZ;
    public final Function1<LayoutNode, Unit> LIZIZ = AFLambdaS360S0000000_8.get$arr$(81);
    public final Function1<LayoutNode, Unit> LIZJ = AFLambdaS360S0000000_8.get$arr$(82);
    public final Function1<LayoutNode, Unit> LIZLLL = AFLambdaS360S0000000_8.get$arr$(83);
    public final Function1<LayoutNode, Unit> LJ = AFLambdaS360S0000000_8.get$arr$(77);
    public final Function1<LayoutNode, Unit> LJFF = AFLambdaS360S0000000_8.get$arr$(78);
    public final Function1<LayoutNode, Unit> LJI = AFLambdaS360S0000000_8.get$arr$(79);
    public final Function1<LayoutNode, Unit> LJII = AFLambdaS360S0000000_8.get$arr$(80);

    public final void LIZ() {
        SnapshotStateObserver snapshotStateObserver = this.LIZ;
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(76);
        synchronized (snapshotStateObserver.LJFF) {
            C392820FLp<C0FOK> c392820FLp = snapshotStateObserver.LJFF;
            int i = c392820FLp.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                c392820FLp.a[i3].LJ(aFLambdaS360S0000000_8);
                if (!(!r0.LJFF.isNotEmpty())) {
                    if (i2 > 0) {
                        C0FOK[] c0fokArr = c392820FLp.a;
                        c0fokArr[i3 - i2] = c0fokArr[i3];
                    }
                } else {
                    i2++;
                }
            }
            int i4 = i - i2;
            ArraysKt___ArraysJvmKt.fill(c392820FLp.a, (Object) null, i4, i);
            c392820FLp.c = i4;
        }
    }

    public OwnerSnapshotObserver(Function1<? super Function0<Unit>, Unit> function1) {
        this.LIZ = new SnapshotStateObserver(function1);
    }

    public final <T extends InterfaceC392770FLk> void LIZIZ(T t2, Function1<? super T, Unit> function1, Function0<Unit> function0) {
        this.LIZ.LIZLLL(t2, function0, function1);
    }
}
