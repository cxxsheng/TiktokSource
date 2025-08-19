package X;

import android.app.Activity;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BY3, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BY3 extends C0BX7<C0BY4> {
    public abstract void LIZLLL();

    public abstract void LJ();

    public abstract void LJFF(long j);

    public abstract void LJI(String str, int i, boolean z, boolean z2, String str2, long j);

    public abstract void LJIIIIZZ();

    public abstract Pair<Integer, Integer> LJIIIZ();

    public abstract void LJIIJ(Activity activity);

    public abstract void LJIIJJI(int i, Function1<? super Integer, Unit> function1);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BY3(C0BY4 view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
