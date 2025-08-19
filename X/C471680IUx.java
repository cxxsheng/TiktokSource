package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0IUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471680IUx {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471680IUx) {
            return CheckNpe.checkEqual(((C471680IUx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EngineRuleModel:%s,%s", LIZ());
    }

    public C471680IUx(String str, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
