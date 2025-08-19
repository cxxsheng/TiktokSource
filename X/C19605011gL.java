package X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19605011gL<T> implements C0IQF<T> {
    public final Map<String, String> LIZ = Collections.synchronizedMap(new HashMap());

    @Override // X.C0IQF
    public void LIZ(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.putAll(this.LIZ);
    }
}
