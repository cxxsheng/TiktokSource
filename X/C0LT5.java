package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LT5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LT5 extends C0LT6 {
    public final List<C556930Lm4> LIZ;
    public final List<C556930Lm4> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaLoadSuccess(fullDataList.size = ");
        sb.append(this.LIZ.size());
        sb.append(", isLoadMore: ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LT5(boolean z, List fullDataList, List newDataList, boolean z2) {
        Intrinsics.checkNotNullParameter(fullDataList, "fullDataList");
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        this.LIZ = fullDataList;
        this.LIZIZ = newDataList;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
