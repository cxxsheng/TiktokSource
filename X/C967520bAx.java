package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967520bAx {
    public static final List<String> LIZ = new ArrayList();
    public static final List<String> LIZIZ = new ArrayList();

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), str)) {
                return false;
            }
        }
        return true;
    }
}
