package X;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289261EcL {
    public OrientationHelper LIZ;
    public int LIZIZ = -1;
    public int LIZJ = Integer.MIN_VALUE;
    public boolean LIZLLL = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfo{mPosition=");
        sb.append(this.LIZIZ);
        sb.append(", mCoordinate=");
        sb.append(this.LIZJ);
        sb.append(", mValid=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(View view, int i) {
        int totalSpaceChange = this.LIZ.getTotalSpaceChange();
        if (totalSpaceChange >= 0) {
            this.LIZJ = this.LIZ.getDecoratedStart(view);
            this.LIZIZ = i;
            return;
        }
        this.LIZIZ = i;
        int decoratedStart = this.LIZ.getDecoratedStart(view);
        int startAfterPadding = decoratedStart - this.LIZ.getStartAfterPadding();
        this.LIZJ = decoratedStart;
        if (startAfterPadding > 0) {
            int endAfterPadding = (this.LIZ.getEndAfterPadding() - Math.min(0, (this.LIZ.getEndAfterPadding() - totalSpaceChange) - this.LIZ.getDecoratedEnd(view))) - (decoratedStart + this.LIZ.getDecoratedMeasurement(view));
            if (endAfterPadding < 0) {
                this.LIZJ -= Math.min(startAfterPadding, -endAfterPadding);
            }
        }
    }
}
