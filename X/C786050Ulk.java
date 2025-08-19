package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ulk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786050Ulk {
    public static boolean LIZ(InterfaceC786040Ulj interfaceC786040Ulj, C786060Ull triggerScene) {
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        Iterator<T> it = interfaceC786040Ulj.LIZJ().iterator();
        while (it.hasNext()) {
            if (((InterfaceC786070Ulm) it.next()).getScene() == triggerScene.getScene()) {
                return true;
            }
        }
        return false;
    }
}
