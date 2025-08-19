package X;

import android.view.View;
import com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OBk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C619490OBk {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ ExposeLinearLayoutManagerEx LIZLLL;

    public final void LIZ() {
        int iLJIIIIZZ;
        if (this.LIZJ) {
            iLJIIIIZZ = this.LIZLLL.b.LJI();
        } else {
            iLJIIIIZZ = this.LIZLLL.b.LJIIIIZZ();
        }
        this.LIZIZ = iLJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfo{mPosition=");
        sb.append(this.LIZ);
        sb.append(", mCoordinate=");
        sb.append(this.LIZIZ);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C619490OBk(VirtualLayoutManager virtualLayoutManager) {
        this.LIZLLL = virtualLayoutManager;
    }

    public final void LIZIZ(View view) {
        int iLJIIIZ;
        if (this.LIZJ) {
            int iLIZIZ = this.LIZLLL.b.LIZIZ(view) + this.LIZLLL.computeAlignOffset(view, this.LIZJ, true);
            AbstractC619430OBe abstractC619430OBe = this.LIZLLL.b;
            if (Integer.MIN_VALUE == abstractC619430OBe.LIZIZ) {
                iLJIIIZ = 0;
            } else {
                iLJIIIZ = abstractC619430OBe.LJIIIZ() - abstractC619430OBe.LIZIZ;
            }
            this.LIZIZ = iLIZIZ + iLJIIIZ;
        } else {
            this.LIZIZ = this.LIZLLL.b.LJ(view) + this.LIZLLL.computeAlignOffset(view, this.LIZJ, true);
        }
        this.LIZ = this.LIZLLL.getPosition(view);
    }
}
