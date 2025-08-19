package X;

import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.i.g;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0wRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785260wRt {
    public final Map<CapabilityType, Object> LIZ = new HashMap();
    public final Map<CapabilityType, Object> LIZIZ = new HashMap();

    public final <T extends Map> T LIZ(g gVar, CapabilityType capabilityType) {
        return (T) ((HashMap) (g.VENDOR == gVar ? this.LIZ : this.LIZIZ)).get(capabilityType);
    }

    public final <T extends Map> void LIZIZ(g gVar, CapabilityType capabilityType, T t2) {
        ((HashMap) (g.VENDOR == gVar ? this.LIZ : this.LIZIZ)).put(capabilityType, t2);
    }
}
