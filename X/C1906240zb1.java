package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906240zb1 {
    public static final void LIZ(String str, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" method cost:");
        long jCurrentTimeMillis = System.currentTimeMillis();
        block.invoke();
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c1916390zrO.d("Dito", sb.toString());
    }
}
