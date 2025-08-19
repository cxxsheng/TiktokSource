package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764970Tsq {
    public final Map<Object, C764980Tsr> LIZ;
    public final C764950Tso LIZIZ;

    public C764970Tsq(C764950Tso stageOrder) {
        Intrinsics.checkNotNullParameter(stageOrder, "stageOrder");
        this.LIZIZ = stageOrder;
        this.LIZ = new LinkedHashMap();
    }

    public final C764980Tsr LIZ(Object tag) {
        Object obj;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!this.LIZ.containsKey(tag)) {
            return null;
        }
        Object obj2 = ((LinkedHashMap) this.LIZ).get(tag);
        Intrinsics.checkNotNull(obj2);
        C764980Tsr c764980TsrLIZ = (C764980Tsr) obj2;
        if (c764980TsrLIZ.LIZ) {
            C764950Tso c764950Tso = this.LIZIZ;
            c764950Tso.getClass();
            Integer numLIZ = c764950Tso.LIZ(tag);
            if (numLIZ != null) {
                int iIntValue = numLIZ.intValue() + 1;
                C756210Tei c756210Tei = (C756210Tei) CollectionsKt___CollectionsKt.getOrNull(c764950Tso.LIZ, iIntValue);
                if (c756210Tei != null && (obj = c756210Tei.LIZ) != null) {
                    C764980Tsr c764980Tsr = new C764980Tsr(0.0f, iIntValue, obj);
                    c764980TsrLIZ = LIZ(c764980Tsr.LIZIZ);
                    if (c764980TsrLIZ == null) {
                        return c764980Tsr;
                    }
                }
            }
        }
        return c764980TsrLIZ;
    }
}
