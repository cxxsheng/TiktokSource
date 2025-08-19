package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667060PzJ {
    public final Triple<Integer, Integer, String> LIZ;
    public final C0Q59 LIZIZ;
    public final C0CFS LIZJ;
    public final List<C664340Puv> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("absContainerWHAndReason = ");
        sb.append(this.LIZ);
        sb.append('\n');
        sb.append(this.LIZIZ);
        sb.append(", \n");
        sb.append(this.LIZJ);
        sb.append(", ");
        return StringBuilderCache.release(sb);
    }

    public C667060PzJ(Triple<Integer, Integer, String> absContainerWHAndReason, C0Q59 canvasUIContainerParams, C0CFS contentUIContainerParams, List<C664340Puv> seatItemParams) {
        Intrinsics.checkNotNullParameter(absContainerWHAndReason, "absContainerWHAndReason");
        Intrinsics.checkNotNullParameter(canvasUIContainerParams, "canvasUIContainerParams");
        Intrinsics.checkNotNullParameter(contentUIContainerParams, "contentUIContainerParams");
        Intrinsics.checkNotNullParameter(seatItemParams, "seatItemParams");
        this.LIZ = absContainerWHAndReason;
        this.LIZIZ = canvasUIContainerParams;
        this.LIZJ = contentUIContainerParams;
        this.LIZLLL = seatItemParams;
    }
}
