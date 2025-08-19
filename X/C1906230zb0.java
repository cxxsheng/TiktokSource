package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906230zb0 {
    public static final void LIZ(String str, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" method cost:");
        long jCurrentTimeMillis = System.currentTimeMillis();
        block.invoke();
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c1916670zrq.d("Dito", sb.toString());
    }
}
