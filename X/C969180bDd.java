package X;

import android.app.Activity;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969180bDd {
    public static final Map<WeakReference<Activity>, WeakReference<InterfaceC969190bDe>> LIZ = new LinkedHashMap();

    public static boolean LIZ(Activity activity) {
        for (Reference reference : ((LinkedHashMap) LIZ).keySet()) {
            if (Intrinsics.areEqual(reference.get(), activity)) {
                Reference reference2 = (Reference) ((LinkedHashMap) LIZ).get(reference);
                if (reference2 != null && reference2.get() != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static boolean LIZIZ(Activity activity) {
        InterfaceC969190bDe interfaceC969190bDe;
        for (Reference reference : ((LinkedHashMap) LIZ).keySet()) {
            if (Intrinsics.areEqual(reference.get(), activity)) {
                Reference reference2 = (Reference) ((LinkedHashMap) LIZ).get(reference);
                if (reference2 != null && (interfaceC969190bDe = (InterfaceC969190bDe) reference2.get()) != null) {
                    return interfaceC969190bDe.LLLJIL();
                }
                return false;
            }
        }
        return false;
    }

    public static void LIZJ(Activity activity) {
        for (Reference reference : ((LinkedHashMap) LIZ).keySet()) {
            if (Intrinsics.areEqual(reference.get(), activity)) {
                LIZ.remove(reference);
            }
        }
    }
}
