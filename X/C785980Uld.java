package X;

import com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785980Uld {
    public final Map<String, FluxComponentWrapper> LIZ;
    public final Map<String, Pair<Set<String>, List<FluxComponentWrapper>>> LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final List<FluxComponentWrapper> LIZLLL;

    public C785980Uld() {
        this(0);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785980Uld) {
            return CheckNpe.checkEqual(((C785980Uld) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FluxComponentGraph:%s,%s,%s,%s", LIZJ());
    }

    public final void LIZ() {
        this.LIZ.clear();
        this.LIZIZ.clear();
        this.LIZJ.clear();
        this.LIZLLL.clear();
    }

    public C785980Uld(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        List<FluxComponentWrapper> sortedComponents = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullParameter(sortedComponents, "sortedComponents");
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap2;
        this.LIZJ = linkedHashMap3;
        this.LIZLLL = sortedComponents;
    }

    public final void LIZIZ(C785980Uld target) {
        Intrinsics.checkNotNullParameter(target, "target");
        synchronized (this) {
            LIZ();
            this.LIZ.putAll(target.LIZ);
            this.LIZIZ.putAll(target.LIZIZ);
            this.LIZJ.putAll(target.LIZJ);
            this.LIZLLL.addAll(target.LIZLLL);
        }
    }
}
