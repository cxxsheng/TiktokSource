package X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0zRD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900160zRD {
    public static final Set<String> LIZ = new HashSet();
    public static int LIZIZ = 0;

    public static void LIZ() {
        int i = LIZIZ;
        if (i > 0) {
            LIZIZ = i - 1;
        }
    }

    public static void LIZIZ(String str) {
        Set<String> set = LIZ;
        if (((HashSet) set).contains(str)) {
            return;
        }
        ((HashSet) set).add(str);
    }
}
