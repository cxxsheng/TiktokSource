package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYL extends C0PYK {
    public final List<C652880PcR> LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public /* synthetic */ C0PYL(List list, int i, long j) {
        this(i, list, j, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PYL(int i, List lineInfoList, long j, long j2) {
        super(j);
        Intrinsics.checkNotNullParameter(lineInfoList, "lineInfoList");
        this.LIZIZ = lineInfoList;
        this.LIZJ = i;
        this.LIZLLL = j2;
    }
}
