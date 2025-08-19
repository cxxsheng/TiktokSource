package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047107tK {
    public final HashMap<String, Integer> LIZ = new HashMap<>();

    public final void LIZ(String type) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(type, "type");
        Integer num = this.LIZ.get(type);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZ.put(type, Integer.valueOf(iIntValue + 1));
    }
}
