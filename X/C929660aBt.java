package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929660aBt {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;
    public Map<String, Object> LJIIJJI;

    public final C2237351Cao LIZ() {
        return new C2237351Cao(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI);
    }

    public C929660aBt(String eventType, String businessType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = eventType;
        this.LIZIZ = businessType;
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJIIJJI == null) {
            this.LJIIJJI = new LinkedHashMap();
        }
        Map<String, Object> map = this.LJIIJJI;
        if (map != null) {
            map.put(key, obj);
        }
    }
}
