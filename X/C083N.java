package X;

import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateFetchType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.083N, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083N {
    public final List<SlcTemplateFetchType> LIZ;
    public final Map<String, List<SlcTemplateFetchType>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C083N) {
            return CheckNpe.checkEqual(((C083N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcForestFetchSeqConfig:%s,%s", LIZ());
    }

    public C083N() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C083N(List<? extends SlcTemplateFetchType> list, Map<String, ? extends List<? extends SlcTemplateFetchType>> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
