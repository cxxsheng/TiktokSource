package X;

import com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289821EdF {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final /* synthetic */ FlexboxLayoutManager LJII;

    public final void LIZ() {
        int startAfterPadding;
        int width;
        if (!this.LJII.isMainAxisDirectionHorizontal()) {
            FlexboxLayoutManager flexboxLayoutManager = this.LJII;
            if (flexboxLayoutManager.e) {
                if (this.LJ) {
                    width = flexboxLayoutManager.f5649m.getEndAfterPadding();
                } else {
                    width = flexboxLayoutManager.getWidth() - this.LJII.f5649m.getStartAfterPadding();
                }
                this.LIZJ = width;
                return;
            }
        }
        if (this.LJ) {
            startAfterPadding = this.LJII.f5649m.getEndAfterPadding();
        } else {
            startAfterPadding = this.LJII.f5649m.getStartAfterPadding();
        }
        this.LIZJ = startAfterPadding;
    }

    public final void LIZIZ() {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = Integer.MIN_VALUE;
        boolean z = false;
        this.LJFF = false;
        this.LJI = false;
        if (this.LJII.isMainAxisDirectionHorizontal()) {
            FlexboxLayoutManager flexboxLayoutManager = this.LJII;
            int i = flexboxLayoutManager.b;
            if (i == 0) {
                if (flexboxLayoutManager.a == 1) {
                    z = true;
                }
                this.LJ = z;
                return;
            } else {
                if (i == 2) {
                    z = true;
                }
                this.LJ = z;
                return;
            }
        }
        FlexboxLayoutManager flexboxLayoutManager2 = this.LJII;
        int i2 = flexboxLayoutManager2.b;
        if (i2 == 0) {
            if (flexboxLayoutManager2.a == 3) {
                z = true;
            }
            this.LJ = z;
        } else {
            if (i2 == 2) {
                z = true;
            }
            this.LJ = z;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfo{mPosition=");
        sb.append(this.LIZ);
        sb.append(", mFlexLinePosition=");
        sb.append(this.LIZIZ);
        sb.append(", mCoordinate=");
        sb.append(this.LIZJ);
        sb.append(", mPerpendicularCoordinate=");
        sb.append(this.LIZLLL);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.LJ);
        sb.append(", mValid=");
        sb.append(this.LJFF);
        sb.append(", mAssignedFromSavedState=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2289821EdF(FlexboxLayoutManager flexboxLayoutManager) {
        this.LJII = flexboxLayoutManager;
    }
}
