package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622230sCw {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public boolean LIZJ;

    public C1622230sCw(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.put(key, obj);
    }
}
