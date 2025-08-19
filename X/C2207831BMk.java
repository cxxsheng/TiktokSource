package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207831BMk {
    public static final C2207911BMs LIZ(String tabId, List list) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2207911BMs c2207911BMs = (C2207911BMs) it.next();
            if (Intrinsics.areEqual(c2207911BMs.LIZ, tabId)) {
                return c2207911BMs;
            }
        }
        return null;
    }
}
