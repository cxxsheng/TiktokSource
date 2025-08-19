package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager;

/* renamed from: X.1Ecs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289591Ecs {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final /* synthetic */ FlexboxLayoutManager LJII;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager r0 = r3.LJII
            androidx.recyclerview.widget.OrientationHelper r2 = r0.n
            if (r2 == 0) goto L35
            boolean r0 = r0.isMainAxisDirectionHorizontal()
            if (r0 != 0) goto L27
            com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager r1 = r3.LJII
            boolean r0 = r1.f
            if (r0 == 0) goto L27
            boolean r0 = r3.LJ
            if (r0 == 0) goto L1d
            int r1 = r2.getEndAfterPadding()
        L1a:
            r3.LIZJ = r1
            return
        L1d:
            int r1 = r1.getWidth()
            int r0 = r2.getStartAfterPadding()
            int r1 = r1 - r0
            goto L1a
        L27:
            boolean r0 = r3.LJ
            if (r0 == 0) goto L30
            int r1 = r2.getEndAfterPadding()
            goto L1a
        L30:
            int r1 = r2.getStartAfterPadding()
            goto L1a
        L35:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2289591Ecs.LIZ():void");
    }

    public final void LIZIZ() {
        FlexboxLayoutManager flexboxLayoutManager;
        int i;
        FlexboxLayoutManager flexboxLayoutManager2;
        int i2;
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = Integer.MIN_VALUE;
        boolean z = false;
        this.LJFF = false;
        this.LJI = false;
        if (!this.LJII.isMainAxisDirectionHorizontal() ? !((i = (flexboxLayoutManager = this.LJII).b) != 0 ? i != 2 : flexboxLayoutManager.a != 3) : !((i2 = (flexboxLayoutManager2 = this.LJII).b) != 0 ? i2 != 2 : flexboxLayoutManager2.a != 1)) {
            z = true;
        }
        this.LJ = z;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfo{position=");
        sb.append(this.LIZ);
        sb.append(", flexLinePosition=");
        sb.append(this.LIZIZ);
        sb.append(", coordinate=");
        sb.append(this.LIZJ);
        sb.append(", perpendicularCoordinate=");
        sb.append(this.LIZLLL);
        sb.append(", layoutFromEnd=");
        sb.append(this.LJ);
        sb.append(", valid=");
        sb.append(this.LJFF);
        sb.append(", assignedFromSavedState=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2289591Ecs(FlexboxLayoutManager flexboxLayoutManager) {
        this.LJII = flexboxLayoutManager;
    }
}
