package X;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E06, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E06 {
    public final WeakReference<InterfaceC359500DwP> LIZ;
    public final Map<String, String> LIZIZ;

    public C0E06(WeakReference<InterfaceC359500DwP> reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZ = reporter;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("desc", "order_list_preload");
        linkedHashMap.put("type", "COMMON_LOG");
        this.LIZIZ = linkedHashMap;
    }
}
