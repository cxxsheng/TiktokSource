package X;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20978083p {
    public static Pair LIZ(int i, float[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        int i2 = i + 1;
        float f = args[i];
        int i3 = i2 + 1;
        float f2 = args[i2];
        int i4 = i3 + 1;
        float f3 = args[i3];
        int i5 = i4 + 1;
        float f4 = args[i4];
        int iIntValue = i5 + 1;
        int i6 = (int) args[i5];
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < i6; i7++) {
            Pair pairLIZ = LIZ(iIntValue, args);
            iIntValue = ((Number) pairLIZ.getFirst()).intValue();
            arrayList.add(pairLIZ.getSecond());
        }
        return new Pair(Integer.valueOf(iIntValue), new C2296541Eo5(f, f2, f3, f4, arrayList, "", ""));
    }
}
