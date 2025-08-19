package X;

import com.bytedance.squirtle.security.jump.api.JudgeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236410iAe {
    public final JudgeType LIZ;
    public final int LIZIZ;
    public final C1236790iBG LIZJ;
    public final Map<String, Object> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236410iAe) {
            return CheckNpe.checkEqual(((C1236410iAe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JudgeResult:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1236410iAe(JudgeType judgeType, Map map, int i) {
        this(judgeType, 0, null, (i & 8) != 0 ? new LinkedHashMap() : map);
    }

    public C1236410iAe(JudgeType judgeType, int i, C1236790iBG c1236790iBG, Map<String, Object> map) {
        this.LIZ = judgeType;
        this.LIZIZ = i;
        this.LIZJ = c1236790iBG;
        this.LIZLLL = map;
    }
}
