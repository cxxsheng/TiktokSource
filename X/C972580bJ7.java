package X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972580bJ7 implements InterfaceC962530b2u {
    public final CopyOnWriteArrayList<InterfaceC962530b2u> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC962530b2u
    public final void LIZ(String url, Map<String, String> paramMapInOut) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramMapInOut, "paramMapInOut");
        Iterator<InterfaceC962530b2u> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(url, paramMapInOut);
        }
    }
}
