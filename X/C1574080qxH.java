package X;

import com.bytedance.ies.android.loki_api.component.config.LokiNativeDSLComponentConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574080qxH {
    public static final C1574080qxH LJI = new C1574080qxH(false, false, null, null, 31);
    public boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C1574670qyE LIZLLL;
    public final C1553700qQP LJ;
    public final LokiNativeDSLComponentConfig LJFF;

    public C1574080qxH() {
        this(false, false, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1574080qxH) {
            return CheckNpe.checkEqual(((C1574080qxH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LokiComponentConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1574080qxH(boolean z, boolean z2, C1574670qyE c1574670qyE, LokiNativeDSLComponentConfig lokiNativeDSLComponentConfig, int i) {
        C1553700qQP c1553700qQP;
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? false : z2;
        c1574670qyE = (i & 4) != 0 ? new C1574670qyE() : c1574670qyE;
        if ((i & 8) != 0) {
            c1553700qQP = new C1553700qQP(0);
        } else {
            c1553700qQP = null;
        }
        lokiNativeDSLComponentConfig = (i & 16) != 0 ? new LokiNativeDSLComponentConfig() : lokiNativeDSLComponentConfig;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = c1574670qyE;
        this.LJ = c1553700qQP;
        this.LJFF = lokiNativeDSLComponentConfig;
    }
}
