package X;

import com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository;
import java.util.List;

/* renamed from: X.0LUC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUC implements C0LUJ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    @Override // X.C0LUJ
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.C0LUJ
    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C0LUJ
    public final boolean LIZJ() {
        return this.LIZJ;
    }

    @Override // X.C0LUJ
    public final int LIZLLL() {
        return this.LJ;
    }

    @Override // X.C0LUJ
    public final String LJ() {
        return this.LIZIZ;
    }

    public C0LUC(boolean z, String str, boolean z2, boolean z3, SegmentRepository<DataType> segmentRepository, List<DataType> list) {
        boolean z4;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = segmentRepository.LJIILLIIL;
        if (list.isEmpty() && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LJFF = z4;
    }
}
