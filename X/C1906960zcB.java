package X;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906960zcB {
    public static final ConcurrentHashMap<String, WeakReference<InterfaceC1906970zcC>> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(C786010Ulg cardInfo, String str) {
        WeakReference<InterfaceC1906970zcC> weakReference;
        InterfaceC1906970zcC interfaceC1906970zcC;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        if (str == null || (weakReference = LIZ.get(str)) == null || (interfaceC1906970zcC = weakReference.get()) == null) {
            return false;
        }
        return interfaceC1906970zcC.LIZIZ(cardInfo);
    }
}
