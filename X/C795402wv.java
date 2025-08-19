package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.ParamsInside;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.02wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C795402wv {
    public final Map<String, Object> LIZ;
    public final Map<String, List<ParamsInside>> LIZIZ;

    public C795402wv() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C795402wv) {
            return CheckNpe.checkEqual(((C795402wv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceResult:%s,%s", LIZ());
    }

    public C795402wv(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap2;
    }
}
