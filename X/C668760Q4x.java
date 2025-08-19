package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668760Q4x extends C668750Q4w {
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public final List<Integer> LJIILIIL;
    public final boolean LJIILJJIL;
    public final C0Q5D LJIILL;
    public final boolean LJIILLIIL;
    public final List<Integer> LJIIZILJ;
    public final Long LJIJ;

    public C668760Q4x() {
        throw null;
    }

    @Override // X.C668750Q4w
    public final boolean LIZ() {
        return this.LJIILLIIL;
    }

    @Override // X.C668750Q4w
    public final int LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.C668750Q4w
    public final List<Integer> LIZJ() {
        return this.LJIILIIL;
    }

    @Override // X.C668750Q4w
    public final Long LIZLLL() {
        return this.LJIJ;
    }

    @Override // X.C668750Q4w
    public final C0Q5D LJ() {
        return this.LJIILL;
    }

    @Override // X.C668750Q4w
    public final List<Integer> LJFF() {
        return this.LJIIZILJ;
    }

    @Override // X.C668750Q4w
    public final int LJI() {
        return this.LJIIIZ;
    }

    @Override // X.C668750Q4w
    public final boolean LJII() {
        return this.LJIILJJIL;
    }

    @Override // X.C668750Q4w
    public final boolean LJIIIIZZ() {
        return this.LJIIL;
    }

    @Override // X.C668750Q4w
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{uiLayout = ");
        sb.append(this.LJIIIZ);
        sb.append(", windowCount = ");
        sb.append(this.LJIIJ);
        sb.append(", orientation = ");
        sb.append(this.LJIIJJI);
        sb.append(", isStatusBarVisible = ");
        sb.append(this.LJIIL);
        sb.append(", playMode = ");
        sb.append(this.LJIILIIL);
        sb.append(", isAnchor = ");
        sb.append(this.LJIILJJIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C668760Q4x(int i, int i2, int i3, boolean z, boolean z2, C0CD0 c0cd0, boolean z3, List list, Long l, int i4) {
        C0Q5D traceInfo;
        List list2 = list;
        Long l2 = l;
        boolean z4 = z2;
        boolean z5 = z;
        boolean z6 = z3;
        int i5 = (i4 & 4) != 0 ? 0 : i3;
        z5 = (i4 & 8) != 0 ? true : z5;
        z4 = (i4 & 32) != 0 ? false : z4;
        if ((i4 & 128) != 0) {
            traceInfo = new C0Q5D(new StringBuilder());
        } else {
            traceInfo = null;
        }
        z6 = (i4 & 256) != 0 ? false : z6;
        list2 = (i4 & 512) != 0 ? null : list2;
        l2 = (i4 & 1024) != 0 ? null : l2;
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        super(i, i5, z5, null, z4, traceInfo, z6, null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = i5;
        this.LJIIL = z5;
        this.LJIILIIL = null;
        this.LJIILJJIL = z4;
        this.LJIILL = traceInfo;
        this.LJIILLIIL = z6;
        this.LJIIZILJ = list2;
        this.LJIJ = l2;
    }
}
