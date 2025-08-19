package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301041EvL {
    public final String LIZ;
    public final Object LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301041EvL) {
            return CheckNpe.checkEqual(((C2301041EvL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogData:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C2301041EvL(String str, Object obj, Long l, int i) {
        this(str, obj, (i & 4) != 0 ? null : l, (Integer) null);
    }

    public C2301041EvL(String str, Object obj, Long l, Integer num) {
        this.LIZ = str;
        this.LIZIZ = obj;
        this.LIZJ = l;
        this.LIZLLL = num;
    }
}
