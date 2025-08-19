package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j9N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274060j9N {
    public static final CopyOnWriteArrayList<InterfaceC1274070j9O> LIZ = new CopyOnWriteArrayList<>();

    public static void LIZ(long j, String sourceId, String business) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(business, "business");
        Iterator<InterfaceC1274070j9O> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(j, sourceId, business);
        }
    }
}
