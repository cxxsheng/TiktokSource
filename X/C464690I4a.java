package X;

import com.bytedance.kite_device.constants.WorkerStatusEnum;

/* renamed from: X.0I4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464690I4a extends AbstractC465070I5m {
    public boolean LJFF;
    public WorkerStatusEnum LJI;
    public final C464750I4g LJII;

    @Override // X.AbstractC465070I5m
    public final String LIZIZ() {
        return "uaid# ";
    }

    @Override // X.AbstractC465070I5m
    public final void LJ() {
    }

    @Override // X.AbstractC465070I5m
    public final WorkerStatusEnum LIZJ() {
        return this.LJI;
    }

    @Override // X.AbstractC465070I5m
    public final boolean LJFF() {
        return this.LJFF;
    }

    @Override // X.AbstractC465070I5m
    public final Integer LIZLLL() {
        return 2001;
    }

    @Override // X.AbstractC465070I5m
    public final long LIZ() {
        C464860I4r c464860I4r = this.LJ.LIZ().LIZIZ;
        if (c464860I4r.LIZIZ <= 0) {
            c464860I4r.LIZIZ = 43200000L;
        }
        return c464860I4r.LIZIZ;
    }

    public C464690I4a(C0HQW c0hqw) {
        super(c0hqw);
        this.LJII = new C464750I4g(c0hqw);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0117  */
    @Override // X.AbstractC465070I5m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C464990I5e r15) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C464690I4a.LJI(X.0I5e):void");
    }
}
