package X;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289211EcG {
    public OrientationHelper LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public C2289211EcG() {
        LIZLLL();
    }

    public final void LIZLLL() {
        this.LIZIZ = -1;
        this.LIZJ = Integer.MIN_VALUE;
        this.LIZLLL = false;
        this.LJ = false;
    }

    public final void LIZ() {
        int startAfterPadding;
        if (this.LIZLLL) {
            startAfterPadding = this.LIZ.getEndAfterPadding();
        } else {
            startAfterPadding = this.LIZ.getStartAfterPadding();
        }
        this.LIZJ = startAfterPadding;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfo{mPosition=");
        sb.append(this.LIZIZ);
        sb.append(", mCoordinate=");
        sb.append(this.LIZJ);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.LIZLLL);
        sb.append(", mValid=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(View view, int i) {
        if (this.LIZLLL) {
            this.LIZJ = this.LIZ.getDecoratedEnd(view) + this.LIZ.getTotalSpaceChange();
        } else {
            this.LIZJ = this.LIZ.getDecoratedStart(view);
        }
        this.LIZIZ = i;
    }

    public final void LIZJ(View view, int i) {
        int totalSpaceChange = this.LIZ.getTotalSpaceChange();
        if (totalSpaceChange >= 0) {
            LIZIZ(view, i);
            return;
        }
        this.LIZIZ = i;
        if (this.LIZLLL) {
            int endAfterPadding = (this.LIZ.getEndAfterPadding() - totalSpaceChange) - this.LIZ.getDecoratedEnd(view);
            this.LIZJ = this.LIZ.getEndAfterPadding() - endAfterPadding;
            if (endAfterPadding > 0) {
                int decoratedMeasurement = this.LIZJ - this.LIZ.getDecoratedMeasurement(view);
                int startAfterPadding = this.LIZ.getStartAfterPadding();
                int iMin = decoratedMeasurement - (startAfterPadding + Math.min(this.LIZ.getDecoratedStart(view) - startAfterPadding, 0));
                if (iMin < 0) {
                    this.LIZJ += Math.min(endAfterPadding, -iMin);
                    return;
                }
                return;
            }
            return;
        }
        int decoratedStart = this.LIZ.getDecoratedStart(view);
        int startAfterPadding2 = decoratedStart - this.LIZ.getStartAfterPadding();
        this.LIZJ = decoratedStart;
        if (startAfterPadding2 <= 0) {
            return;
        }
        int endAfterPadding2 = (this.LIZ.getEndAfterPadding() - Math.min(0, (this.LIZ.getEndAfterPadding() - totalSpaceChange) - this.LIZ.getDecoratedEnd(view))) - (decoratedStart + this.LIZ.getDecoratedMeasurement(view));
        if (endAfterPadding2 >= 0) {
            return;
        }
        this.LIZJ -= Math.min(startAfterPadding2, -endAfterPadding2);
    }
}
