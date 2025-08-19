package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W70, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W70 {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public Function0<Integer> LIZLLL;
    public Function1<? super Integer, Unit> LJ;
    public Function1<Object, Boolean> LJFF;
    public C0W71 LJI;

    public C0W70(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }

    public final void LIZ(int i, int i2) {
        C0W71 c0w71;
        int i3 = (i & i2) | (this.LIZJ & (~i2));
        this.LIZJ = i3;
        if (this.LIZIZ != i3 && (c0w71 = this.LJI) != null) {
            c0w71.onChanged(this.LIZ);
        }
    }
}
