package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1DoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271111DoA {
    public static final LinkedHashSet<InterfaceC2271101Do9<?, ?>> LIZ = new LinkedHashSet<>();

    @JvmStatic
    public static final void LIZ() {
        Iterator<InterfaceC2271101Do9<?, ?>> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
    }
}
