package X;

import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236830iBK {
    public final String LIZ;
    public final ReturnType LIZIZ;
    public final int LIZJ;
    public final C1236200iAJ LIZLLL;
    public final Map<String, String> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236830iBK) {
            return CheckNpe.checkEqual(((C1236830iBK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PunishInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C1236830iBK(String str, ReturnType returnType, int i, C1236200iAJ c1236200iAJ, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = returnType;
        this.LIZJ = i;
        this.LIZLLL = c1236200iAJ;
        this.LJ = map;
    }

    public /* synthetic */ C1236830iBK(String str, ReturnType returnType, int i, C1236200iAJ c1236200iAJ, int i2) {
        this((i2 & 1) != 0 ? "None" : str, returnType, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : c1236200iAJ, (Map<String, String>) null);
    }
}
