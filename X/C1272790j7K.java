package X;

import com.bytedance.libcore.context.SAppContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272790j7K {
    public static InterfaceC1272780j7J LIZ;

    public static List LIZ() {
        InterfaceC1272780j7J interfaceC1272780j7J = LIZ;
        if (interfaceC1272780j7J == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return interfaceC1272780j7J.LIZLLL();
    }

    public static Object LIZIZ(Class clz) {
        String str;
        Intrinsics.checkNotNullParameter(clz, "clz");
        if (SAppContext.LIZ.LIZJ()) {
            str = "https://scalpel-perf.bytedance.net";
        } else {
            str = "https://scalpel-perf.zijieapi.com";
        }
        InterfaceC1272780j7J interfaceC1272780j7J = LIZ;
        if (interfaceC1272780j7J == null) {
            return null;
        }
        return interfaceC1272780j7J.LIZIZ(clz, str);
    }
}
