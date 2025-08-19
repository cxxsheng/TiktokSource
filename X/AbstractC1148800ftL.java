package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1148800ftL<T> implements InterfaceC1148790ftK<T> {
    public final Map<String, String> LIZ = new LinkedHashMap();

    public abstract void LIZLLL(Map map, C1148820ftN c1148820ftN);

    @Override // X.InterfaceC1148790ftK
    public final void LIZ(C1148820ftN c1148820ftN) {
        LIZLLL(this.LIZ, c1148820ftN);
    }

    @Override // X.InterfaceC1148790ftK
    public final void filter(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(this.LIZ);
    }
}
