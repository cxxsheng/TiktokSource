package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702780uIr {
    public final String LIZ(int i) {
        Map<Class<?>, Pair<Integer, Integer>> map = C577570MeG.LIZ;
        return (String) ((LinkedHashMap) C577570MeG.LIZIZ).get(Integer.valueOf(i));
    }

    public final Integer LIZIZ(Object who) {
        int iIntValue;
        Map<Class<?>, Pair<Integer, Integer>> map = C577570MeG.LIZ;
        Intrinsics.checkNotNullParameter(who, "who");
        Pair pair = (Pair) ((LinkedHashMap) C577570MeG.LIZ).get(who.getClass());
        if (pair != null) {
            if (!(who instanceof InterfaceC1702790uIs) || ((InterfaceC1702790uIs) who).LIZIZ()) {
                iIntValue = ((Number) pair.getFirst()).intValue();
            } else {
                iIntValue = ((Number) pair.getSecond()).intValue();
            }
            return Integer.valueOf(iIntValue);
        }
        return null;
    }

    public final AbstractC578430Mfe LIZJ(int i, int i2) {
        Map<Class<?>, Pair<Integer, Integer>> map = C577570MeG.LIZ;
        if (i2 == 0) {
            return (AbstractC578430Mfe) ((LinkedHashMap) C577570MeG.LIZJ).get(Integer.valueOf(i));
        }
        return null;
    }
}
