package X;

import com.bytedance.forest.postprocessor.ForestPostProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528420pld extends ForestPostProcessor<C504180JjB> {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01eb  */
    @Override // com.bytedance.forest.postprocessor.ForestPostProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.forest.postprocessor.ProcessedData<X.C504180JjB> onProcess(com.bytedance.forest.postprocessor.ProcessableData r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528420pld.onProcess(com.bytedance.forest.postprocessor.ProcessableData):com.bytedance.forest.postprocessor.ProcessedData");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1528420pld(String sessionId, boolean z, String bid, boolean z2, int i) {
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        boolean z3 = (i & 16) != 0;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        super(z3);
        this.LIZ = sessionId;
        this.LIZIZ = bid;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
