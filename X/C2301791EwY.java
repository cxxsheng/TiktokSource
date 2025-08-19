package X;

import com.bytedance.android.ec.yata.chain.trigger.EventDebugInfo;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.1EwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301791EwY {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final IYaTaInstance LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, Object> LJ;
    public Map<String, ? extends Object> LJFF;
    public Map<String, ? extends Object> LJI;
    public List<Map<String, Object>> LJII;
    public final EventDebugInfo LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301791EwY) {
            return CheckNpe.checkEqual(((C2301791EwY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TriggerParamsV1:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2301791EwY(IYaTaInstance iYaTaInstance, long j, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4, List<Map<String, Object>> list, EventDebugInfo eventDebugInfo) {
        this.LIZ = iYaTaInstance;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = map3;
        this.LJI = map4;
        this.LJII = list;
        this.LJIIIIZZ = eventDebugInfo;
    }
}
