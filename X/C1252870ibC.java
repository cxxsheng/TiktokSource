package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.Arrays;

/* renamed from: X.0ibC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252870ibC extends AbstractC1253150ibe {
    public final int LIZIZ;

    public final int hashCode() {
        return Arrays.hashCode(new Integer[]{Integer.valueOf(this.LIZIZ)});
    }

    @Override // X.AbstractC1253150ibe
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(":{minPageCount = ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1252870ibC) && ((C1252870ibC) obj).LIZIZ == this.LIZIZ) {
            return true;
        }
        return false;
    }

    public C1252870ibC(int i) {
        super("AtLeastPageCountMonitorMode");
        if (i <= 0) {
            Logger.LIZJ.w("AtLeastPageCountMonitorModeData", "atLeastPageCount can not less then 1");
            i = 1;
        }
        this.LIZIZ = i;
    }
}
