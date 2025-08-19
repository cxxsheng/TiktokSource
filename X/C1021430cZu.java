package X;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021430cZu {
    public static boolean LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = AbstractC1021420cZt.LIZJ;
        boolean z = !copyOnWriteArrayList.contains(tabId);
        if (z) {
            copyOnWriteArrayList.add(tabId);
        }
        return z;
    }
}
