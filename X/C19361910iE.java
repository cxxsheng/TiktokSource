package X;

import android.app.Activity;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19361910iE {
    @JvmStatic
    public static C19398610o9 LIZ(int i, boolean z) {
        int i2;
        int i3 = i * 31;
        if (z) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i4 = i3 + i2;
        HashMap<Integer, C19398610o9> map = C19398610o9.LJIIJ;
        C19398610o9 c19398610o9 = map.get(Integer.valueOf(i4));
        if (c19398610o9 == null) {
            C19398610o9 c19398610o92 = new C19398610o9(z);
            map.put(Integer.valueOf(i4), c19398610o92);
            return c19398610o92;
        }
        return c19398610o9;
    }

    @JvmStatic
    public static C19398610o9 LIZIZ(Activity activity, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iHashCode = activity.hashCode() * 31;
        if (z) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = iHashCode + i;
        HashMap<Integer, C19398610o9> map = C19398610o9.LJIIJ;
        C19398610o9 c19398610o9 = map.get(Integer.valueOf(i2));
        if (c19398610o9 == null) {
            C19398610o9 c19398610o92 = new C19398610o9(z);
            map.put(Integer.valueOf(i2), c19398610o92);
            return c19398610o92;
        }
        return c19398610o9;
    }
}
