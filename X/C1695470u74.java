package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695470u74 {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Map<String, Object> LJ;

    public final C2237341Can LIZ() {
        return new C2237341Can(this.LIZ, this.LIZIZ, null, null, this.LIZJ, null, null, null, this.LIZLLL, null, null, this.LJ);
    }

    public C1695470u74(String eventType, String businessType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = eventType;
        this.LIZIZ = businessType;
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJ == null) {
            this.LJ = new LinkedHashMap();
        }
        Map<String, Object> map = this.LJ;
        if (map != null) {
            map.put(key, obj);
        }
    }
}
