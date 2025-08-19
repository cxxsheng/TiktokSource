package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965990b8U {
    public static final boolean LIZ(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        for (Object obj : args) {
            if (obj instanceof InterfaceC966000b8V) {
                if (!((InterfaceC966000b8V) obj).isValid()) {
                    return false;
                }
            } else if (obj instanceof List) {
                if (((List) obj).isEmpty()) {
                    return false;
                }
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    if (!LIZ(it.next())) {
                        return false;
                    }
                }
            } else if (obj == null) {
                return false;
            }
        }
        return true;
    }
}
