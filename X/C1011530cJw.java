package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.service.DCardInsertState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011530cJw {
    public DCardInsertState LIZ;
    public boolean LIZIZ;
    public final int LIZJ;
    public Integer LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardInsertStats(insertState=");
        sb.append(this.LIZ);
        sb.append(", usingFallback=");
        sb.append(this.LIZIZ);
        sb.append(", expectedInsertPosition=");
        sb.append(this.LIZJ);
        sb.append(", actualInsertedPosition=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1011530cJw(DCardInsertState insertState, int i, Integer num) {
        Intrinsics.checkNotNullParameter(insertState, "insertState");
        this.LIZ = insertState;
        this.LIZIZ = false;
        this.LIZJ = i;
        this.LIZLLL = num;
    }
}
