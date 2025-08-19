package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592180rQT extends C1594080rTX {
    public final Map<String, Object> LIZJ;
    public final List<String> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1592180rQT(boolean z, List relatedFactors, Map statusMap, int i) {
        super(Integer.valueOf(i), z);
        Intrinsics.checkNotNullParameter(statusMap, "statusMap");
        Intrinsics.checkNotNullParameter(relatedFactors, "relatedFactors");
        this.LIZJ = statusMap;
        this.LIZLLL = relatedFactors;
    }
}
