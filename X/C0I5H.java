package X;

import com.bytedance.kite_device.constants.WorkerStatusEnum;
import java.util.UUID;

/* renamed from: X.0I5H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5H extends AbstractC465070I5m {
    public boolean LJFF;
    public WorkerStatusEnum LJI;
    public final C0I5J LJII;

    @Override // X.AbstractC465070I5m
    public final String LIZIZ() {
        return "pseudo# ";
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
        return 2002;
    }

    @Override // X.AbstractC465070I5m
    public final long LIZ() {
        C464890I4u c464890I4u = this.LJ.LIZ().LIZLLL;
        if (c464890I4u.LIZIZ <= 0) {
            c464890I4u.LIZIZ = 86400000L;
        }
        return c464890I4u.LIZIZ;
    }

    public C0I5H(C0HQW c0hqw) {
        super(c0hqw);
        this.LJII = new C0I5J(c0hqw);
        String string = UUID.randomUUID().toString();
        C0I5G.LIZ().LIZJ.LJI = string;
        C0I5G.LIZ().LIZLLL.LJIIIIZZ = string;
        C0I5G.LIZ().LJFF.LJII = string;
        C0I5G.LIZ().LJ.getClass();
        C0I5G.LIZ().LJI.LIZIZ = string;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c9  */
    @Override // X.AbstractC465070I5m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C464990I5e r15) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I5H.LJI(X.0I5e):void");
    }
}
