package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848910XBu<IRenderItemFactory> {
    public final Map<String, IRenderItemFactory> LIZ = new LinkedHashMap();

    public final void LIZ(Object obj, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.put(type, obj);
    }
}
